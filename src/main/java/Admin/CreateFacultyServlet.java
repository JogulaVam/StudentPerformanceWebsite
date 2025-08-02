package Admin;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Servlet.DBUtil;
@WebServlet("/create_faculty_servlet")
public class CreateFacultyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String facultyId = request.getParameter("faculty_id");
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String departmentId = request.getParameter("department_id");
        String password = request.getParameter("password"); // Ensure to hash passwords in a real application

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO Faculty (faculty_id, first_name, last_name, email, phone, department_id, password) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
            stmt.setString(1, facultyId);
            stmt.setString(2, firstName);
            stmt.setString(3, lastName);
            stmt.setString(4, email);
            stmt.setString(5, phone);
            stmt.setString(6, departmentId);
            stmt.setString(7, password);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle SQL exception
        }
        response.sendRedirect("view_delete_faculty_servlet");
    }
}
