
package com.mycompany.repository;

import com.mycompany.model.Module;
import com.mycompany.companycfeedbacksystem.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class ModuleRepository implements Repository<Module, String> {

    @Override
    public void save(Module object) {

        String sql = """
                INSERT INTO modules
                (module_id, module_code, module_name, lecturer_id)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, object.getModuleId());
            statement.setString(2, object.getModuleCode());
            statement.setString(3, object.getModuleName());
            statement.setString(4, object.getLecturerId());

            statement.executeUpdate();

            System.out.println("Module saved successfully!");

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save module.", e);
        }
    }

    @Override
    public Optional<Module> findById(String id) {

        String sql = """
                SELECT module_id, module_code, module_name, lecturer_id
                FROM modules
                WHERE module_id = ?
                """;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Module module = new Module(
                            resultSet.getString("module_id"),
                            resultSet.getString("module_code"),
                            resultSet.getString("module_name"),
                            resultSet.getString("lecturer_id")
                    );

                    return Optional.of(module);
                }

                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to find module.", e);
        }
    }
}
