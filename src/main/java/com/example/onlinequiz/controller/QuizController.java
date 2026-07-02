package com.example.onlinequiz.controller; // package for controllers handling quiz HTTP endpoints

import com.example.onlinequiz.model.QuizQuestion; // Import the quiz question model class
import org.springframework.http.ResponseEntity; // Used to return HTTP status and body data
import org.springframework.web.bind.annotation.GetMapping; // Maps GET HTTP requests to methods
import org.springframework.web.bind.annotation.PostMapping; // Maps POST HTTP requests to methods
import org.springframework.web.bind.annotation.RequestBody; // Binds JSON request bodies to method arguments
import org.springframework.web.bind.annotation.RequestMapping; // Defines the controller base path
import org.springframework.web.bind.annotation.RestController; // Marks the class as a REST controller

import java.util.ArrayList; // Used to create a list of quiz questions
import java.util.HashMap; // Used to build the score response payload
import java.util.List; // Represents a list of items
import java.util.Map; // Represents key/value data structures

@RestController // Indicates this controller returns JSON responses
@RequestMapping("/api/quiz") // Base URI for all quiz-related endpoints
public class QuizController {

    @GetMapping("/questions") // Defines GET /api/quiz/questions endpoint
    public List<QuizQuestion> getQuestions() {
        // Returns the list of questions available for the quiz
        List<QuizQuestion> questions = new ArrayList<>(); // Build a list of sample quiz questions
        questions.add(new QuizQuestion(
                "What is the capital of India?",
                List.of("Mumbai", "Delhi", "Bangalore", "Chennai"),
                1));
        questions.add(new QuizQuestion(
                "Which language is used for web page scripting?",
                List.of("Java", "Python", "JavaScript", "C#"),
                2));
        questions.add(new QuizQuestion(
                "What is 5 + 7?",
                List.of("10", "11", "12", "13"),
                2));
        questions.add(new QuizQuestion(
                "Which Spring module supports REST APIs?",
                List.of("Spring Data", "Spring MVC", "Spring Security", "Spring Batch"),
                1));
        return questions; // Return the sample quiz questions to the frontend
    }

    @PostMapping("/submit") // Defines POST /api/quiz/submit endpoint
    public ResponseEntity<Map<String, Object>> submitQuiz(@RequestBody List<Integer> answers) {
        // Receives the selected answer indices for each question from the frontend
        List<QuizQuestion> questions = getQuestions(); // Retrieve the same question set again
        int score = 0; // Initialize score accumulator
        for (int i = 0; i < questions.size() && i < answers.size(); i++) {
            // Iterate through each question and compare the submitted answer index
            if (answers.get(i) == questions.get(i).getCorrectOption()) {
                score++; // Increase score for each correct answer
            }
        }
        Map<String, Object> result = new HashMap<>(); // Create response payload with score details
        result.put("score", score); // Store the raw score in the response
        result.put("total", questions.size()); // Store total number of questions
        result.put("message", "Quiz submitted successfully"); // Add a user-friendly message
        return ResponseEntity.ok(result); // Return the score response as JSON
    }
}
