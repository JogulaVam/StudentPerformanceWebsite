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
@WebServlet("/create_section_servlet")
public class CreateSectionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String sectionId = request.getParameter("section_id");
        String sectionName = request.getParameter("section_name");
        String deptId = request.getParameter("department_id");
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO Sections (section_id, section_name, department_id) VALUES (?, ?, ?)")) {
            stmt.setString(1, sectionId);
            stmt.setString(2, sectionName);
            stmt.setString(3, deptId);
            System.out.println(deptId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
        response.sendRedirect("admin_dashboard.html");
    }
}

