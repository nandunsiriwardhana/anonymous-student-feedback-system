
package com.mycompany.companycfeedbacksystem.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSchema {

    public static void createTables() {

        String[] queries = {

            // 1. Lecturers table
            """
            CREATE TABLE IF NOT EXISTS lecturers (
                lecturer_id VARCHAR(20) PRIMARY KEY,
                lecturer_name VARCHAR(100) NOT NULL,
                email VARCHAR(150) UNIQUE NOT NULL
            )
            """,

            // 2. Modules table
            """
            CREATE TABLE IF NOT EXISTS modules (
                module_id VARCHAR(20) PRIMARY KEY,
                module_code VARCHAR(20) UNIQUE NOT NULL,
                module_name VARCHAR(150) NOT NULL,
                lecturer_id VARCHAR(20),

                FOREIGN KEY (lecturer_id)
                    REFERENCES lecturers(lecturer_id)
            )
            """,

            // 3. Semesters table
            """
            CREATE TABLE IF NOT EXISTS semesters (
                semester_id VARCHAR(20) PRIMARY KEY,
                semester_name VARCHAR(50) NOT NULL,
                academic_year INT NOT NULL
            )
            """,

            // 4. Feedback sessions table
            """
            CREATE TABLE IF NOT EXISTS feedback_sessions (
                session_id VARCHAR(20) PRIMARY KEY,
                module_id VARCHAR(20) NOT NULL,
                semester_id VARCHAR(20) NOT NULL,
                start_date DATE,
                end_date DATE,
                session_status VARCHAR(30) NOT NULL DEFAULT 'SCHEDULED',
                minimum_responses INT NOT NULL DEFAULT 5,

                CONSTRAINT chk_session_dates
                    CHECK (
                        start_date IS NULL
                        OR end_date IS NULL
                        OR end_date >= start_date
                    ),

                CONSTRAINT chk_minimum_responses
                    CHECK (minimum_responses >= 1),

                FOREIGN KEY (module_id)
                    REFERENCES modules(module_id),

                FOREIGN KEY (semester_id)
                    REFERENCES semesters(semester_id)
            )
            """,

            // 5. Questions table
            """
            CREATE TABLE IF NOT EXISTS questions (
                question_id VARCHAR(20) PRIMARY KEY,
                session_id VARCHAR(20) NOT NULL,
                question_text TEXT NOT NULL,
                question_type VARCHAR(30) NOT NULL,
                display_order INT NOT NULL,

                CONSTRAINT chk_display_order
                    CHECK (display_order > 0),

                CONSTRAINT uq_session_question_order
                    UNIQUE (session_id, display_order),

                CONSTRAINT uq_session_question
                    UNIQUE (session_id, question_id),

                FOREIGN KEY (session_id)
                    REFERENCES feedback_sessions(session_id)
            )
            """,

            // 6. Access codes table
            """
            CREATE TABLE IF NOT EXISTS access_codes (
                code_id INT AUTO_INCREMENT PRIMARY KEY,
                session_id VARCHAR(20) NOT NULL,
                code_hash VARCHAR(255) NOT NULL UNIQUE,
                is_used BOOLEAN NOT NULL DEFAULT FALSE,

                FOREIGN KEY (session_id)
                    REFERENCES feedback_sessions(session_id)
            )
            """,

            // 7. Responses table
            // No student ID or access-code reference.
            """
            CREATE TABLE IF NOT EXISTS responses (
                response_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                session_id VARCHAR(20) NOT NULL,
                question_id VARCHAR(20) NOT NULL,
                answer_text TEXT,
                rating_value INT,

                CONSTRAINT chk_rating_value
                    CHECK (
                        rating_value IS NULL
                        OR rating_value BETWEEN 1 AND 5
                    ),

                FOREIGN KEY (session_id, question_id)
                    REFERENCES questions(session_id, question_id)
            )
            """,

            // 8. Staff users table
            """
            CREATE TABLE IF NOT EXISTS staff_users (
                staff_id VARCHAR(20) PRIMARY KEY,
                full_name VARCHAR(100) NOT NULL,
                email VARCHAR(150) UNIQUE NOT NULL,
                password_hash VARCHAR(255) NOT NULL,
                password_salt VARCHAR(255),
                user_role VARCHAR(30) NOT NULL,
                account_status VARCHAR(20) DEFAULT 'ACTIVE'
            )
            """,

            // 9. Reports table
            """
            CREATE TABLE IF NOT EXISTS reports (
                report_id INT AUTO_INCREMENT PRIMARY KEY,
                session_id VARCHAR(20) NOT NULL,
                generated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                report_status VARCHAR(30) DEFAULT 'PENDING_APPROVAL',
                file_path VARCHAR(255),

                FOREIGN KEY (session_id)
                    REFERENCES feedback_sessions(session_id)
            )
            """,

            // 10. Audit logs table
            """
            CREATE TABLE IF NOT EXISTS audit_logs (
                log_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                staff_id VARCHAR(20),
                action_description TEXT NOT NULL,
                action_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                FOREIGN KEY (staff_id)
                    REFERENCES staff_users(staff_id)
            )
            """
        };

        try (Connection connection =
                     DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {

            for (String query : queries) {
                statement.executeUpdate(query);
            }

            System.out.println(
                "All database tables created successfully!"
            );

        } catch (SQLException e) {

            System.out.println("Error creating database tables!");
            e.printStackTrace();
        }
    }
}
