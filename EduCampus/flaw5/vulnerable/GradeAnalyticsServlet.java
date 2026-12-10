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
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/vulnerable/analytics/grades")
public class GradeAnalyticsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain;charset=UTF-8");

        String courseId = request.getParameter("course_id");

        try (PrintWriter out = response.getWriter()) {

            // Vulnerable: user input concatenated into SQL
            String sql = "SELECT * FROM grades WHERE course = "
                    + courseId;

            try (Connection conn = DBConnection.getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                out.println("EduCampus Grade Analytics");
                out.println("-------------------------");

                while (rs.next()) {

                    out.println("Student ID: "
                            + rs.getString("student_id"));

                    out.println("Student Name: "
                            + rs.getString("student_name"));

                    out.println("Course: "
                            + rs.getInt("course"));

                    out.println("Grade: "
                            + rs.getInt("grade"));

                    out.println("-------------------------");
                }

            } catch (SQLException e) {
                response.setStatus(500);
                out.println("Database query failed.");
            }
        }
    }
}