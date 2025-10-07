package com.quizApp.quiz_service.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.quizApp.quiz_service.DAO.quizDAO;
import com.quizApp.quiz_service.model.questionWrapper;
import com.quizApp.quiz_service.model.quiz;
import com.quizApp.quiz_service.model.response;

@Service
public class quizService {
	@Autowired
	quizDAO quizDao;
	
	@Autowired
	com.quizApp.quiz_service.feign.quizInterface quizInterface;

	public ResponseEntity<String> createQuiz(String category, String title) {
		
		List<Integer> questions = quizInterface.getQuestionsForQuiz(category).getBody();
		quiz quiz = new quiz();
		quiz.setTitle(title);
		quiz.setQuestionIds(questions);
		quizDao.save(quiz);
		
		
		return new ResponseEntity<>("sucess",HttpStatus.CREATED);
	
	}

	public ResponseEntity<List<questionWrapper>> getQuizQuestions(Integer id) {
		quiz quiz =quizDao.findById(id).get();
		List<Integer> questionIds = quiz.getQuestionIds();
		
		ResponseEntity<List<questionWrapper>> questions = quizInterface.getQuestionFromId(questionIds);
		
		
		return questions;
		
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<response> responses) {
		ResponseEntity<Integer> score = quizInterface.getScore(responses);
	
		return score;
	}
}
