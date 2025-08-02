package Admin;

import Servlet.DBUtil;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/update_marks_servlet")
public class UpdateMarksServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Method to handle POST requests for updating marks
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String markId = request.getParameter("mark_id");
        String midterm1 = request.getParameter("midterm1");
        String midterm2 = request.getParameter("midterm2");
        String semesterExam = request.getParameter("semester_exam");
        String assignment1 = request.getParameter("assignment1");
        String assignment2 = request.getParameter("assignment2");

        if (markId == null || midterm1 == null || midterm2 == null || semesterExam == null || assignment1 == null || assignment2 == null) {
            response.getWriter().println("Error: Missing parameters.");
            return;
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("UPDATE Marks SET midterm1 = ?, midterm2 = ?, semester_exam = ?, assignment1 = ?, assignment2 = ? WHERE mark_id = ?")) {

            stmt.setBigDecimal(1, new BigDecimal(midterm1));
            stmt.setBigDecimal(2, new BigDecimal(midterm2));
            stmt.setBigDecimal(3, new BigDecimal(semesterExam));
            stmt.setBigDecimal(4, new BigDecimal(assignment1));
            stmt.setBigDecimal(5, new BigDecimal(assignment2));
            stmt.setString(6, markId);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                response.sendRedirect("faculty_dashboard.jsp?message=Marks updated successfully.");
            } else {
                response.getWriter().println("Error: Marks entry not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
