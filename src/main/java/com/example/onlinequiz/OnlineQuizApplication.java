package com.example.onlinequiz; // package declaration matching the source folder structure

import org.springframework.boot.SpringApplication; // Spring Boot helper to launch the application
import org.springframework.boot.autoconfigure.SpringBootApplication; // Enables Spring Boot auto-configuration

@SpringBootApplication // Marks this as the main Spring Boot application class
public class OnlineQuizApplication {

    public static void main(String[] args) {
        // Bootstraps the Spring application context and starts the embedded server
        SpringApplication.run(OnlineQuizApplication.class, args);
    }
}
