/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package flaw2;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/loginjahat")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // VULNERABLE: Ambil session dari URL tanpa rotate ID (Session Fixation)
        String sid = request.getParameter("sessionid");
        HttpSession session = request.getSession();
        
        session.setAttribute("user", "Student_Admin");
        
        out.println("<h1>Login Successful!</h1>");
        out.println("<p>Your Session ID: <b>" + session.getId() + "</b></p>");
        out.println("<p><a href='dashboard?sessionid=" + session.getId() + "'>Go to Dashboard</a></p>");
    }
}
