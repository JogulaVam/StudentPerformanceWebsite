package Faculty;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateAttendanceServlet")
public class UpdateAttendanceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    public int sum(int m1,int m2,int m3,int m4,int m5,int m6) {
    	return (m1+m2+m3+m4+m5+m6)/6;
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Database connection parameters
        String url = "jdbc:mysql://localhost:3306/student_dashboard";
        String user = "root";
        String password = "butterfly"; // Replace with your MySQL password
        PrintWriter out = response.getWriter();
        // Get parameters from the request
        String studentId = request.getParameter("student_id");
        String subjectId = request.getParameter("subject_id");
        String month1 = request.getParameter("month_1");
        String month2 = request.getParameter("month_2");
        String month3 = request.getParameter("month_3");
        String month4 = request.getParameter("month_4");
        String month5 = request.getParameter("month_5");
        String month6 = request.getParameter("month_6");
        String totalAttendance =Integer.toString( sum(Integer.parseInt(month1),
        		Integer.parseInt(month2),Integer.parseInt(month3),Integer.parseInt(month4),
        		Integer.parseInt(month5),Integer.parseInt(month6)
        		));

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            // Establish database connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);

            // SQL query to update attendance records
            String query = "INSERT INTO Attendance (student_id, subject_id, month_1, month_2, month_3, month_4, month_5, month_6, total_attendance) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) "
                    + "ON DUPLICATE KEY UPDATE "
                    + "month_1 = VALUES(month_1), "
                    + "month_2 = VALUES(month_2), "
                    + "month_3 = VALUES(month_3), "
                    + "month_4 = VALUES(month_4), "
                    + "month_5 = VALUES(month_5), "
                    + "month_6 = VALUES(month_6), "
                    + "total_attendance = VALUES(total_attendance)";

       // Prepare the statement
       ps = conn.prepareStatement(query);
       ps.setString(1, studentId);
       ps.setString(2, subjectId);
       ps.setString(3, month1.equals("nil") ? null : month1);
       ps.setString(4, month2.equals("nil") ? null : month2);
       ps.setString(5, month3.equals("nil") ? null : month3);
       ps.setString(6, month4.equals("nil") ? null : month4);
       ps.setString(7, month5.equals("nil") ? null : month5);
       ps.setString(8, month6.equals("nil") ? null : month6);
       ps.setString(9, totalAttendance.equals("nil") ? null : totalAttendance);

       // Execute the update
       ps.executeUpdate();


            // Redirect back to the attendance dashboard
            out.println(/*studentId+" "+subjectId+" "+month1+" "+month2+" "+month3+" "+month4+" "+month5+" "+month6+" "+totalAttendance*/);
            response.sendRedirect("Faculty/InchargeAttendanceDashboard.jsp?subject_id=" + subjectId);

        } catch (Exception e) {
            e.printStackTrace();
            // Handle any errors that may have occurred
            request.setAttribute("errorMessage", "An error occurred while updating attendance.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        } finally {
            // Close resources
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
