- polls remote /inbound

- downloads matching files to a local work dir

- calls your processor

- moves the remote file to /archive on success

- (optionally) moves to /error on failure



### note:

One important production note (so you don’t reprocess files after restart)

AcceptOnceFileListFilter<> is in-memory, so a restart may re-emit local files. 
For production, use a persistent metadata store (JDBC/Redis) and a persistent “accept-once” filter. 
The Spring Integration docs call this out as a common clustering/restart concern.




### Example
Remote (SFTP server – Cleo)

- inbound folder: /cleo/rtu/inbound

- archive folder: /cleo/rtu/archive

- error folder: /cleo/rtu/error

- processing folder: /cleo/rtu/processing

Example files that appear on SFTP:

- /cleo/rtu/inbound/RTU_2026-01-24_070000.csv

- /cleo/rtu/inbound/RTU_2026-01-24_071000.csv

Local (your Spring Boot app machine / container)

- local work folder: /app/work/sftp

### What each Spring Integration piece does

#### 1) DefaultSftpSessionFactory — “how do I connect?”

Purpose: stores connection details so Spring can open SFTP sessions on demand.

Example values:

- host = cleo-harmony.company.net

- port = 22

- user = rtu-user

- password = *****

No files are touched here — it’s just the “login config”.


#### 2) SftpInboundFileSynchronizer — “remote → local downloader”

##### Purpose: when asked, it:

- connects to SFTP

- lists files in the remote inbound directory

- filters files (pattern)

- downloads them into your local directory

the corresponding config:
```shell
sync.setRemoteDirectory(props.remote().inboundDir());
sync.setFilter(new SftpSimplePatternFileListFilter("*.csv"));
sync.setDeleteRemoteFiles(false);
```

##### Example:
Remote directory /cleo/rtu/inbound contains:

- RTU_2026-01-24_070000.csv

- notes.txt (ignored by *.csv)

- RTU_2026-01-24_071000.csv

Result: it downloads only the .csv files.

##### After synchronizer runs, locally you will have:

- /app/work/sftp/RTU_2026-01-24_070000.csv

- /app/work/sftp/RTU_2026-01-24_071000.csv

Remote files are still there because deleteRemoteFiles(false):

- /cleo/rtu/inbound/RTU_2026-01-24_070000.csv ✅ still exists

- /cleo/rtu/inbound/RTU_2026-01-24_071000.csv ✅ still exists

Why? Because you only want to archive/move remote after processing succeeds.


#### 3) SftpInboundFileSynchronizingMessageSource — “turn local files into messages”
Purpose: wraps the synchronizer and acts like a “source” of messages.

When the flow polls it, it does:

1. call synchronizer (download remote files to local)

2. for each downloaded file, emit a message

    - payload = java.io.File (the local file)
    
    - headers include remote file info

So for each local file, a message is created.

###### Example message #1

payload:

- File("/app/work/sftp/RTU_2026-01-24_070000.csv")

headers (important ones):

- FileHeaders.REMOTE_DIRECTORY = "/cleo/rtu/inbound"

- FileHeaders.REMOTE_FILE = "RTU_2026-01-24_070000.csv"

Example message #2

payload + headers for the second file similarly.


#### 4) AcceptOnceFileListFilter — “don’t emit the same local file twice”

Purpose: prevents your app from repeatedly sending the SAME local file message every poll.

###### Without it:

- poll at 7:00 → emits RTU_070000.csv

- poll at 7:00:10 → emits RTU_070000.csv AGAIN (bad)

###### With it:

- once it emits /app/work/sftp/RTU_070000.csv, it remembers it (in memory) and won’t emit it again.

###### Important nuance: it remembers only while the app is running.

- if the app restarts and the file is still in /app/work/sftp, it may emit again unless you delete local or use a persistent store.


#### 5) IntegrationFlow.from(source, poller...) — the scheduler

This is what makes it run repeatedly:

```shell
Pollers.fixedDelay(10s).maxMessagesPerPoll(10)
```
Meaning:

- every 10 seconds: “ask the source for up to 10 file messages”

So at 07:00:00 it polls, downloads, emits messages.
At 07:00:10 it polls again, downloads any new files, emits new ones only.


-----------------------------

#### The .handle(File.class, ...) part (the business logic)

This handler runs once per file message.

##### Example: processing file RTU_2026-01-24_070000.csv
###### Step A — derive remotePath from headers

```shell
String remoteDir  = headers.get(FileHeaders.REMOTE_DIRECTORY); // "/cleo/rtu/inbound"
String remoteFile = headers.get(FileHeaders.REMOTE_FILE);      // "RTU_2026-01-24_070000.csv"
String remotePath = remoteDir + "/" + remoteFile;

```
So:

- remotePath = "/cleo/rtu/inbound/RTU_2026-01-24_070000.csv"

###### Step B — process local file

```shell
processor.process(file);
```
This reads:

- /app/work/sftp/RTU_2026-01-24_070000.csv

Maybe you parse CSV and write to DB.

-------------------------

#### What “archive” means here (remote rename/move)
On success, you move the remote file from /inbound to /archive.

```shell
safeMove(archiver,
  "/cleo/rtu/inbound/RTU_2026-01-24_070000.csv",
  "/cleo/rtu/archive/RTU_2026-01-24_070000.csv"
);

```
Under the hood, archiver typically calls session.rename(from, to).

That means: on the SFTP server, the file is moved.

✅ After success, remote looks like:

- /cleo/rtu/inbound/RTU_2026-01-24_070000.csv ❌ gone

- /cleo/rtu/archive/RTU_2026-01-24_070000.csv ✅ exists

Local file still exists unless you delete it:

- /app/work/sftp/RTU_2026-01-24_070000.csv ✅ (still there)


----------------------------------

#### What happens on failure
If processor.process(file) throws (bad CSV, DB error, etc.):

You attempt error move:

```shell
safeMove(archiver,
  "/cleo/rtu/inbound/RTU_2026-01-24_070000.csv",
  "/cleo/rtu/error/RTU_2026-01-24_070000.csv"
);
```

Remote state becomes:

- inbound ❌ removed

- error ✅ exists

Then the handler throws RuntimeException so Spring Integration marks the message as failed.

-------------------------------------

#### One full “timeline” example

07:00:00 poll #1

Remote inbound has:

- RTU_070000.csv

- RTU_071000.csv

Synchronizer downloads them locally:

- /app/work/sftp/RTU_070000.csv

- /app/work/sftp/RTU_071000.csv

Message source emits two messages.

- Handler processes file #1 OK → moves remote to archive
- Handler processes file #2 fails → moves remote to error

###### After poll #1

Remote:

- /cleo/rtu/archive/RTU_070000.csv ✅

- /cleo/rtu/error/RTU_071000.csv ✅

- /cleo/rtu/inbound/ (empty)

Local:

- /app/work/sftp/RTU_070000.csv ✅

- /app/work/sftp/RTU_071000.csv ✅ (unless you delete local on success/failure)

07:00:10 poll #2

If no new inbound files:

- synchronizer downloads nothing

- source emits nothing

- nothing processed

-------------------------------


#### Two small improvements that make it “less confusing” operationally
###### 1) Delete local after success (and maybe after failure)
###### 2) Add timestamp to archive/error file names (avoid collisions)

If you could receive same filename repeatedly, rename target to:
- /archive/RTU_070000.csv.20260124T070005
