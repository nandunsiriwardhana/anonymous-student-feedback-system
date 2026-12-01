
package com.mycompany.companycfeedbacksystem;

import com.mycompany.companycfeedbacksystem.database.DatabaseConnection;
import com.mycompany.companycfeedbacksystem.database.DatabaseSchema;
import com.mycompany.companycfeedbacksystem.sample.SampleData;

public class CompanyCFeedbackSystem {

    public static void main(String[] args) {

        System.out.println("Starting Company C Feedback System...");

        // Step 1: Test database connection
        System.out.println("\n1. Testing MySQL connection...");
        DatabaseConnection.testConnection();

        // Step 2: Create database tables
        System.out.println("\n2. Creating database tables...");
        DatabaseSchema.createTables();

        // Step 3: Insert sample data
        System.out.println("\n3. Inserting sample data...");
        SampleData.insertData();
        SampleData.insertSampleResponses();

        System.out.println("\nDatabase initialization completed!");
    }
}
