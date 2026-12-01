
package com.mycompany.companycfeedbacksystem.sample;

import com.mycompany.companycfeedbacksystem.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class SampleData {

    // Insert lecturer, module and semester
    public static void insertData() {

        try (Connection connection =
                DatabaseConnection.getConnection()) {

            String lecturerSQL = """
                INSERT IGNORE INTO lecturers
                (lecturer_id, lecturer_name, email)
                VALUES (?, ?, ?)
                """;

            try (PreparedStatement ps =
                    connection.prepareStatement(lecturerSQL)) {

                ps.setString(1, "L001");
                ps.setString(2, "John Smith");
                ps.setString(3, "john.smith@example.com");
                ps.executeUpdate();
            }

            String moduleSQL = """
                INSERT IGNORE INTO modules
                (module_id, module_code, module_name, lecturer_id)
                VALUES (?, ?, ?, ?)
                """;

            try (PreparedStatement ps =
                    connection.prepareStatement(moduleSQL)) {

                ps.setString(1, "M001");
                ps.setString(2, "EC1022");
                ps.setString(3, "Electrical Systems");
                ps.setString(4, "L001");
                ps.executeUpdate();
            }

            String semesterSQL = """
                INSERT IGNORE INTO semesters
                (semester_id, semester_name, academic_year)
                VALUES (?, ?, ?)
                """;

            try (PreparedStatement ps =
                    connection.prepareStatement(semesterSQL)) {

                ps.setString(1, "S001");
                ps.setString(2, "Semester 1");
                ps.setInt(3, 2026);
                ps.executeUpdate();
            }

            System.out.println("Sample data inserted successfully!");

        } catch (SQLException e) {
            System.out.println("Error inserting sample data!");
            e.printStackTrace();
        }
    }

    // Insert 150 synthetic sample answers
    public static void insertSampleResponses() {

        String[] questionIds = {
            "Q001", "Q002", "Q003", "Q004"
        };

        int[][] ratings = {
            {5,4,4,5,3,4,5,4,3,5,4,4,5,3,4,5,4,4,3,5,4,5,4,3,5,4,4,5,3,4},
            {4,5,3,4,5,4,4,3,5,4,5,4,3,4,5,4,5,3,4,4,5,4,3,5,4,4,5,3,4,5},
            {4,3,5,4,4,5,3,4,5,4,3,5,4,4,5,3,4,5,4,3,5,4,4,3,5,4,5,3,4,5},
            {5,4,3,4,5,4,3,5,4,4,5,3,4,5,4,3,5,4,4,5,3,4,5,4,3,5,4,4,5,3}
        };

        String[] comments = {
            "More practical examples would be helpful.",
            "The lecturer explains concepts clearly.",
            "Additional revision materials would be useful.",
            "The practical sessions are very helpful.",
            "More time for difficult topics would help.",
            "The learning materials are well organized.",
            "Include more real-world applications.",
            "The lectures are interesting and informative.",
            "More opportunities for questions would help.",
            "The module content is relevant and useful."
        };

        String checkSQL = """
            SELECT COUNT(*) FROM responses
            WHERE session_id = 'FS001'
            """;

        String insertSQL = """
            INSERT INTO responses
            (session_id, question_id, answer_text, rating_value)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection connection =
                DatabaseConnection.getConnection()) {

            // Prevent duplicate sample insertion
            try (PreparedStatement checkStatement =
                    connection.prepareStatement(checkSQL);
                 ResultSet rs = checkStatement.executeQuery()) {

                if (rs.next() && rs.getInt(1) > 0) {
                    System.out.println(
                        "Sample responses already exist. Skipping insertion."
                    );
                    return;
                }
            }

            try (PreparedStatement ps =
                    connection.prepareStatement(insertSQL)) {

                // Insert 30 ratings for each of Q001-Q004
                for (int q = 0; q < questionIds.length; q++) {
                    for (int i = 0; i < 30; i++) {

                        ps.setString(1, "FS001");
                        ps.setString(2, questionIds[q]);
                        ps.setNull(3, java.sql.Types.LONGVARCHAR);
                        ps.setInt(4, ratings[q][i]);

                        ps.addBatch();
                    }
                }

                // Insert 30 text answers for Q005
                for (int i = 0; i < 30; i++) {

                    ps.setString(1, "FS001");
                    ps.setString(2, "Q005");
                    ps.setString(3, comments[i % comments.length]);
                    ps.setNull(4, java.sql.Types.INTEGER);

                    ps.addBatch();
                }

                ps.executeBatch();

                System.out.println(
                    "150 anonymous sample answers inserted successfully!"
                );
            }

        } catch (SQLException e) {
            System.out.println("Error inserting sample responses!");
            e.printStackTrace();
        }
    }
}
