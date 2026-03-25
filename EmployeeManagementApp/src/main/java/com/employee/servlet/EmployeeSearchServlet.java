package com.employee.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.employee.util.DBConnection;

/**
 * Employee Search Servlet Retrieves employee details from database based on
 * Employee ID
 */
public class EmployeeSearchServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Handle GET requests - display employee search form
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println(getSearchFormHTML());
        }
    }

    /**
     * Handle POST requests - search for employee and display results
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            String empIdStr = request.getParameter("empId");

            if (empIdStr == null || empIdStr.trim().isEmpty()) {
                out.println(getSearchFormHTML());
                out.println("<p style='color: red; text-align: center;'>Please enter an Employee ID</p>");
                return;
            }

            try {
                int empId = Integer.parseInt(empIdStr);

                // SQL query to retrieve employee details
                String query = "SELECT * FROM employee WHERE emp_id = ?";
                try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
                    pstmt.setInt(1, empId);

                    // Execute query
                    try (ResultSet rs = pstmt.executeQuery()) {
                        // Display results
                        if (rs.next()) {
                            out.println(getSearchFormHTML());
                            out.println(getResultHTML(rs));
                        } else {
                            out.println(getSearchFormHTML());
                            out.println("<p style='color: red; text-align: center;'>Employee with ID " + empId + " not found!</p>");
                        }
                    }
                }

            } catch (NumberFormatException e) {
                out.println(getSearchFormHTML());
                out.println("<p style='color: red; text-align: center;'>Invalid Employee ID. Please enter a number.</p>");
            } catch (SQLException e) {
                out.println(getSearchFormHTML());
                out.println("<p style='color: red; text-align: center;'>Database error occurred while searching employee.</p>");
                getServletContext().log("Error while searching employee details", e);
            }
        }
    }

    /**
     * Generate HTML for search form
     */
    private String getSearchFormHTML() {
        return "<!DOCTYPE html>\n"
                + "<html lang='en'>\n"
                + "<head>\n"
                + "    <meta charset='UTF-8'>\n"
                + "    <meta name='viewport' content='width=device-width, initial-scale=1.0'>\n"
                + "    <title>Employee Search</title>\n"
                + "    <style>\n"
                + "        body { font-family: Arial, sans-serif; margin: 50px; background-color: #f5f5f5; }\n"
                + "        .container { max-width: 600px; margin: 0 auto; background-color: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }\n"
                + "        h1 { color: #333; text-align: center; }\n"
                + "        .form-group { margin-bottom: 15px; }\n"
                + "        label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }\n"
                + "        input[type='text'], input[type='number'] { padding: 8px; width: 100%; border: 1px solid #ddd; border-radius: 4px; }\n"
                + "        button { background-color: #4CAF50; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }\n"
                + "        button:hover { background-color: #45a049; }\n"
                + "        .result { margin-top: 20px; padding: 15px; background-color: #e8f5e9; border-left: 4px solid #4CAF50; }\n"
                + "    </style>\n"
                + "</head>\n"
                + "<body>\n"
                + "    <div class='container'>\n"
                + "        <h1>Employee Information Search</h1>\n"
                + "        <form method='POST' action='searchEmployee'>\n"
                + "            <div class='form-group'>\n"
                + "                <label for='empId'>Enter Employee ID:</label>\n"
                + "                <input type='number' id='empId' name='empId' required>\n"
                + "            </div>\n"
                + "            <button type='submit'>Search</button>\n"
                + "        </form>\n"
                + "    </div>\n"
                + "</body>\n"
                + "</html>";
    }

    /**
     * Generate HTML for displaying employee results
     */
    private String getResultHTML(ResultSet rs) throws SQLException {
        return "<div class='container'>\n"
                + "    <div class='result'>\n"
                + "        <h2>Employee Details Found:</h2>\n"
                + "        <table style='width: 100%; border-collapse: collapse;'>\n"
                + "            <tr style='background-color: #f0f0f0;'>\n"
                + "                <th style='padding: 10px; text-align: left; border-bottom: 2px solid #4CAF50;'>Property</th>\n"
                + "                <th style='padding: 10px; text-align: left; border-bottom: 2px solid #4CAF50;'>Value</th>\n"
                + "            </tr>\n"
                + "            <tr>\n"
                + "                <td style='padding: 10px; border-bottom: 1px solid #ddd;'><strong>Employee ID</strong></td>\n"
                + "                <td style='padding: 10px; border-bottom: 1px solid #ddd;'>" + rs.getInt("emp_id") + "</td>\n"
                + "            </tr>\n"
                + "            <tr style='background-color: #f9f9f9;'>\n"
                + "                <td style='padding: 10px; border-bottom: 1px solid #ddd;'><strong>Employee Name</strong></td>\n"
                + "                <td style='padding: 10px; border-bottom: 1px solid #ddd;'>" + rs.getString("emp_name") + "</td>\n"
                + "            </tr>\n"
                + "            <tr>\n"
                + "                <td style='padding: 10px; border-bottom: 1px solid #ddd;'><strong>Department</strong></td>\n"
                + "                <td style='padding: 10px; border-bottom: 1px solid #ddd;'>" + rs.getString("department") + "</td>\n"
                + "            </tr>\n"
                + "            <tr style='background-color: #f9f9f9;'>\n"
                + "                <td style='padding: 10px; border-bottom: 1px solid #ddd;'><strong>Salary</strong></td>\n"
                + "                <td style='padding: 10px; border-bottom: 1px solid #ddd;'>₹ " + String.format("%.2f", rs.getDouble("salary")) + "</td>\n"
                + "            </tr>\n"
                + "        </table>\n"
                + "    </div>\n"
                + "</div>";
    }
}
