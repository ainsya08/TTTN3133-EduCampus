/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package flaw3;

import java.io.File;
import java.io.IOException;
import java.util.UUID;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/uploadbaik")
@MultipartConfig
public class UploadServletSecure extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private static final String UPLOAD_DIR = "C:/uploads/"; 

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Part filePart = request.getPart("file");
        String fileName = filePart.getSubmittedFileName();
        
        // SECURE 1: Allow-list validation (Hanya terima .jpg, .png, .pdf)
        if (!fileName.matches("(?i).*\\.(jpg|png|pdf)$")) {
            response.getWriter().println("ERROR 400: Invalid file type! Hanya fail JPG, PNG, atau PDF dibenarkan.");
            return;
        }
        
        // SECURE 2: Tukar nama fail kepada UUID (elak path traversal & nama pelik)
        String ext = fileName.substring(fileName.lastIndexOf('.'));
        String safeName = UUID.randomUUID().toString() + ext;
        
        filePart.write(UPLOAD_DIR + safeName);
        
        response.getWriter().println("Secure Upload Success! Fail disimpan sebagai: " + safeName);
    }
}
