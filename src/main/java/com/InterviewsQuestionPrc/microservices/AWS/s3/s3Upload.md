
# AWS S3 and Java Integration

## **1. Difference Between S3 Standard and S3 Glacier**

Amazon S3 offers multiple storage classes tailored to different use cases. Below is a comparison between **S3 Standard** and **S3 Glacier**:

| **Feature**             | **S3 Standard**                                   | **S3 Glacier**                                  |
|-------------------------|--------------------------------------------------|------------------------------------------------|
| **Purpose**             | General-purpose storage for frequently accessed data. | Archival storage for infrequently accessed data. |
| **Access Time**         | Milliseconds.                                    | Minutes to hours, depending on the retrieval option. |
| **Cost**                | Higher storage cost but lower retrieval cost.    | Lower storage cost but higher retrieval cost.  |
| **Use Case**            | Real-time applications needing fast access.      | Long-term backups, compliance, or archival data. |
| **Durability**          | 99.999999999% (11 9s).                           | Same durability as S3 Standard.                |
| **Availability**        | 99.99%.                                          | Lower availability compared to S3 Standard.    |
| **Minimum Storage Duration** | No minimum duration requirement.               | Minimum storage duration of 90 or 180 days depending on Glacier storage class. |
| **Retrieval Options**   | Instant retrieval.                               | Options include Standard (3-5 minutes), Expedited (1-5 minutes), and Bulk (5-12 hours). |

---

## **2. Generate a Pre-Signed URL in Java**

Pre-signed URLs allow temporary access to S3 objects.

### **Code Example**
```java
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest;
import software.amazon.awssdk.services.s3.presigner.model.PresignedGetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

import java.time.Duration;

public class S3PresignedUrlExample {
    public static void main(String[] args) {
        String bucketName = "your-bucket-name";
        String keyName = "example-file.txt";

        // Create an S3 presigner
        S3Presigner presigner = S3Presigner.builder()
                .region(Region.US_EAST_1)
                .credentialsProvider(ProfileCredentialsProvider.create())
                .build();

        try {
            // Create a GetObjectRequest
            GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                    .bucket(bucketName)
                    .key(keyName)
                    .build();

            // Create a PresignedGetObjectRequest
            GetObjectPresignRequest presignRequest = GetObjectPresignRequest.builder()
                    .getObjectRequest(getObjectRequest)
                    .signatureDuration(Duration.ofMinutes(15)) // URL valid for 15 minutes
                    .build();

            PresignedGetObjectRequest presignedRequest = presigner.presignGetObject(presignRequest);

            System.out.println("Presigned URL: " + presignedRequest.url());
        } finally {
            presigner.close();
        }
    }
}

3. Managing Access to S3 Buckets Using IAM Roles

1. Create an IAM Role

Attach S3-specific permissions:

{
    "Version": "2012-10-17",
    "Statement": [
        {
            "Effect": "Allow",
            "Action": [
                "s3:PutObject",
                "s3:GetObject"
            ],
            "Resource": "arn:aws:s3:::your-bucket-name/*"
        }
    ]
}

2. Use IAM Role in Java

Automatically fetch credentials when running on an EC2 instance or Lambda:

S3Client s3Client = S3Client.builder()
        .region(Region.US_EAST_1)
        .build();

4. Design a File Upload Service Using S3 and Java

Architecture
	•	Frontend: A UI (React/Angular) allows users to upload files.
	•	Backend: A Spring Boot API handles file processing and uploads.
	•	Storage: Amazon S3 for file storage.

Spring Boot API Example

@RestController
public class FileUploadController {
    private final S3Client s3Client;

    public FileUploadController() {
        this.s3Client = S3Client.builder()
                .region(Region.US_EAST_1)
                .build();
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        String bucketName = "your-bucket-name";
        String keyName = file.getOriginalFilename();

        try {
            PutObjectRequest request = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(keyName)
                    .build();

            s3Client.putObject(request, RequestBody.fromBytes(file.getBytes()));
            return ResponseEntity.ok("File uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error uploading file: " + e.getMessage());
        }
    }
}

5. Ensuring Secure Access to Uploaded Files

Best Practices
	1.	Bucket Policies
Example policy to allow access only from specific IPs:

{
    "Version": "2012-10-17",
    "Statement": [
        {
            "Effect": "Deny",
            "Principal": "*",
            "Action": "s3:*",
            "Resource": "arn:aws:s3:::your-bucket-name/*",
            "Condition": {
                "NotIpAddress": {
                    "aws:SourceIp": "203.0.113.0/24"
                }
            }
        }
    ]
}


	2.	Encryption
Enable server-side encryption:

PutObjectRequest request = PutObjectRequest.builder()
        .bucket(bucketName)
        .key(keyName)
        .serverSideEncryption(ServerSideEncryption.AES256)
        .build();


	3.	Pre-Signed URLs
Generate temporary URLs for accessing uploaded files securely.
	4.	Access Logging
Enable access logging for monitoring unauthorized access attempts.

