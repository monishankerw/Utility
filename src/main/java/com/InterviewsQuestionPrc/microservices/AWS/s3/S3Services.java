package com.InterviewsQuestionPrc.microservices.AWS.s3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;

import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Service
public class S3Services {

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    @Value("${aws.s3.region}")
    private String region;

    @Value("${aws.s3.access-key}")
    private String accessKey;

    @Value("${aws.s3.secret-key}")
    private String secretKey;

    // Create S3Client
    private S3Client createS3Client() {
        return S3Client.builder()
                .region(Region.of(region))
                .credentialsProvider(
                        StaticCredentialsProvider.create(AwsBasicCredentials.create(accessKey, secretKey))
                )
                .build();
    }

    // Upload File
    public String uploadFile(MultipartFile file, String description) {
        S3Client s3Client = createS3Client();

        try {
            String keyName = description + "_" + file.getOriginalFilename();

            // Prepare metadata
            Map<String, String> metadata = new HashMap<>();
            metadata.put("Description", description);

            // Build the request to include metadata
            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(keyName)
                    .contentType(file.getContentType())  // Include Content-Type
                    .metadata(metadata)  // Add custom metadata
                    .build();

            // Upload the file
            s3Client.putObject(request, software.amazon.awssdk.core.sync.RequestBody.fromBytes(file.getBytes()));
            return keyName;

        } catch (S3Exception e) {
            String errorMessage = "S3 error occurred while uploading the file: " + e.getMessage();
            throw new RuntimeException(errorMessage, e);
        } catch (IOException e) {
            String errorMessage = "I/O error occurred while reading the file: " + e.getMessage();
            throw new RuntimeException(errorMessage, e);
        } catch (Exception e) {
            String errorMessage = "Unexpected error occurred during file upload: " + e.getMessage();
            throw new RuntimeException(errorMessage, e);
        }
    }

    // Generate Pre-signed URL
    public URL generatePresignedUrl(String fileName) {
        S3Presigner presigner = S3Presigner.builder()
                .region(Region.of(region))
                .credentialsProvider(
                        StaticCredentialsProvider.create(AwsBasicCredentials.create(accessKey, secretKey))
                )
                .build();

        try {
            // Create a GetObjectRequest
            GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                    .bucket(bucketName)
                    .key(fileName)
                    .build();

            // Create a PresignedGetObjectRequest
            GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                    .getObjectRequest(getObjectRequest)
                    .signatureDuration(Duration.ofMinutes(15))
                    .build();

            // Generate the URL
            PresignedGetObjectRequest presignedRequest = presigner.presignGetObject(presignRequest);
            return presignedRequest.url();
        } catch (S3Exception e) {
            throw new RuntimeException("Error generating pre-signed URL: " + e.getMessage(), e);
        } finally {
            presigner.close();
        }
    }
}