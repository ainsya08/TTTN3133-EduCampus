/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package flaw5;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import database.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/secure/analytics/grades")
public class GradeAnalyticsServletSecure extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain;charset=UTF-8");

        String courseId = request.getParameter("course_id");

        // Validate user input
        if (courseId == null || !courseId.matches("[0-9]+")) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println(
                    "Invalid course ID. Only numbers are allowed.");
            return;
        }

        int course;

        try {
            course = Integer.parseInt(courseId);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().println("Invalid course ID.");
            return;
        }

        // Parameterized SQL query
        String sql = "SELECT * FROM grades WHERE course = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Bind user input safely
            stmt.setInt(1, course);

            try (ResultSet rs = stmt.executeQuery()) {

                PrintWriter out = response.getWriter();

                out.println("EduCampus Secure Grade Analytics");
                out.println("--------------------------------");

                while (rs.next()) {
                    out.println("Student ID: "
                            + rs.getString("student_id"));

                    out.println("Student Name: "
                            + rs.getString("student_name"));

                    out.println("Course: "
                            + rs.getInt("course"));

                    out.println("Grade: "
                            + rs.getInt("grade"));

                    out.println("--------------------------------");
                }
            }

        } catch (SQLException e) {

            // Log error internally
            log("Grade analytics database error.", e);

            // Return generic error message
            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            response.getWriter().println(
                    "Unable to retrieve grade records.");
        }
    }
}
