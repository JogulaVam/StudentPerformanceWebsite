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

@WebServlet("/view_delete_faculty_servlet")
public class ViewDeleteFacultyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Method to handle GET requests for viewing faculty
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Faculty> facultyList = new ArrayList<>();
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Faculty");
             ResultSet rs = stmt.executeQuery()) {
             
            while (rs.next()) {
                Faculty faculty = new Faculty();
                faculty.setFacultyId(rs.getString("faculty_id"));
                faculty.setFirstName(rs.getString("first_name"));
                faculty.setLastName(rs.getString("last_name"));
                faculty.setEmail(rs.getString("email"));
                faculty.setPhone(rs.getString("phone"));
                faculty.setDepartmentId(rs.getString("department_id"));
                facultyList.add(faculty);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error fetching faculty data.");
        }
        
        request.setAttribute("facultyList", facultyList);
        request.getRequestDispatcher("/Admin/Faculty/view_delete_faculty.jsp").forward(request, response);
    }

    // Method to handle POST requests for deleting a faculty member
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            deleteFaculty(request, response);
        } else {
            response.getWriter().println("Invalid action.");
        }
    }

    private void deleteFaculty(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String facultyId = request.getParameter("faculty_id");
        
        if (facultyId == null || facultyId.isEmpty()) {
            response.getWriter().println("Error: Faculty ID is required.");
            return;
        }
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM Faculty WHERE faculty_id = ?")) {
             
            stmt.setString(1, facultyId);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                response.sendRedirect("view_delete_faculty_servlet");
            } else {
                response.getWriter().println("Error: Faculty not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
