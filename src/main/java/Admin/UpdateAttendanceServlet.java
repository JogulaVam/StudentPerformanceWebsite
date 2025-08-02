package Admin;

import Servlet.DBUtil;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/update_attendance_servlet")
public class UpdateAttendanceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Method to handle POST requests for updating attendance
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String studentId = request.getParameter("student_id");
        String subjectId = request.getParameter("subject_id");
        String date = request.getParameter("date");
        String attendanceStatus = request.getParameter("attendance_status");

        if (studentId == null || subjectId == null || date == null || attendanceStatus == null) {
            response.getWriter().println("Error: Missing parameters.");
            return;
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("UPDATE Attendance SET attendance_status = ? WHERE student_id = ? AND subject_id = ? AND date = ?")) {

            stmt.setString(1, attendanceStatus);
            stmt.setString(2, studentId);
            stmt.setString(3, subjectId);
            stmt.setString(4, date);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                response.sendRedirect("faculty_dashboard.jsp?message=Attendance updated successfully.");
            } else {
                response.getWriter().println("Error: Attendance not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
