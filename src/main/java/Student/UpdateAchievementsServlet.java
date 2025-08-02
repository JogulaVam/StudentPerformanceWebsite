package Student;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Servlet.DBUtil;

@WebServlet("/UpdateAchievementsServlet")
public class UpdateAchievementsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String achievementDescription = request.getParameter("achievement_description");
        String studentId = request.getParameter("student_id"); // Assuming you are passing the student ID from the JSP or session
        String action = request.getParameter("action");
        String achievementId = request.getParameter("achievement_id");

        // Database connection details
        String sql;

        try (Connection conn = DBUtil.getConnection()) {
            if ("delete".equals(action) && achievementId != null) {
                // SQL query to delete achievement
                sql = "DELETE FROM Achievements WHERE achievement_id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, achievementId);
                    int rowsAffected = stmt.executeUpdate();
                    if (rowsAffected > 0) {
                        response.sendRedirect("StudentDashboardServlet?studentId=" + studentId); // Redirect to student dashboard
                        return; // Return to avoid further processing
                    } else {
                        response.sendRedirect("error.jsp"); // Redirect to an error page if deletion fails
                        return; // Return to avoid further processing
                    }
                }
            }

            // Validate input for adding achievement
            if (achievementDescription == null || achievementDescription.trim().isEmpty() || studentId == null) {
                response.sendRedirect("error.jsp"); // Redirect to an error page if parameters are missing
                return; // Return to avoid further processing
            }

            // SQL query to insert new achievement
            sql = "INSERT INTO Achievements (achievement_id, student_id, achievement_description, achievement_date) VALUES (?, ?, ?, NOW())";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                // Generate a unique achievement ID
                String newAchievementId = java.util.UUID.randomUUID().toString();
                stmt.setString(1, newAchievementId);
                stmt.setString(2, studentId);
                stmt.setString(3, achievementDescription);

                int rowsAffected = stmt.executeUpdate();
                if (rowsAffected > 0) {
                    response.sendRedirect("StudentDashboardServlet?studentId=" + studentId); // Redirect to student dashboard
                } else {
                    response.sendRedirect("error.jsp"); // Redirect to an error page if insertion fails
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp"); // Redirect to an error page if SQL exception occurs
        }
    }
}
