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

@WebServlet("/view_section_servlet")
public class ViewDeleteSectionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Fetch and display sections
        List<Section> sections = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Sections");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Section section = new Section();
                section.setSectionId(rs.getString("section_id"));
                section.setSectionName(rs.getString("section_name"));
                section.setDepartmentId(rs.getString("department_id"));
                sections.add(section);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error fetching sections.");
        }
        request.setAttribute("sections", sections);
        request.getRequestDispatcher("Admin/Section/view_delete_section.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            deleteSection(request, response);
        } else {
            response.getWriter().println("Invalid action.");
        }
    }

    private void deleteSection(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String sectionId = request.getParameter("section_id");
        if (sectionId == null || sectionId.isEmpty()) {
            response.getWriter().println("Error: Section ID is required.");
            return;
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM Sections WHERE section_id = ?")) {
            stmt.setString(1, sectionId);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                response.sendRedirect("admin_dashboard.html");
            } else {
                response.getWriter().println("Error: Section not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
