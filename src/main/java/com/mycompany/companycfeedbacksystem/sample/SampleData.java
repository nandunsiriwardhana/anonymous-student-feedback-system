
package com.mycompany.companycfeedbacksystem.sample;

import com.mycompany.companycfeedbacksystem.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

public class SampleData {

    // Insert lecturer, module and semester
    public static void insertData() {

        String lecturerSQL = """
            INSERT IGNORE INTO lecturers
            (lecturer_id, lecturer_name, email)
            VALUES (?, ?, ?)
            """;

        String moduleSQL = """
            INSERT IGNORE INTO modules
            (module_id, module_code, module_name, lecturer_id)
            VALUES (?, ?, ?, ?)
            """;

        String semesterSQL = """
            INSERT IGNORE INTO semesters
            (semester_id, semester_name, academic_year)
            VALUES (?, ?, ?)
            """;

        try (Connection connection =
                DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                // Insert lecturer
                try (PreparedStatement ps =
                        connection.prepareStatement(lecturerSQL)) {

                    ps.setString(1, "L001");
                    ps.setString(2, "John Smith");
                    ps.setString(3, "john.smith@example.com");

                    ps.executeUpdate();
                }

                // Insert module
                try (PreparedStatement ps =
                        connection.prepareStatement(moduleSQL)) {

                    ps.setString(1, "M001");
                    ps.setString(2, "EC1022");
                    ps.setString(3, "Electrical Systems");
                    ps.setString(4, "L001");

                    ps.executeUpdate();
                }

                // Insert semester
                try (PreparedStatement ps =
                        connection.prepareStatement(semesterSQL)) {

                    ps.setString(1, "S001");
                    ps.setString(2, "Semester 1");
                    ps.setInt(3, 2026);

                    ps.executeUpdate();
                }

                connection.commit();

                System.out.println(
                    "Sample lecturer, module and semester inserted successfully!"
                );

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }

        } catch (SQLException e) {

            System.out.println("Error inserting sample data!");
            e.printStackTrace();
        }
    }


    // Insert sample feedback session
    public static void insertSampleSession() {

        String sql = """
            INSERT IGNORE INTO feedback_sessions
            (session_id, module_id, semester_id, start_date,
             end_date, session_status, minimum_responses)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection connection =
                DatabaseConnection.getConnection();
             PreparedStatement ps =
                connection.prepareStatement(sql)) {

            ps.setString(1, "FS001");
            ps.setString(2, "M001");
            ps.setString(3, "S001");

            ps.setDate(4,
                    java.sql.Date.valueOf("2026-01-01"));

            ps.setDate(5,
                    java.sql.Date.valueOf("2026-12-31"));

            ps.setString(6, "CLOSED");
            ps.setInt(7, 5);

            ps.executeUpdate();

            System.out.println(
                "Sample feedback session inserted successfully!"
            );

        } catch (SQLException e) {

            System.out.println(
                "Error inserting sample feedback session!"
            );

            e.printStackTrace();
        }
    }



    // Insert sample questions
    public static void insertSampleQuestions() {

        String sql = """
            INSERT IGNORE INTO questions
            (question_id, session_id, question_text,
             question_type, display_order)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection connection =
                DatabaseConnection.getConnection();
             PreparedStatement ps =
                connection.prepareStatement(sql)) {

            String[][] questions = {
                {"Q001", "How clearly did the lecturer explain the subject?", "RATING", "1"},
                {"Q002", "How engaging were the lectures?", "RATING", "2"},
                {"Q003", "How useful were the learning materials?", "RATING", "3"},
                {"Q004", "How effective were the practical sessions?", "RATING", "4"},
                {"Q005", "What improvements would you suggest for this module?", "TEXT", "5"}
            };

            for (String[] question : questions) {

                ps.setString(1, question[0]);
                ps.setString(2, "FS001");
                ps.setString(3, question[1]);
                ps.setString(4, question[2]);
                ps.setInt(5, Integer.parseInt(question[3]));

                ps.addBatch();
            }

            ps.executeBatch();

            System.out.println(
                "Sample questions inserted successfully!"
            );

        } catch (SQLException e) {

            System.out.println(
                "Error inserting sample questions!"
            );

            e.printStackTrace();
        }
    }




    // Insert 150 synthetic sample answers using a transaction
    public static void insertSampleResponses() {

        String[] questionIds = {
            "Q001", "Q002", "Q003", "Q004"
        };

        int[][] ratings = {

            {5,4,4,5,3,4,5,4,3,5,4,4,5,3,4,
             5,4,4,3,5,4,5,4,3,5,4,4,5,3,4},

            {4,5,3,4,5,4,4,3,5,4,5,4,3,4,5,
             4,5,3,4,4,5,4,3,5,4,4,5,3,4,5},

            {4,3,5,4,4,5,3,4,5,4,3,5,4,4,5,
             3,4,5,4,3,5,4,4,3,5,4,5,3,4,5},

            {5,4,3,4,5,4,3,5,4,4,5,3,4,5,4,
             3,5,4,4,5,3,4,5,4,3,5,4,4,5,3}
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
            SELECT COUNT(*)
            FROM responses
            WHERE session_id = ?
            """;

        String insertSQL = """
            INSERT INTO responses
            (session_id, question_id, answer_text, rating_value)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection connection =
                DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                // Check whether sample responses already exist
                int existingResponses = 0;

                try (PreparedStatement checkStatement =
                        connection.prepareStatement(checkSQL)) {

                    checkStatement.setString(1, "FS001");

                    try (ResultSet rs =
                            checkStatement.executeQuery()) {

                        if (rs.next()) {
                            existingResponses = rs.getInt(1);
                        }
                    }
                }

                if (existingResponses > 0) {

                    System.out.println(
                        "Responses already exist for FS001. "
                        + "Found " + existingResponses
                        + " records. Skipping sample insertion."
                    );

                    connection.rollback();
                    return;
                }

                // Insert sample responses
                try (PreparedStatement ps =
                        connection.prepareStatement(insertSQL)) {

                    // Insert 30 ratings for Q001-Q004
                    for (int q = 0; q < questionIds.length; q++) {

                        for (int i = 0; i < 30; i++) {

                            ps.setString(1, "FS001");
                            ps.setString(2, questionIds[q]);

                            ps.setNull(3, Types.LONGVARCHAR);
                            ps.setInt(4, ratings[q][i]);

                            ps.addBatch();
                        }
                    }

                    // Insert 30 text answers for Q005
                    for (int i = 0; i < 30; i++) {

                        ps.setString(1, "FS001");
                        ps.setString(2, "Q005");

                        ps.setString(
                            3,
                            comments[i % comments.length]
                        );

                        ps.setNull(4, Types.INTEGER);

                        ps.addBatch();
                    }

                    // Execute all 150 insert operations
                    ps.executeBatch();
                }

                // Verify inserted record count
                try (PreparedStatement checkStatement =
                        connection.prepareStatement(checkSQL)) {

                    checkStatement.setString(1, "FS001");

                    try (ResultSet rs =
                            checkStatement.executeQuery()) {

                        if (rs.next()) {

                            int total = rs.getInt(1);

                            if (total != 150) {
                                throw new SQLException(
                                    "Expected 150 sample responses, "
                                    + "but found " + total
                                );
                            }
                        }
                    }
                }

                // Save all 150 responses together
                connection.commit();

                System.out.println(
                    "150 anonymous sample answers inserted successfully!"
                );

            } catch (SQLException e) {

                // Undo all response insertions if an error occurs
                connection.rollback();

                throw e;
            }

        } catch (SQLException e) {

            System.out.println(
                "Error inserting sample responses. "
                + "Transaction rolled back!"
            );

            e.printStackTrace();
        }
    }
}
