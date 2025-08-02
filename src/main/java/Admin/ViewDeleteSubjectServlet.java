package Admin;

import Servlet.DBUtil;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view_delete_subject_servlet")
public class ViewDeleteSubjectServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Method to handle GET requests for viewing subjects
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Subject> subjectList = new ArrayList<>();
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM SubjectS");
             ResultSet rs = stmt.executeQuery()) {
             
            while (rs.next()) {
                Subject subject = new Subject();
                subject.setSubjectId(rs.getString("subject_id"));
                subject.setSubjectName(rs.getString("subject_name"));
                subject.setCredits(rs.getInt("credits"));
                subjectList.add(subject);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error fetching subject data.");
        }
        
        request.setAttribute("subjectList", subjectList);
        request.getRequestDispatcher("/Admin/Subjects/view_delete_subject.jsp").forward(request, response);
    }

    // Method to handle POST requests for deleting a subject
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            deleteSubject(request, response);
        } else {
            response.getWriter().println("Invalid action.");
        }
    }

    private void deleteSubject(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String subjectId = request.getParameter("subject_id");
        
        if (subjectId == null || subjectId.isEmpty()) {
            response.getWriter().println("Error: Subject ID is required.");
            return;
        }
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM Subjects WHERE subject_id = ?")) {
             
            stmt.setString(1, subjectId);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                response.sendRedirect("view_delete_subject_servlet");
            } else {
                response.getWriter().println("Error: Subject not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
