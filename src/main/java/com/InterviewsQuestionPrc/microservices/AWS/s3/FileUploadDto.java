package com.InterviewsQuestionPrc.microservices.AWS.s3;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileUploadDto {
    private String description;
    private String fileName;
}
