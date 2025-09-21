package com.InterviewsQuestionPrc.aopdemo.service.impl;

import com.InterviewsQuestionPrc.aopdemo.dto.UserDTO;
import com.InterviewsQuestionPrc.aopdemo.entity.User;
import com.InterviewsQuestionPrc.aopdemo.exception.UserNotFoundException;
import com.InterviewsQuestionPrc.aopdemo.repository.UserRepository;
import com.InterviewsQuestionPrc.aopdemo.service.UserService;
import com.InterviewsQuestionPrc.aopdemo.validation.UserValidator;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserValidator userValidator;

    public UserServiceImpl(UserRepository userRepository, UserValidator userValidator) {
        this.userRepository = userRepository;
        this.userValidator = userValidator;
    }

    @Override
    public User createUser(UserDTO dto) {
        userValidator.validate(dto);
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }
}