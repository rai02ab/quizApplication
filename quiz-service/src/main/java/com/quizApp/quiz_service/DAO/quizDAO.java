package com.quizApp.quiz_service.DAO;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quizApp.quiz_service.model.quiz;

public interface quizDAO extends JpaRepository<quiz,Integer>{

}
