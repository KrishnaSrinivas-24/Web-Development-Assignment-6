package com.student.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.student.util.DBConnection;

/**
 * View All Students Servlet Displays all registered students from the database
 */
public class ViewStudentsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * Handle GET requests - display all students
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT * FROM student ORDER BY student_id DESC")) {

                // Display results
                out.println(getPageHeader());
                out.println(getStudentListHTML(rs));
                out.println(getPageFooter());

            } catch (SQLException e) {
                out.println(getPageHeader());
                out.println("<p style='color: red; text-align: center;'>Database error occurred while loading students.</p>");
                out.println(getPageFooter());
                getServletContext().log("Error while loading student list", e);
            }
        }
    }

    /**
     * Generate page header HTML
     */
    private String getPageHeader() {
        return "<!DOCTYPE html>\n"
                + "<html lang='en'>\n"
                + "<head>\n"
                + "    <meta charset='UTF-8'>\n"
                + "    <meta name='viewport' content='width=device-width, initial-scale=1.0'>\n"
                + "    <title>View Students</title>\n"
                + "    <style>\n"
                + "        body { font-family: Arial, sans-serif; margin: 20px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; }\n"
                + "        .container { max-width: 1000px; margin: 0 auto; background-color: white; padding: 30px; border-radius: 10px; box-shadow: 0 10px 25px rgba(0,0,0,0.2); }\n"
                + "        h1 { color: #333; text-align: center; margin-bottom: 10px; }\n"
                + "        .subtitle { text-align: center; color: #666; margin-bottom: 30px; }\n"
                + "        table { width: 100%; border-collapse: collapse; }\n"
                + "        th { background-color: #667eea; color: white; padding: 15px; text-align: left; font-weight: bold; }\n"
                + "        td { padding: 12px 15px; border-bottom: 1px solid #ddd; }\n"
                + "        tr:hover { background-color: #f5f5f5; }\n"
                + "        tr:nth-child(even) { background-color: #f9f9f9; }\n"
                + "        .back-btn { display: inline-block; margin-bottom: 20px; padding: 10px 20px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 5px; }\n"
                + "        .back-btn:hover { background-color: #45a049; }\n"
                + "        .no-data { text-align: center; padding: 30px; color: #666; font-size: 16px; }\n"
                + "    </style>\n"
                + "</head>\n"
                + "<body>\n"
                + "    <div class='container'>\n"
                + "        <h1>Student Registration Records</h1>\n"
                + "        <p class='subtitle'>All registered students in the database</p>\n"
                + "        <a href='index.html' class='back-btn'>← Back to Home</a>";
    }

    /**
     * Generate student list HTML table
     */
    private String getStudentListHTML(ResultSet rs) throws SQLException {
        StringBuilder html = new StringBuilder();

        // Check if there are any records
        if (!rs.isBeforeFirst()) {
            html.append("<div class='no-data'>No students registered yet.</div>");
            return html.toString();
        }

        html.append("<table>\n");
        html.append("<tr>\n");
        html.append("<th>Student ID</th>\n");
        html.append("<th>Name</th>\n");
        html.append("<th>Email</th>\n");
        html.append("<th>Phone</th>\n");
        html.append("<th>Date of Birth</th>\n");
        html.append("<th>Gender</th>\n");
        html.append("<th>Course</th>\n");
        html.append("<th>Registration Date</th>\n");
        html.append("</tr>\n");

        int count = 0;
        while (rs.next()) {
            count++;
            html.append("<tr>\n");
            html.append("<td>").append(rs.getInt("student_id")).append("</td>\n");
            html.append("<td>").append(rs.getString("student_name")).append("</td>\n");
            html.append("<td>").append(rs.getString("email")).append("</td>\n");
            html.append("<td>").append(rs.getString("phone_number")).append("</td>\n");
            html.append("<td>").append(rs.getDate("date_of_birth")).append("</td>\n");
            html.append("<td>").append(rs.getString("gender")).append("</td>\n");
            html.append("<td>").append(rs.getString("course")).append("</td>\n");
            html.append("<td>").append(rs.getTimestamp("registration_date")).append("</td>\n");
            html.append("</tr>\n");
        }

        html.append("</table>\n");
        html.append("<p style='text-align: center; color: #666; margin-top: 20px;'><strong>Total Students: ").append(count).append("</strong></p>");

        return html.toString();
    }

    /**
     * Generate page footer HTML
     */
    private String getPageFooter() {
        return "    </div>\n"
                + "</body>\n"
                + "</html>";
    }
}
