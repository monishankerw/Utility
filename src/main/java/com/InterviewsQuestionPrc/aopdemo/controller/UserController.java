package com.InterviewsQuestionPrc.aopdemo.controller;

import com.InterviewsQuestionPrc.aopdemo.dto.UserDTO;
import com.InterviewsQuestionPrc.aopdemo.entity.User;
import com.InterviewsQuestionPrc.aopdemo.service.UserService;
import com.InterviewsQuestionPrc.aopdemo.util.ResponseBuilder;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody @Valid UserDTO dto) {
        return ResponseBuilder.success(userService.createUser(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id) {
        return ResponseBuilder.success(userService.getUserById(id));
    }
}