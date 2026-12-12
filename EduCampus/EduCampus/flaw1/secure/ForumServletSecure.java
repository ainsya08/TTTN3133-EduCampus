/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package flaw1;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/forumSecure")
public class ForumServletSecure extends HttpServlet {

    private static String savedComment = "";

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<html><body>");
        out.println("<h2>EduCampus Forum - SECURE</h2>");
        out.println("<form action='forumSecure' method='POST'>"); // Action ditukar ke forumSecure
        out.println("Comment: <input type='text' name='comment' size='50'>");
        out.println("<input type='submit' value='Post'>");
        out.println("</form>");
        
        out.println("<h3>Previous Comments:</h3>");
        
        // ✅ SECURE CODE (Guna Output Encoding)
        out.println("<div>" + encodeHTML(savedComment) + "</div>"); 
        
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        savedComment = request.getParameter("comment");
        response.sendRedirect("forumSecure"); // Redirect ke forumSecure
    }

    // ✅ Fungsi Sanitization (Mitigasi XSS)
    private String encodeHTML(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
}
