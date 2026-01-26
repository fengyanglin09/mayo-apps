//package edu.mayo.lt.rtubackend.integration.sftp;
//
//import java.io.File;
//import java.nio.file.Files;
//
//import edu.mayo.lt.rtubackend.exception.SftpProcessingException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class SftpFileProcessor {
//
//    public void process(File localFile) {
//        try {
//            // Example: read content (replace with your real parsing/logic)
//            String content = Files.readString(localFile.toPath());
//
//            // TODO: validate, parse CSV, transform, write to DB, publish event, etc.
//            if (content.isBlank()) {
//                throw new IllegalStateException("Empty file");
//            }
//        }catch (Exception e) {
//            throw new SftpProcessingException("Failed processing " + localFile.getName(), e);
//        }
//    }
//}
