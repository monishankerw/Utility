package com.InterviewsQuestionPrc.aopdemo.service;


import com.InterviewsQuestionPrc.aopdemo.dto.UserDTO;
import com.InterviewsQuestionPrc.aopdemo.entity.User;

public interface UserService {
    User createUser(UserDTO dto);
    User getUserById(Long id);
}