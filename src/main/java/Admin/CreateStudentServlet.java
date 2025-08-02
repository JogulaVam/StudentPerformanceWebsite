package Admin;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Servlet.DBUtil;
@WebServlet("/create_student_servlet")
public class CreateStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String studentId = request.getParameter("student_id");
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String dobString = request.getParameter("dob"); // Retrieve date string from form
        LocalDate dob = LocalDate.parse(dobString); 
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String sectionId = request.getParameter("section_id");
        String password = request.getParameter("password"); // Ensure to hash passwords in a real application

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO Students (student_id, first_name, last_name, dob,email, phone, section_id, password) VALUES (?, ?, ?,?, ?, ?, ?, ?)")) {
            stmt.setString(1, studentId);
            stmt.setString(2, firstName);
            stmt.setString(3, lastName);
            stmt.setDate(4, java.sql.Date.valueOf(dob));
            stmt.setString(5, email);
            stmt.setString(6, phone);
            stmt.setString(7, sectionId);
            stmt.setString(8, password);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
        response.sendRedirect("view_delete_student_servlet");
    }
}
