package com.quizApp.question_service.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quizApp.question_service.model.question;
import com.quizApp.question_service.model.questionWrapper;
import com.quizApp.question_service.model.response;
import com.quizApp.question_service.service.*;
@RestController
@RequestMapping("question")
public class questionController {
	@Autowired
	questionService questionService;
	
	@GetMapping("allQuestions")
	public ResponseEntity<List<question>> getAllQuestion() {
		return questionService.getAllQuestions();
	}
	@GetMapping("category/{category}")
	public ResponseEntity<List<question>> getQuestionsByCategory(@PathVariable String category){
		return questionService.getQuestionsByCategory(category);}
	
	@PostMapping("add")
	public ResponseEntity<String> addQuestion(@RequestBody question question) {
		return questionService.addQuestion(question);
	}
	
	@GetMapping("generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName){
		return questionService.getQuestionForQuiz(categoryName);
	}
	
	@PostMapping("getQuestions")
	public ResponseEntity<List<questionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionIds){
		return questionService.getQuestionFromId(questionIds);
	}
	
	@PostMapping("getScore")
	public ResponseEntity<Integer> getScore(@RequestBody List<response> responses){
		return questionService.getScore(responses);
	}
}
