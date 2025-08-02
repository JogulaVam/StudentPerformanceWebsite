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

@WebServlet("/view_delete_student_servlet")
public class ViewDeleteStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Method to handle GET requests for viewing students
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Student> studentList = new ArrayList<>();
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Students");
             ResultSet rs = stmt.executeQuery()) {
             
            while (rs.next()) {
            	Student student = new Student();
                student.setStudentId(rs.getString("student_id"));
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setSectionId(rs.getString("section_id"));
                student.setDob(rs.getDate("dob"));  // Extract and set dob
                studentList.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error fetching student data.");
        }
        
        request.setAttribute("students", studentList);
        request.getRequestDispatcher("/Admin/Student/view_delete_student.jsp").forward(request, response);
    }

    // Method to handle POST requests for deleting a student
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            deleteStudent(request, response);
        } else {
            response.getWriter().println("Invalid action.");
        }
    }

    private void deleteStudent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String studentId = request.getParameter("student_id");
        
        if (studentId == null || studentId.isEmpty()) {
            response.getWriter().println("Error: Student ID is required.");
            return;
        }
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM Students WHERE student_id = ?")) {
             
            stmt.setString(1, studentId);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                response.sendRedirect("view_delete_student_servlet");
            } else {
                response.getWriter().println("Error: Student not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
