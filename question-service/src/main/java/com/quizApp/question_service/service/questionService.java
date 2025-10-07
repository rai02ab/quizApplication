package com.quizApp.question_service.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.quizApp.question_service.DAO.questionDAO;
import com.quizApp.question_service.model.question;
import com.quizApp.question_service.model.questionWrapper;
import com.quizApp.question_service.model.response;

@Service
public class questionService {
	@Autowired
	questionDAO questionDao;
	public ResponseEntity<List<question>> getAllQuestions(){
		try {
		return new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}
	
	

	public ResponseEntity<List<question>> getQuestionsByCategory(String category) {
		// TODO Auto-generated method stub
		try {
			return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}
	
	public ResponseEntity<String> addQuestion(question question) {
		questionDao.save(question);
		return new ResponseEntity<>("success",HttpStatus.CREATED);
	}



	public ResponseEntity<List<Integer>> getQuestionForQuiz(String categoryName) {
		List<Integer> questions = questionDao.findRandomQuestionsByCategory(categoryName);
		return new ResponseEntity<>(questions,HttpStatus.OK);
	}



	public ResponseEntity<List<questionWrapper>> getQuestionFromId(List<Integer> questionIds) {
		List<questionWrapper> wrappers = new ArrayList<>();
		List<question> questions = new ArrayList<>();
		
		for(Integer Id:questionIds) {
			questions.add(questionDao.findById(Id).get());
		}
		
		for(question q:questions){
			questionWrapper wrapper = new questionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
			wrappers.add(wrapper);
		}
		
		return new ResponseEntity<>(wrappers,HttpStatus.OK);
	}



	public ResponseEntity<Integer> getScore(List<response> responses) {
		int right=0;
		
		for(response response:responses) {
			question question = questionDao.findById(response.getId()).get();
			if(response.getResponse().equals(question.getRightAnswer()))
				right++;
		}
		
		return new ResponseEntity<>(right,HttpStatus.OK);
	}
}
