package com.quizApp.quiz_service.feign;
import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.quizApp.quiz_service.model.questionWrapper;
import com.quizApp.quiz_service.model.response;

@FeignClient("QUESTION-SERVICE")
public interface quizInterface {
	@GetMapping("question/generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String categoryName);
	
	@PostMapping("question/getQuestions")
	public ResponseEntity<List<questionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionIds);
	
	@PostMapping("question/getScore")
	public ResponseEntity<Integer> getScore(@RequestBody List<response> responses);
}
