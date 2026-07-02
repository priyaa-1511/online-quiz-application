package com.example.onlinequiz.model; // package that groups domain model classes

import java.util.List; // Supports a list of answer options for each question

public class QuizQuestion { // Represents a quiz question and its answer choices

    private String question; // The question text shown to the user
    private List<String> options; // List of possible answer options
    private int correctOption; // Index of the correct option in the list

    public QuizQuestion() {
        // Default constructor for serialization and object creation
    }

    public QuizQuestion(String question, List<String> options, int correctOption) {
        // Constructor to initialize the quiz question with data
        this.question = question;
        this.options = options;
        this.correctOption = correctOption;
    }

    public String getQuestion() {
        return question; // Return the question text
    }

    public void setQuestion(String question) {
        this.question = question; // Set the question text
    }

    public List<String> getOptions() {
        return options; // Return the list of answer options
    }

    public void setOptions(List<String> options) {
        this.options = options; // Set the answer options
    }

    public int getCorrectOption() {
        return correctOption; // Return the correct answer index
    }

    public void setCorrectOption(int correctOption) {
        this.correctOption = correctOption; // Set the correct answer index
    }
}
