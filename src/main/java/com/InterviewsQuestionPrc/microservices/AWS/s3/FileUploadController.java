package com.InterviewsQuestionPrc.microservices.AWS.s3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URL;

@RestController
@RequestMapping("/api/s3")
public class FileUploadController {

    @Autowired
    private S3Services s3Services;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(
            @RequestParam("description") String description,
            @RequestParam("file") MultipartFile file) {
        try {
            // Call the service to upload the file
            String fileName = s3Services.uploadFile(file, description);
            return ResponseEntity.ok(new FileUploadDto(fileName, description));
        } catch (RuntimeException e) {
            // Handle exception and return an appropriate error message
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("File upload failed", e.getMessage()));
        }
    }

    @GetMapping("/generate-presigned-url/{fileName}")
    public ResponseEntity<String> generatePresignedUrl(@PathVariable String fileName) {
        try {
            URL presignedUrl = s3Services.generatePresignedUrl(fileName);
            return ResponseEntity.ok(presignedUrl.toString());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error generating presigned URL: " + e.getMessage());
        }
    }
}