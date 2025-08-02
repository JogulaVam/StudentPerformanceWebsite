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

@WebServlet("/student_edit_servlet")
public class StudentEditServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Method to handle GET requests for editing student
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String studentId = request.getParameter("id");
        
        if (studentId == null || studentId.isEmpty()) {
            response.sendRedirect("view_delete_student_servlet");
            return;
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Students WHERE student_id = ?")) {
             
            stmt.setString(1, studentId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Student student = new Student();
                    student.setStudentId(rs.getString("student_id"));
                    student.setFirstName(rs.getString("first_name"));
                    student.setLastName(rs.getString("last_name"));
                    student.setEmail(rs.getString("email"));
                    student.setPhone(rs.getString("phone"));
                    student.setSectionId(rs.getString("section_id"));
                    student.setDob(rs.getDate("dob"));
                    request.setAttribute("student", student);
                    request.getRequestDispatcher("/Admin/Student/student_edit.jsp").forward(request, response);
                } else {
                    response.sendRedirect("view_delete_student_servlet");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error fetching student data.");
            request.getRequestDispatcher("/Admin/Student/view_delete_student.jsp").forward(request, response);
        }
    }

    // Method to handle POST requests for updating student
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String studentId = request.getParameter("student_id");
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String sectionId = request.getParameter("section_id");
        String dob = request.getParameter("dob");

        if (studentId == null || studentId.isEmpty()) {
            response.getWriter().println("Error: Student ID is required.");
            return;
        }

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                "UPDATE Students SET first_name = ?, last_name = ?, email = ?, phone = ?, section_id = ?, dob = ? WHERE student_id = ?")) {
             
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, email);
            stmt.setString(4, phone);
            stmt.setString(5, sectionId);
            stmt.setDate(6, java.sql.Date.valueOf(dob));  // Convert String to java.sql.Date
            stmt.setString(7, studentId);
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                response.sendRedirect("view_delete_student_servlet");
            } else {
                response.getWriter().println("Error: Update failed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
