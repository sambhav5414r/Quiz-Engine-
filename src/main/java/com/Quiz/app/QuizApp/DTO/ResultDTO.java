package com.Quiz.app.QuizApp.DTO;

import com.Quiz.app.QuizApp.model.Answer;

import java.util.List;

public class ResultDTO {

    private int total;
    private int correct;
    private int incorrect;
    private List<Answer> details;

    public ResultDTO() {}

    public ResultDTO(int total, int correct, int incorrect, List<Answer> details) {
        this.total = total;
        this.correct = correct;
        this.incorrect = incorrect;
        this.details = details;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public int getCorrect() {
        return correct;
    }

    public void setCorrect(int correct) {
        this.correct = correct;
    }

    public int getIncorrect() {
        return incorrect;
    }

    public void setIncorrect(int incorrect) {
        this.incorrect = incorrect;
    }

    public List<Answer> getDetails() {
        return details;
    }

    public void setDetails(List<Answer> details) {
        this.details = details;
    }
}
