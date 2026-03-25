package com.student.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.student.util.DBConnection;

/**
 * Student Registration Servlet Handles student registration form submission and
 * data storage
 */
public class StudentRegistrationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Handle GET requests - display registration form
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println(getRegistrationFormHTML());
        }
    }

    /**
     * Handle POST requests - register student and save to database
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            // Get form parameters
            String studentName = request.getParameter("studentName");
            String email = request.getParameter("email");
            String phoneNumber = request.getParameter("phoneNumber");
            String dateOfBirth = request.getParameter("dateOfBirth");
            String gender = request.getParameter("gender");
            String address = request.getParameter("address");
            String course = request.getParameter("course");

            // Validate form inputs
            if (studentName == null || studentName.trim().isEmpty()
                    || email == null || email.trim().isEmpty()
                    || phoneNumber == null || phoneNumber.trim().isEmpty()
                    || dateOfBirth == null || dateOfBirth.trim().isEmpty()
                    || gender == null || gender.trim().isEmpty()
                    || address == null || address.trim().isEmpty()
                    || course == null || course.trim().isEmpty()) {

                out.println(getRegistrationFormHTML());
                out.println("<p style='color: red; text-align: center; font-size: 16px;'>All fields are required!</p>");
                return;
            }

            // SQL query to insert student data
            String query = "INSERT INTO student (student_name, email, phone_number, date_of_birth, gender, address, course) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setString(1, studentName);
                pstmt.setString(2, email);
                pstmt.setString(3, phoneNumber);
                pstmt.setString(4, dateOfBirth);
                pstmt.setString(5, gender);
                pstmt.setString(6, address);
                pstmt.setString(7, course);

                // Execute update
                int result = pstmt.executeUpdate();

                if (result > 0) {
                    out.println(getRegistrationFormHTML());
                    out.println(getSuccessMessageHTML(studentName));
                } else {
                    out.println(getRegistrationFormHTML());
                    out.println("<p style='color: red; text-align: center;'>Registration failed. Please try again.</p>");
                }
            } catch (SQLException e) {
                out.println(getRegistrationFormHTML());
                if (e.getMessage().contains("Duplicate entry")) {
                    out.println("<p style='color: red; text-align: center;'>Error: Email already exists in the system!</p>");
                } else {
                    out.println("<p style='color: red; text-align: center;'>Database error occurred while saving student data.</p>");
                }
                getServletContext().log("Error while registering student", e);
            }
        }
    }

    /**
     * Generate HTML for registration form
     */
    private String getRegistrationFormHTML() {
        return "<!DOCTYPE html>\n"
                + "<html lang='en'>\n"
                + "<head>\n"
                + "    <meta charset='UTF-8'>\n"
                + "    <meta name='viewport' content='width=device-width, initial-scale=1.0'>\n"
                + "    <title>Student Registration</title>\n"
                + "    <style>\n"
                + "        body { font-family: Arial, sans-serif; margin: 20px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; display: flex; justify-content: center; align-items: center; }\n"
                + "        .container { max-width: 700px; background-color: white; padding: 40px; border-radius: 10px; box-shadow: 0 10px 25px rgba(0,0,0,0.2); }\n"
                + "        h1 { color: #333; text-align: center; margin-bottom: 10px; }\n"
                + "        .subtitle { text-align: center; color: #666; margin-bottom: 30px; }\n"
                + "        .form-group { margin-bottom: 20px; }\n"
                + "        label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }\n"
                + "        input[type='text'], input[type='email'], input[type='date'], input[type='tel'], select, textarea { padding: 10px; width: 100%; border: 1px solid #ddd; border-radius: 4px; font-family: Arial, sans-serif; box-sizing: border-box; }\n"
                + "        textarea { resize: vertical; height: 80px; }\n"
                + "        button { background-color: #4CAF50; color: white; padding: 12px 20px; border: none; border-radius: 4px; cursor: pointer; width: 100%; font-size: 16px; }\n"
                + "        button:hover { background-color: #45a049; }\n"
                + "        .button-group { display: flex; gap: 10px; }\n"
                + "        .button-group button { flex: 1; }\n"
                + "        .reset-btn { background-color: #808080; }\n"
                + "        .reset-btn:hover { background-color: #696969; }\n"
                + "    </style>\n"
                + "</head>\n"
                + "<body>\n"
                + "    <div class='container'>\n"
                + "        <h1>Student Registration Form</h1>\n"
                + "        <p class='subtitle'>Please fill in all the fields below</p>\n"
                + "        <form method='POST' action='registerStudent'>\n"
                + "            <div class='form-group'>\n"
                + "                <label for='studentName'>Full Name:</label>\n"
                + "                <input type='text' id='studentName' name='studentName' required>\n"
                + "            </div>\n"
                + "            <div class='form-group'>\n"
                + "                <label for='email'>Email:</label>\n"
                + "                <input type='email' id='email' name='email' required>\n"
                + "            </div>\n"
                + "            <div class='form-group'>\n"
                + "                <label for='phoneNumber'>Phone Number:</label>\n"
                + "                <input type='tel' id='phoneNumber' name='phoneNumber' required>\n"
                + "            </div>\n"
                + "            <div class='form-group'>\n"
                + "                <label for='dateOfBirth'>Date of Birth:</label>\n"
                + "                <input type='date' id='dateOfBirth' name='dateOfBirth' required>\n"
                + "            </div>\n"
                + "            <div class='form-group'>\n"
                + "                <label for='gender'>Gender:</label>\n"
                + "                <select id='gender' name='gender' required>\n"
                + "                    <option value=''>Select Gender</option>\n"
                + "                    <option value='Male'>Male</option>\n"
                + "                    <option value='Female'>Female</option>\n"
                + "                    <option value='Other'>Other</option>\n"
                + "                </select>\n"
                + "            </div>\n"
                + "            <div class='form-group'>\n"
                + "                <label for='address'>Address:</label>\n"
                + "                <textarea id='address' name='address' required></textarea>\n"
                + "            </div>\n"
                + "            <div class='form-group'>\n"
                + "                <label for='course'>Course:</label>\n"
                + "                <select id='course' name='course' required>\n"
                + "                    <option value=''>Select Course</option>\n"
                + "                    <option value='Computer Science'>Computer Science</option>\n"
                + "                    <option value='Electronics'>Electronics</option>\n"
                + "                    <option value='Mechanical'>Mechanical</option>\n"
                + "                    <option value='Civil'>Civil</option>\n"
                + "                    <option value='Electrical'>Electrical</option>\n"
                + "                </select>\n"
                + "            </div>\n"
                + "            <div class='button-group'>\n"
                + "                <button type='submit'>Register</button>\n"
                + "                <button type='reset' class='reset-btn'>Clear</button>\n"
                + "            </div>\n"
                + "        </form>\n"
                + "    </div>\n"
                + "</body>\n"
                + "</html>";
    }

    /**
     * Generate HTML for success message
     */
    private String getSuccessMessageHTML(String studentName) {
        return "<div class='container' style='margin-top: 20px;'>\n"
                + "    <div style='background-color: #d4edda; padding: 20px; border-left: 4px solid #28a745; border-radius: 4px;'>\n"
                + "        <h2 style='color: #155724; margin-top: 0;'>✓ Registration Successful!</h2>\n"
                + "        <p style='color: #155724; font-size: 16px;'>Dear <strong>" + studentName + "</strong>,</p>\n"
                + "        <p style='color: #155724; font-size: 16px;'>Your registration has been successfully completed. You have been added to our student database.</p>\n"
                + "        <p style='color: #155724; font-size: 14px; margin-top: 15px;'>You can now <a href='viewStudents' style='color: #155724; text-decoration: underline;'>view all registered students</a> or register another student.</p>\n"
                + "    </div>\n"
                + "</div>";
    }
}
