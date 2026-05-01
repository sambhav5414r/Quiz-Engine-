package com.Quiz.app.QuizApp.controller;

import com.Quiz.app.QuizApp.DTO.AnswerRequestDTO;
import com.Quiz.app.QuizApp.DTO.QuestionDTO;
import com.Quiz.app.QuizApp.DTO.ResultDTO;
import com.Quiz.app.QuizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService service;

    @PostMapping("/start")
    public Long startQuiz(@RequestParam Long userId) {
        return service.startQuiz(userId);
    }

    @GetMapping("/questions/{sessionId}")
    public List<QuestionDTO> getQuestions(@PathVariable Long sessionId) {
        return service.getQuestions(sessionId);
    }

    @PostMapping("/answer")
    public Map<String, Object> submitAnswer(@RequestBody AnswerRequestDTO request) {

        boolean correct = service.submitAnswer(request);

        return Map.of(
                "correct", correct,
                "message", correct ? "Correct" : "Incorrect"
        );
    }

    @GetMapping("/result/{sessionId}")
    public ResultDTO getResult(@PathVariable Long sessionId) {
        return service.getResult(sessionId);
    }
}
