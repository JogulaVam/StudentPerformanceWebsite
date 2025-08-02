package Student;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import Admin.Achievement;
import Admin.Event;
import Admin.SubjectMark;
import Admin.Student;
import Servlet.DBUtil;

@WebServlet("/StudentDashboardServlet")
public class StudentDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        // Check if the student is logged in
        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        String studentId = (String) session.getAttribute("studentId");

        // Initialize objects for holding student data
        Student student = null;
        List<SubjectMark> subjectMarks = new ArrayList<>();
        ArrayList<Achievement> achievements = new ArrayList<>();
        ArrayList<Event> events = new ArrayList<>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBUtil.getConnection();

            // Fetch Student Details
            String studentQuery = "SELECT s.*, sec.section_name " +
                    "FROM Students s " +
                    "JOIN Sections sec ON s.section_id = sec.section_id " +
                    "WHERE s.student_id = ?";
stmt = conn.prepareStatement(studentQuery);
stmt.setString(1, studentId);
rs = stmt.executeQuery();

if (rs.next()) {
  student = new Student();
  student.setStudentId(rs.getString("student_id"));
  student.setFirstName(rs.getString("first_name"));
  student.setLastName(rs.getString("last_name"));

  // Parse and set Date of Birth
  String dobString = rs.getString("dob");
  LocalDate dob = LocalDate.parse(dobString);
  student.setDob(java.sql.Date.valueOf(dob));

  student.setEmail(rs.getString("email"));
  student.setPhone(rs.getString("phone"));

  // Get and set the Section Name
  student.setSectionId(rs.getString("section_id"));
  student.setSectionName(rs.getString("section_name")); // Assuming a setSectionName method exists
} else {
  System.out.println("Student not found.");
}
            // Close previous statement/resultset
            stmt.close();
            rs.close();

            // Fetch Marks and Attendance
            String marksQuery = "SELECT s.subject_name, m.midterm1, m.midterm2, m.semester_exam, " +
                                "m.assignment1, m.assignment2, " +
                                "a.month_1, a.month_2, a.month_3, a.month_4, a.month_5, a.month_6, a.total_attendance, " +
                                "m.gpa " +
                                "FROM Marks m " +
                                "JOIN Subjects s ON m.subject_id = s.subject_id " +
                                "JOIN Attendance a ON m.student_id = a.student_id AND m.subject_id = a.subject_id " +
                                "WHERE m.student_id = ?";
            stmt = conn.prepareStatement(marksQuery);
            stmt.setString(1, studentId);
            rs = stmt.executeQuery();

            while (rs.next()) {
                SubjectMark mark = new SubjectMark();
                mark.setSubjectName(rs.getString("subject_name"));
                mark.setMidterm1(rs.getInt("midterm1"));
                mark.setMidterm2(rs.getInt("midterm2"));
                mark.setSemesterExam(rs.getInt("semester_exam"));
                mark.setAssignment1(rs.getInt("assignment1"));
                mark.setAssignment2(rs.getInt("assignment2"));
                mark.setMonth1(rs.getFloat("month_1"));
                mark.setMonth2(rs.getFloat("month_2"));
                mark.setMonth3(rs.getFloat("month_3"));
                mark.setMonth4(rs.getFloat("month_4"));
                mark.setMonth5(rs.getFloat("month_5"));
                mark.setMonth6(rs.getFloat("month_6"));
                mark.setTotalAttendance(rs.getFloat("total_attendance"));
                mark.setGpa(rs.getString("gpa"));
                subjectMarks.add(mark);
            }

            // Close previous statement/resultset
            stmt.close();
            rs.close();

            // Fetch Achievements
            String achievementQuery = "SELECT * FROM Achievements WHERE student_id = ?";
            stmt = conn.prepareStatement(achievementQuery);
            stmt.setString(1, studentId);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Achievement achievement = new Achievement();
                achievement.setAchievementId(rs.getString("achievement_id"));
                achievement.setAchievementDescription(rs.getString("achievement_description"));
                achievement.setAchievementDate(rs.getDate("achievement_date"));
                achievements.add(achievement);
            }

            // Close previous statement/resultset
            stmt.close();
            rs.close();

            // Fetch Events
            String eventsQuery = "SELECT * FROM Events WHERE student_id = ?";
            stmt = conn.prepareStatement(eventsQuery);
            stmt.setString(1, studentId);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Event event = new Event();
                event.setEventId(rs.getString("event_id"));
                event.setEventDescription(rs.getString("event_description"));
                event.setEventDate(rs.getDate("event_date"));
                events.add(event);
            }

        } catch (SQLException e) {
            System.out.println(e);
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }

        // Set attributes for JSP
        request.setAttribute("studentId", studentId);
        request.setAttribute("student", student);
        request.setAttribute("subjectMarks", subjectMarks);
        request.setAttribute("achievements", achievements);
        request.setAttribute("events", events);

        // Forward to studentDashboard.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("/Student/studentDashboard.jsp");
        dispatcher.forward(request, response);
    }
}
