package com.InterviewsQuestionPrc.aopdemo.validation;


import com.InterviewsQuestionPrc.aopdemo.dto.UserDTO;
import org.springframework.stereotype.Component;

@Component
public class UserValidator {
    public void validate(UserDTO dto) {
        if (dto.getName() == null || dto.getName().isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
    }
}