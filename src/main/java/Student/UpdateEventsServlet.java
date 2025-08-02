package Student;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Servlet.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/UpdateEventsServlet")
public class UpdateEventsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String eventDescription = request.getParameter("event_description");
        String studentId = request.getParameter("student_id");
        String eventId = request.getParameter("event_id");
        String action = request.getParameter("action");

        try (Connection conn = DBUtil.getConnection()) {
            if (action == null || studentId == null) {
                response.sendRedirect("error.jsp"); // Redirect to an error page if parameters are missing
                return;
            }

            if (action.equalsIgnoreCase("delete")) {
                // Delete operation
                String deleteSql = "DELETE FROM Events WHERE event_id = ?";
                try (PreparedStatement ps = conn.prepareStatement(deleteSql)) {
                    ps.setString(1, eventId);
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected > 0) {
                        response.sendRedirect("StudentDashboardServlet?studentId=" + studentId);
                    } else {
                        response.sendRedirect("error.jsp"); // Redirect if deletion fails
                    }
                }
            } else if (action.equalsIgnoreCase("update")) {
                // Update operation
                if (eventDescription == null || eventId == null) {
                    response.sendRedirect("error.jsp");
                    return;
                }
                String updateSql = "UPDATE Events SET event_description = ?, event_date = NOW() WHERE event_id = ?";
                try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                    ps.setString(1, eventDescription);
                    ps.setString(2, eventId);
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected > 0) {
                        response.sendRedirect("StudentDashboardServlet?studentId=" + studentId);
                    } else {
                        response.sendRedirect("error.jsp"); // Redirect if update fails
                    }
                }
            } else if (action.equalsIgnoreCase("insert")) {
                // Insert operation
                if (eventDescription == null) {
                    response.sendRedirect("error.jsp");
                    return;
                }
                String insertSql = "INSERT INTO Events (event_id, student_id, event_description, event_date) VALUES (?, ?, ?, NOW())";
                try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                    eventId = java.util.UUID.randomUUID().toString(); // Generate unique event ID
                    ps.setString(1, eventId);
                    ps.setString(2, studentId);
                    ps.setString(3, eventDescription);
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected > 0) {
                        response.sendRedirect("StudentDashboardServlet?studentId=" + studentId);
                    } else {
                        response.sendRedirect("error.jsp"); // Redirect if insertion fails
                    }
                }
            } else {
                response.sendRedirect("error.jsp"); // Redirect for invalid actions
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp"); // Redirect in case of SQL exception
        }
    }
}
