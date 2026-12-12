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

@WebServlet("/loginbaik")
public class LoginServletSecure extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // SECURE FIX 1: Buang sesi lama (kalau attacker cuba fix session)
        HttpSession oldSession = request.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate(); 
        }
        
        // SECURE FIX 2: Cipta sesi baru (Rotate ID)
        HttpSession newSession = request.getSession(true);
        
        // SECURE FIX 3: Set timeout 15 minit (Idle timeout)
        newSession.setMaxInactiveInterval(15 * 60); 
        
        newSession.setAttribute("user", "Student_Admin");
        
        out.println("<h1>Secure Login Successful!</h1>");
        out.println("<p>Your NEW Secure Session ID: <b>" + newSession.getId() + "</b></p>");
        out.println("<p><a href='dashboard'>Go to Dashboard</a></p>");
    }
}