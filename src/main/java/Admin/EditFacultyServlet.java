package Admin;

import Servlet.DBUtil;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/edit_faculty_servlet")
public class EditFacultyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String facultyId = request.getParameter("id");
        
        if (facultyId == null || facultyId.isEmpty()) {
            response.getWriter().println("Error: Faculty ID is required.");
            return;
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Faculty WHERE faculty_id = ?")) {
            stmt.setString(1, facultyId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Faculty faculty = new Faculty();
                faculty.setFacultyId(rs.getString("faculty_id"));
                faculty.setFirstName(rs.getString("first_name"));
                faculty.setLastName(rs.getString("last_name"));
                faculty.setEmail(rs.getString("email"));
                faculty.setPhone(rs.getString("phone"));
                faculty.setDepartmentId(rs.getString("department_id"));
                
                request.setAttribute("faculty", faculty);
                request.getRequestDispatcher("/Admin/Faculty/edit_faculty.jsp").forward(request, response);
            } else {
                response.getWriter().println("Error: Faculty not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String facultyId = request.getParameter("faculty_id");
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String departmentId = request.getParameter("department_id");

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                     "UPDATE Faculty SET first_name = ?, last_name = ?, email = ?, phone = ?, department_id = ? WHERE faculty_id = ?")) {
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, email);
            stmt.setString(4, phone);
            stmt.setString(5, departmentId);
            stmt.setString(6, facultyId);

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                response.sendRedirect("view_delete_faculty_servlet");
            } else {
                response.getWriter().println("Error: Faculty not found or no changes made.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
