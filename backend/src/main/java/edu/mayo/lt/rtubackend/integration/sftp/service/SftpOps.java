package edu.mayo.lt.rtubackend.integration.sftp.service;

import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class SftpOps {

    private final SftpRemoteFileTemplate template;

    public SftpOps(SftpRemoteFileTemplate template) {
        this.template = template;
    }

    public List<String> listFileNames(String remoteDir) {
        try {
            return template.execute(session -> {
                var list = session.list(remoteDir);
                List<String> names = new ArrayList<>();
                for (var entry : list) {
                    if (!entry.getAttributes().isDirectory()) {
                        names.add(entry.getFilename());
                    }
                }
                return names;
            });
        } catch (Exception e) {
            throw new RuntimeException("Failed to list remoteDir=" + remoteDir, e);
        }
    }

    public boolean tryClaim(String fromPath, String toPath) {
        try {
            template.execute(session -> {
                session.rename(fromPath, toPath);
                return null;
            });
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** Download remotePath -> localFile (overwrite). */
    public void download(String remotePath, File localFile) {
        File parent = localFile.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new IllegalStateException("Failed to create local directory: " + parent.getAbsolutePath());
        }

        boolean ok = template.get(remotePath, in -> {
            try (OutputStream out = new FileOutputStream(localFile, false)) {
                FileCopyUtils.copy(in, out);
            } catch (IOException ioe) {
                throw new RuntimeException(ioe);
            }
        });

        if (!ok) {
            throw new IllegalStateException("Failed to download remote file: " + remotePath);
        }
    }

    public void moveRemote(String fromPath, String toPath) {
        template.execute(session -> {
            session.rename(fromPath, toPath);
            return null;
        });
    }

    /** Helper for tests/demo: write text to a remote file path (creates/overwrites). */
    public void writeRemoteText(String remotePath, String content) {
        template.execute(session -> {
            try (InputStream in = new ByteArrayInputStream(content.getBytes())) {
                session.write(in, remotePath);
            }
            return null;
        });
    }

    /** Helper for tests/demo: ensure a remote directory exists. */
    public void ensureRemoteDir(String remoteDir) {
        template.execute(session -> {
            if (!session.exists(remoteDir)) {
                session.mkdir(remoteDir);
            }
            return null;
        });
    }

    /** Helper: check remote exists */
    public boolean remoteExists(String remotePath) {
        return Boolean.TRUE.equals(template.execute(session -> session.exists(remotePath)));
    }
}
