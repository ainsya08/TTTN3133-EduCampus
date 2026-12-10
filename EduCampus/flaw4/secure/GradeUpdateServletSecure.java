/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package flaw4;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(
    name = "SecureGradeUpdateServlet",
    urlPatterns = {"/secure/api/grades/update"}
)
public class GradeUpdateServletSecure extends HttpServlet {

    private static final Logger LOGGER =
            Logger.getLogger(GradeUpdateServlet.class.getName());

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String studentId = request.getParameter("student_id");
        String grade = request.getParameter("grade");

        try {

            // Security 1: Validate student ID
            if (studentId == null ||
                    !studentId.matches("A[0-9]{5,6}")) {

                LOGGER.warning("Invalid student ID rejected.");

                response.setStatus(
                        HttpServletResponse.SC_BAD_REQUEST);

                out.println("Invalid student ID.");
                return;
            }

            // Security 2: Validate grade input
            if (grade == null ||
                    !grade.matches("[0-9]{1,3}")) {

                LOGGER.warning("Invalid grade input rejected.");

                response.setStatus(
                        HttpServletResponse.SC_BAD_REQUEST);

                out.println("Invalid grade input.");
                return;
            }

            int gradeValue = Integer.parseInt(grade);

            if (gradeValue < 0 || gradeValue > 100) {

                response.setStatus(
                        HttpServletResponse.SC_BAD_REQUEST);

                out.println("Grade must be between 0 and 100.");
                return;
            }

            // Security 3: Sanitize input before logging
            String safeStudentId =
                    studentId.replaceAll("[\\r\\n]", "");

            LOGGER.log(Level.INFO,
                    "Grade update requested for student: {0}",
                    safeStudentId);

            // Simulate grade update
            out.println("Grade updated successfully.");
            out.println("Student ID: " + studentId);
            out.println("Grade: " + gradeValue);

        } catch (Exception e) {

            // Security 4: Log exception internally
            LOGGER.log(Level.SEVERE,
                    "Grade update failed.", e);

            // Security 5: Return generic error message
            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            out.println("An internal error occurred.");
        }
    }
}