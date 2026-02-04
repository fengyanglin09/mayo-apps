package edu.mayo.lt.rtubackend.integration.sftp.controller;

import edu.mayo.lt.rtubackend.integration.sftp.config.SftpProps;
import edu.mayo.lt.rtubackend.integration.sftp.service.SftpUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/sftp")
@RequiredArgsConstructor
public class SftpUploadController {

    private final SftpUploadService uploadService;
    private final SftpProps sftpProps;


    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("files") List<MultipartFile> files) {
        if (files == null || files.isEmpty()) {
            return ResponseEntity.badRequest().body(
                    new SftpUploadService.UploadResponse(false, List.of(new SftpUploadService.FileResult(null, null, false, "No files provided")))
            );
        }

        SftpUploadService.UploadResponse resp = uploadService.upload(files, sftpProps.remote().inboundDir());
        // If you prefer: return 207 Multi-Status on partial failures.
        return ResponseEntity.ok(resp);
    }

}
