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
