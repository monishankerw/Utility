package com.InterviewsQuestionPrc.aopdemo.util;

import org.springframework.http.ResponseEntity;

public class ResponseBuilder {
    public static <T> ResponseEntity<T> success(T data) {
        return ResponseEntity.ok(data);
    }
}