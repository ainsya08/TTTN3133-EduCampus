/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package flaw6;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnectorVulnerable {

    private static final String DB_URL =
            "jdbc:derby://localhost:1527/EduCampusDB";

    // VULNERABILITY: Password ditulis terus dalam source code
    private static final String DB_USER = "educampus_app";
    private static final String DB_PASSWORD = "piyah123";

    public static void main(String[] args) {

        System.out.println("=== EduCampus Vulnerable Version ===");

        System.out.println("Database User: " + DB_USER);
        System.out.println("Database Password: " + DB_PASSWORD);

        try (Connection connection =
                DriverManager.getConnection(
                        DB_URL, DB_USER, DB_PASSWORD)) {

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

