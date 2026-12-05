
package com.mycompany.repository;

import com.mycompany.model.FeedbackSession;
import com.mycompany.companycfeedbacksystem.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Optional;

public class SessionRepository implements Repository<FeedbackSession, String> {

    @Override
    public void save(FeedbackSession object) {

        String sql = """
                INSERT INTO feedback_sessions
                (session_id, module_id, semester_id, start_date,
                 end_date, session_status, minimum_responses)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, object.getSessionId());
            statement.setString(2, object.getModuleId());
            statement.setString(3, object.getSemesterId());

            if (object.getStartDate() != null) {
                statement.setDate(4,
                        java.sql.Date.valueOf(object.getStartDate()));
            } else {
                statement.setNull(4, Types.DATE);
            }

            if (object.getEndDate() != null) {
                statement.setDate(5,
                        java.sql.Date.valueOf(object.getEndDate()));
            } else {
                statement.setNull(5, Types.DATE);
            }

            statement.setString(6, object.getSessionStatus());
            statement.setInt(7, object.getMinimumResponses());

            statement.executeUpdate();

            System.out.println("Session saved successfully!");

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save session.", e);
        }
    }

    @Override
    public Optional<FeedbackSession> findById(String id) {

        String sql = """
                SELECT session_id, module_id, semester_id, start_date,
                       end_date, session_status, minimum_responses
                FROM feedback_sessions
                WHERE session_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    java.sql.Date startDate =
                            resultSet.getDate("start_date");

                    java.sql.Date endDate =
                            resultSet.getDate("end_date");

                    FeedbackSession session = new FeedbackSession(
                            resultSet.getString("session_id"),
                            resultSet.getString("module_id"),
                            resultSet.getString("semester_id"),
                            startDate != null ? startDate.toLocalDate() : null,
                            endDate != null ? endDate.toLocalDate() : null,
                            resultSet.getString("session_status"),
                            resultSet.getInt("minimum_responses")
                    );

                    return Optional.of(session);
                }

                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to find session.", e);
        }
    }
}
