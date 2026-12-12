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
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(
    name = "VulnerableGradeUpdateServlet",
    urlPatterns = {"/vulnerable/api/grades/update"}
)
public class GradeUpdateServlet extends HttpServlet {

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
            // Vulnerability 1: Unsanitized input written to logs
            LOGGER.info("Grade update requested for student: "
                    + studentId);

            int gradeValue = Integer.parseInt(grade);

            // Simulate grade update
            out.println("Grade updated successfully.");
            out.println("Student ID: " + studentId);
            out.println("Grade: " + gradeValue);

        } catch (Exception e) {

            // Vulnerability 2: Stack trace exposed to client
            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            e.printStackTrace(out);
        }
    }
}
