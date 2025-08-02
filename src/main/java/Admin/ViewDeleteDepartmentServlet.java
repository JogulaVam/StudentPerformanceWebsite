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

@WebServlet("/view_delete_department_servlet")
public class ViewDeleteDepartmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Method to handle GET requests for viewing departments
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Department> departmentList = new ArrayList<>();
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Departments");
             ResultSet rs = stmt.executeQuery()) {
             
            while (rs.next()) {
                Department department = new Department();
                System.out.println(rs.getString("department_id")+"      "+rs.getString("department_name"));
                department.setDepartmentId(rs.getString("department_id"));
                department.setDepartmentName(rs.getString("department_name"));
                departmentList.add(department);
            }
        } catch (SQLException e) {
            //e.printStackTrace();
            System.out.println(e);
            //request.setAttribute("error", "Error fetching department data.");
        }
        
        request.setAttribute("departments", departmentList);
        request.getRequestDispatcher("/Admin/Department/view_delete_department.jsp").forward(request, response);
    }

    // Method to handle POST requests for deleting a department
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            deleteDepartment(request, response);
        } else {
            response.getWriter().println("Invalid action.");
        }
    }

    private void deleteDepartment(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String departmentId = request.getParameter("department_id");
        
        if (departmentId == null || departmentId.isEmpty()) {
            response.getWriter().println("Error: Department ID is required.");
            return;
        }
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM Departments WHERE department_id = ?")) {
             
            stmt.setString(1, departmentId);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                response.sendRedirect("view_delete_department_servlet");
            } else {
                response.getWriter().println("Error: Department not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
