package com.cloudlms.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.cloudlms.s3.S3UploadService;

@RestController
@RequestMapping("/api/s3")
@CrossOrigin(origins = "*")
public class S3Controller {

    private final S3UploadService s3UploadService;

    public S3Controller(S3UploadService s3UploadService) {
        this.s3UploadService = s3UploadService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("role") String role) {

        if (!"teacher".equalsIgnoreCase(role)) {
            return ResponseEntity.status(403)
                    .body("Only teachers can upload files");
        }

        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("File is empty");
        }

        String url = s3UploadService.uploadFile(file);
        return ResponseEntity.ok(url);
    }

    @PostMapping("/upload-multiple")
    public ResponseEntity<List<String>> uploadMultipleFiles(
            @RequestParam("files") MultipartFile[] files,
            @RequestParam("role") String role) {

        if (!"teacher".equalsIgnoreCase(role)) {
            return ResponseEntity.status(403).build();
        }

        if (files == null || files.length == 0) {
            return ResponseEntity.badRequest().build();
        }

        List<String> uploadedUrls = new ArrayList<>();

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                uploadedUrls.add(s3UploadService.uploadFile(file));
            }
        }

        return ResponseEntity.ok(uploadedUrls);
    }

   @GetMapping("/download")
public ResponseEntity<byte[]> downloadFile(
        @RequestParam("key") String key) {

    try {

        byte[] data =
                s3UploadService.downloadFile(key);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + key + "\"")
                .body(data);

    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.internalServerError().build();
    }
}
}