package edu.mayo.lt.rtubackend.integration.sftp.service;

import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class SftpFileProcessor {

    /**
     * Implement your real processing here (parse CSV, validate, write to DB, etc).
     * Throw an exception to signal failure.
     */
    public void process(File localFile) throws Exception {
        // TODO: your logic
        // Example: validate file exists
        if (!localFile.exists() || localFile.length() == 0) {
            throw new IllegalStateException("File missing/empty: " + localFile.getAbsolutePath());
        }
    }
}
