
package com.mycompany.companycfeedbacksystem.database;

import com.mycompany.companycfeedbacksystem.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

  public static Connection getConnection() throws SQLException {

    return DriverManager.getConnection(
            DatabaseConfig.getUrl(),
            DatabaseConfig.getUsername(),
            DatabaseConfig.getPassword()
    );
}

    public static void testConnection() {

        try (Connection connection = getConnection()) {

            System.out.println("MySQL connection successful!");
            System.out.println("Database: "
                    + connection.getCatalog());

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
