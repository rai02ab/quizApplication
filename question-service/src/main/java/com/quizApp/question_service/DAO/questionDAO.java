package com.quizApp.question_service.DAO;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.quizApp.question_service.model.question;

@Repository
public interface questionDAO extends JpaRepository<question,Integer> {
List<question> findByCategory(String category);
	
	@Query(value = "SELECT q.id FROM question q WHERE q.category=:category ORDER BY RAND() LIMIT 5",nativeQuery = true)
	List<Integer> findRandomQuestionsByCategory(String category);

}
