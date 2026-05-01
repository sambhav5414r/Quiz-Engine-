package com.Quiz.app.QuizApp.repository;

import com.Quiz.app.QuizApp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    @Query(value = """
        SELECT * FROM questions q
        WHERE q.id NOT IN (
            SELECT a.question_id FROM answers a WHERE a.session_id = :sessionId
        )
        ORDER BY RAND()
        LIMIT 5
    """, nativeQuery = true)
    List<Question> getUniqueQuestions(Long sessionId);
}
