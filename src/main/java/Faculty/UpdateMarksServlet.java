package Faculty;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.text.DecimalFormat;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateMarksServlet")
public class UpdateMarksServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    public double average(int m1,int m2,int s,int a1,int a2) {
    	return ((m1+m2+s+a1+a2)/140.0)*10;
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String studentId = request.getParameter("student_id");
        String subjectId = request.getParameter("subject_id");
        String midterm1 = request.getParameter("midterm1");
        String midterm2 = request.getParameter("midterm2");
        String semesterExam = request.getParameter("semester_exam");
        String assignment1 = request.getParameter("assignment1");
        String assignment2 = request.getParameter("assignment2");
        Double gpaValue = (average(Integer.parseInt(midterm1),
        		Integer.parseInt(midterm2),Integer.parseInt(semesterExam),
        		Integer.parseInt(assignment1),Integer.parseInt(assignment2)));
        DecimalFormat df = new DecimalFormat("#.#");
        String gpa = df.format(gpaValue);
        PrintWriter out = response.getWriter();
        
     // Validate and convert empty strings to null
        midterm1 = (midterm1 == null || midterm1.trim().isEmpty()) ? null : midterm1;
        midterm2 = (midterm2 == null || midterm2.trim().isEmpty()) ? null : midterm2;
        semesterExam = (semesterExam == null || semesterExam.trim().isEmpty()) ? null : semesterExam;
        assignment1 = (assignment1 == null || assignment1.trim().isEmpty()) ? null : assignment1;
        assignment2 = (assignment2 == null || assignment2.trim().isEmpty()) ? null : assignment2;
        gpa = (gpa == null || gpa.trim().isEmpty()) ? null : gpa;
        
        Connection conn = null;
        PreparedStatement ps = null;
        String url = "jdbc:mysql://localhost:3306/student_dashboard";
        String user = "root";
        String password = "butterfly"; // Replace with your MySQL password

        try {
            // Establish database connection
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);

            String query = "INSERT INTO Marks (student_id, subject_id, midterm1, midterm2, semester_exam, assignment1, assignment2, gpa) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?) "
                    + "ON DUPLICATE KEY UPDATE "
                    + "midterm1 = VALUES(midterm1), "
                    + "midterm2 = VALUES(midterm2), "
                    + "semester_exam = VALUES(semester_exam), "
                    + "assignment1 = VALUES(assignment1), "
                    + "assignment2 = VALUES(assignment2), "
                    + "gpa = VALUES(gpa)";

            ps = conn.prepareStatement(query);
            ps.setString(1, studentId);
            ps.setString(2, subjectId);
            ps.setString(3, midterm1);
            ps.setString(4, midterm2);
            ps.setString(5, semesterExam);
            ps.setString(6, assignment1);
            ps.setString(7, assignment2);
            ps.setString(8, gpa);

            // Execute the update
            int rowsAffected = ps.executeUpdate();
            System.out.println("Rows affected: " + rowsAffected);
        } catch (Exception e) {
            out.println(e);
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        //out.println(studentId+" "+subjectId+" "+midterm1+" "+midterm2+" "+semesterExam+" "+assignment1+" "+assignment2+" "+gpa);
        response.sendRedirect("Faculty/InchargeDashboard.jsp");  // Redirect back to the dashboard after updating
    }
}
