package lk.sliit.feedback;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Main entry point for the SLIIT Anonymous Student Feedback System.
 * EC2493 Object Oriented Programming Semester Project - Group 3.
 */
@SpringBootApplication
@EnableAsync
public class FeedbackApplication {

    public static void main(String[] args) {
        SpringApplication.run(FeedbackApplication.class, args);
    }
}
