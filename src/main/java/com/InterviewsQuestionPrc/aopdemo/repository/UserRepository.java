package com.InterviewsQuestionPrc.aopdemo.repository;

import com.InterviewsQuestionPrc.aopdemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {}