package edu.mayo.lt.rtubackend.integration.sftp.service;


import edu.mayo.lt.rtubackend.integration.sftp.config.SftpProps;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import static edu.mayo.lt.rtubackend.common.util.FileProcessServiceUtil.sanitizeFilename;
import static edu.mayo.lt.rtubackend.common.util.FileProcessServiceUtil.uniqueName;

/**
 * upload files to SFTP server
 * */
@Service
@RequiredArgsConstructor
@Slf4j
public class SftpUploadService {

    private final SftpRemoteFileTemplate sftpTemplate;

    public UploadResponse upload(List<MultipartFile> files, String remoteDir) {
        List<FileResult> results = new ArrayList<>();

        log.info("Uploading files to remote directory {}", remoteDir);
        // Ensures a session is obtained and released appropriately.
        sftpTemplate.execute(session -> {

            for (MultipartFile mf : files) {
                String original = mf.getOriginalFilename();
                String safeName = sanitizeFilename(original);

                // collision strategy: prefix timestamp + short uuid
                String remoteName = uniqueName(safeName);
                String remotePath = remoteDir.endsWith("/")
                        ? remoteDir + remoteName
                        : remoteDir + "/" + remoteName;

                try (InputStream in = mf.getInputStream()) {
                    // Ensure remote directory exists (optional; depends on server perms)
                    // session.mkdir(remoteDir);  // may throw if exists; handle if needed

                    // Write stream to SFTP
                    // This is the most common pattern with RemoteFileTemplate:
                    session.write(in, remotePath);

                    results.add(new FileResult(original, remotePath, true, null));
                } catch (Exception e) {
                    results.add(new FileResult(original, remotePath, false, e.getMessage()));
                }

            }

            return null; // required by execute

        });
        boolean allOk = results.stream().allMatch(FileResult::success);
        log.info("All uploaded files were successfully uploaded: {}", allOk);
        return new UploadResponse(allOk, results);
    }


    @Schema(name = "UploadResponse")
    public record UploadResponse(
            @Schema(example = "true") boolean success,
            List<FileResult> files) {}

    @Schema(name = "FileResult")
    public record FileResult(
            @Schema(description = "Original filename") String originalName,
            @Schema(description = "Remote path written to") String remotePath,
            @Schema(example = "true") boolean success,
            @Schema(description = "Error message if failed") String error) {}
}
