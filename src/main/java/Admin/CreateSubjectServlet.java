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

@WebServlet("/create_subject_servlet")
public class CreateSubjectServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Method to handle GET requests for displaying the create subject form
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/Admin/Subjects/create_subject.jsp").forward(request, response);
    }

    // Method to handle POST requests for creating a new subject
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String subjectId = request.getParameter("subject_id");
        String subjectName = request.getParameter("subject_name");
        String deptId = request.getParameter("department_id");
        String creditsStr = request.getParameter("credits");
        
        // Validate inputs
        if (subjectId == null || subjectId.isEmpty() ||
            subjectName == null || subjectName.isEmpty() ||
            creditsStr == null || creditsStr.isEmpty() ||
            deptId == null || deptId.isEmpty()) {
            
            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("/Admin/Subjects/create_subject.jsp").forward(request, response);
            return;
        }

        int credits;
        try {
            credits = Integer.parseInt(creditsStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid credits value.");
            request.getRequestDispatcher("/Admin/Subjects/create_subject.jsp").forward(request, response);
            return;
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO Subjects (subject_id, subject_name,department_id, credits) VALUES (?, ?, ?, ?)")) {

            stmt.setString(1, subjectId);
            stmt.setString(2, subjectName);
            stmt.setString(3, deptId);
            stmt.setInt(4, credits);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                response.sendRedirect("view_delete_subject_servlet");
            } else {
                request.setAttribute("error", "Error creating subject.");
                request.getRequestDispatcher("/Admin/Subject/create_subject.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/Admin/Subjects/create_subject.jsp").forward(request, response);
        }
    }
}
