package edu.mayo.lt.rtubackend.integration.sftp.controller;

import edu.mayo.lt.rtubackend.integration.sftp.config.SftpProps;
import edu.mayo.lt.rtubackend.integration.sftp.service.SftpUploadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping({"/api/sftp", "/external/sftp"})
@RequiredArgsConstructor
public class SftpUploadController {

    private final SftpUploadService uploadService;
    private final SftpProps sftpProps;


    @Operation(
            summary = "Upload one or more files, combined file size limit of 50MB",
            description = "Accepts multipart/form-data with one or more files under the `files` field."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Upload processed",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = SftpUploadService.UploadResponse.class))
    )
    @ApiResponse(responseCode = "400", description = "No files provided")
    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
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
