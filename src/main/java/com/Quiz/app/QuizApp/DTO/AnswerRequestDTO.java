package com.Quiz.app.QuizApp.DTO;

public class AnswerRequestDTO {

    private Long sessionId;
    private Long questionId;
    private String selectedOption;

    public AnswerRequestDTO() {}

    public AnswerRequestDTO(Long sessionId, Long questionId, String selectedOption) {
        this.sessionId = sessionId;
        this.questionId = questionId;
        this.selectedOption = selectedOption;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getSelectedOption() {
        return selectedOption;
    }

    public void setSelectedOption(String selectedOption) {
        this.selectedOption = selectedOption;
    }
}
