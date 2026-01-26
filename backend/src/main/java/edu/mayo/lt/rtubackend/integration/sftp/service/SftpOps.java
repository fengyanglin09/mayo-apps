package edu.mayo.lt.rtubackend.integration.sftp.service;

import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class SftpOps {

    private final SftpRemoteFileTemplate template;

    public SftpOps(SftpRemoteFileTemplate template) {
        this.template = template;
    }

    /** List names in a remote directory (non-recursive). */
    public List<String> listFileNames(String remoteDir) {
        return template.execute(session -> {
            var list = session.list(remoteDir);
            List<String> names = new ArrayList<>();
            if (list != null) {
                for (var entry : list) {
                    // Skip directories
                    if (!entry.getAttributes().isDirectory()) {
                        names.add(entry.getFilename());
                    }
                }
            }
            return names;
        });
    }

    /**
     * Attempt to claim a file by renaming it to a unique processing path.
     * Returns true only if rename succeeded (atomic lock).
     */
    public boolean tryClaim(String fromPath, String toPath) {
        try {
            template.execute(session -> { session.rename(fromPath, toPath); return null; });
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** Download a remote file to a local file (overwrites if local exists). */
    public void download(String remotePath, File localFile) {
        template.get(remotePath, localFile);
    }

    /** Move/rename remote file (throws on failure). */
    public void moveRemote(String fromPath, String toPath) {
        template.execute(session -> { session.rename(fromPath, toPath); return null; });
    }
}
