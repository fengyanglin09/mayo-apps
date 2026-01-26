/*
================================================================================
Complete, runnable-ish Spring Boot 4 + Spring Integration SFTP pipeline
Pattern:  Remote rename claim (/inbound -> /processing) + MSSQL idempotency row
Also:     Concurrent processing with ExecutorChannel + SHA-256 content idempotency
================================================================================

REMOTE FOLDERS (SFTP):
/cleo/rtu/inbound       (producer drops files here)
/cleo/rtu/processing    (your app claims files here using atomic rename)
/cleo/rtu/archive       (success)
/cleo/rtu/error         (failure)

LOCAL (your app):
/app/work/sftp          (temp downloads; deleted after processing)

FLOW:
1) poll inbound listing
2) for each inbound file name:
    - attempt claim: rename inboundPath -> processingPath (unique name with UUID)
    - if claim fails, skip (someone else got it)
    - download processingPath -> local temp file (unique)
    - compute SHA-256
    - DB idempotency: if SHA already DONE or PROCESSING => skip (and archive remote)
    - process local file
    - move remote processing file to archive (keeps unique name; optional)
    - mark DB DONE
    - delete local in finally
      on exception:
    - move remote processing file to error
    - mark DB FAILED
    - delete local in finally

CONCURRENCY:
- messages are processed concurrently after .channel(executorChannel)
- each message is distinct; locking is guaranteed by remote claim rename + DB unique hash

--------------------------------------------------------------------------------
FILES BELOW (copy into your project as separate classes):
1) SftpProps.java
2) SftpSessionConfig.java
3) SftpConcurrencyConfig.java
4) InboundFileRepository.java (JdbcTemplate; MSSQL)
5) HashingService.java
6) SftpOps.java
7) SftpFileProcessor.java (your business logic)
8) SftpIntegrationFlowConfig.java
9) schema.sql (MSSQL DDL)

POM DEPENDENCIES (Boot 4):
- org.springframework.integration:spring-integration-sftp
- com.microsoft.sqlserver:mssql-jdbc
- spring-boot-starter-jdbc  (or starter-data-jpa if you want JPA; this sample uses JDBC)

================================================================================
*/


```sql
CREATE TABLE inbound_file (
id BIGINT IDENTITY(1,1) PRIMARY KEY,
sha256 CHAR(64) NOT NULL,
status VARCHAR(20) NOT NULL,
attempts INT NOT NULL DEFAULT 0,
original_name NVARCHAR(512) NULL,
processing_name NVARCHAR(1024) NULL,
remote_processing_path NVARCHAR(2048) NULL,
claimed_by NVARCHAR(256) NULL,
claimed_at DATETIME2(3) NULL,
processed_at DATETIME2(3) NULL,
last_error NVARCHAR(MAX) NULL,
created_at DATETIME2(3) NOT NULL DEFAULT SYSUTCDATETIME()
);

CREATE UNIQUE INDEX ux_inbound_file_sha256 ON inbound_file(sha256);
```


