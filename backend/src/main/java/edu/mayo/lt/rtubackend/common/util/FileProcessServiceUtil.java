package edu.mayo.lt.rtubackend.common.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public final class FileProcessServiceUtil {


    public static String sanitizeFilename(String name) {
        if (name == null || name.isBlank()) return "file";
        name = name.replace("\\", "/");
        name = name.substring(name.lastIndexOf('/') + 1);
        return name.replaceAll("[^a-zA-Z0-9._-]", "_");
    }

    public static String uniqueName(String baseName) {
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String id = UUID.randomUUID().toString().substring(0, 8);
        return ts + "_" + id + "_" + baseName;
    }

}
