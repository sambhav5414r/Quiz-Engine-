package com.Quiz.app.QuizApp.service;

import com.Quiz.app.QuizApp.DTO.AnswerRequestDTO;
import com.Quiz.app.QuizApp.DTO.QuestionDTO;
import com.Quiz.app.QuizApp.DTO.ResultDTO;
import com.Quiz.app.QuizApp.model.Answer;
import com.Quiz.app.QuizApp.model.Question;
import com.Quiz.app.QuizApp.model.QuizSession;
import com.Quiz.app.QuizApp.repository.AnswerRepository;
import com.Quiz.app.QuizApp.repository.QuestionRepository;
import com.Quiz.app.QuizApp.repository.QuizSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private QuizSessionRepository quizSessionRepository;

    public Long startQuiz(Long userId){
        QuizSession session = new QuizSession();
        session.setUserId(userId);
        return quizSessionRepository.save(session).getId();
    }

    public List<QuestionDTO> getQuestions(Long sessionId) {

        List<Question> questions = questionRepository.getUniqueQuestions(sessionId);

        if (questions.isEmpty()) {
            throw new RuntimeException("No more questions available");
        }

        List<QuestionDTO> list = new ArrayList<>();

        for (Question q : questions) {
            QuestionDTO dto = new QuestionDTO();
            dto.setId(q.getId());
            dto.setQuestion(q.getQuestion());
            dto.setOptionA(q.getOptionA());
            dto.setOptionB(q.getOptionB());
            dto.setOptionC(q.getOptionC());
            dto.setOptionD(q.getOptionD());
            list.add(dto);
        }

        return list;
    }

    public boolean submitAnswer(AnswerRequestDTO request) {

        if (!quizSessionRepository.existsById(request.getSessionId())) {
            throw new RuntimeException("Invalid session");
        }

        if (answerRepository.existsBySessionIdAndQuestionId(
                request.getSessionId(), request.getQuestionId())) {
            throw new RuntimeException("Already answered");
        }

        Question q = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() -> new RuntimeException("Question not found"));

        boolean isCorrect = q.getCorrectOption()
                .equalsIgnoreCase(request.getSelectedOption());

        Answer ans = new Answer();
        ans.setSessionId(request.getSessionId());
        ans.setQuestionId(request.getQuestionId());
        ans.setSelectedOption(request.getSelectedOption());
        ans.setCorrect(isCorrect);

        answerRepository.save(ans);

        return isCorrect;
    }

    public ResultDTO getResult(Long sessionId) {

        List<Answer> answers = answerRepository.findBySessionId(sessionId);

        int total = answers.size();
        int correct = 0;

        for (Answer a : answers) {
            if (a.isCorrect()) correct++;
        }

        ResultDTO result = new ResultDTO();
        result.setTotal(total);
        result.setCorrect(correct);
        result.setIncorrect(total - correct);
        result.setDetails(answers);

        return result;
    }
}
