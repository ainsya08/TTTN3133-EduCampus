/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package flaw6;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnectorSecure {

    public static void main(String[] args) {

        System.out.println("=== EduCampus Secure Version ===");

        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbUrl == null || dbUser == null || dbPassword == null) {
            System.out.println("Database configuration is missing.");
            return;
        }

        try (Connection connection =
                DriverManager.getConnection(
                        dbUrl, dbUser, dbPassword)) {

            System.out.println("Database configuration loaded.");
            System.out.println("Database Password: [PROTECTED]");
            System.out.println("Database connection successful!");

            createTable(connection);

        } catch (SQLException e) {
            System.out.println("Database connection failed.");
            System.out.println(e.getMessage());
        }
    }

    private static void createTable(Connection connection)
            throws SQLException {

        try (Statement statement = connection.createStatement()) {

            statement.executeUpdate(
                    "CREATE TABLE STUDENT_RECORDS (" +
                    "STUDENT_ID INT PRIMARY KEY, " +
                    "STUDENT_NAME VARCHAR(100))"
            );

            System.out.println("Student table created.");

        } catch (SQLException e) {

            if ("X0Y32".equals(e.getSQLState())) {
                System.out.println("Student table already exists.");
            } else {
                throw e;
            }
        }
    }
}

