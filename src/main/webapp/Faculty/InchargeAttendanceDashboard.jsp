<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Incharge Attendance Dashboard</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css">
    <script>
        function submitForm() {
            document.getElementById("attendanceForm").submit();
        }
    </script>
</head>
<body>
    <div class="container">
        <h2 class="my-4">Incharge Attendance Dashboard</h2>

        <form id="attendanceForm" action="InchargeAttendanceDashboard.jsp" method="post">
            <div class="form-group">
                <!-- Subject selection dropdown -->
                <label for="subject">Select Subject:</label>
                <select name="subject_id" id="subject" class="form-control" onchange="submitForm()">
                    <option value="">-- Select Subject --</option>
                    <%
                        Connection conn = null;
                        PreparedStatement ps = null;
                        ResultSet rs = null;
                        String selectedSubject = request.getParameter("subject_id");
                        String selectedSection = request.getParameter("section_id");

                        String url = "jdbc:mysql://localhost:3306/student_dashboard";
                        String user = "root";
                        String password = "butterfly"; // Replace with your MySQL password

                        try {
                            // Establish database connection
                            Class.forName("com.mysql.cj.jdbc.Driver");
                            conn = DriverManager.getConnection(url, user, password);

                            // Query to get all subjects
                            String subjectQuery = "SELECT subject_id, subject_name FROM Subjects";
                            ps = conn.prepareStatement(subjectQuery);
                            rs = ps.executeQuery();

                            while (rs.next()) {
                                String subjectId = rs.getString("subject_id");
                                String subjectName = rs.getString("subject_name");
                                String isSelected = selectedSubject != null && selectedSubject.equals(subjectId) ? "selected" : "";
                    %>
                    <option value="<%= subjectId %>" <%= isSelected %>><%= subjectName %></option>
                    <%
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        } finally {
                            if (rs != null) rs.close();
                            if (ps != null) ps.close();
                        }
                    %>
                </select>

                <!-- Section selection dropdown -->
                <label for="section">Select Section:</label>
                <select name="section_id" id="section" class="form-control" onchange="submitForm()">
                    <option value="">-- Select Section --</option>
                    <%
                        try {
                            // Query to get all sections
                            String sectionQuery = "SELECT section_id, section_name FROM Sections";
                            ps = conn.prepareStatement(sectionQuery);
                            rs = ps.executeQuery();

                            while (rs.next()) {
                                String sectionId = rs.getString("section_id");
                                String sectionName = rs.getString("section_name");
                                String isSelected = selectedSection != null && selectedSection.equals(sectionId) ? "selected" : "";
                    %>
                    <option value="<%= sectionId %>" <%= isSelected %>><%= sectionName %></option>
                    <%
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        } finally {
                            if (rs != null) rs.close();
                            if (ps != null) ps.close();
                        }
                    %>
                </select>
            </div>
        </form>

        <%
            if (selectedSubject != null && !selectedSubject.isEmpty() && selectedSection != null && !selectedSection.isEmpty()) {
                // Query to get students and their attendance for the selected subject and section
               String query = "SELECT s.student_id, s.first_name, s.last_name, "
             + "IFNULL(a.month_1, 'nil') AS month_1, "
             + "IFNULL(a.month_2, 'nil') AS month_2, "
             + "IFNULL(a.month_3, 'nil') AS month_3, "
             + "IFNULL(a.month_4, 'nil') AS month_4, "
             + "IFNULL(a.month_5, 'nil') AS month_5, "
             + "IFNULL(a.month_6, 'nil') AS month_6, "
             + "IFNULL(a.total_attendance, 'nil') AS total_attendance "
             + "FROM Students s "
             + "LEFT JOIN Attendance a ON s.student_id = a.student_id AND a.subject_id = ? "
             + "WHERE s.section_id = ? "
             + "ORDER BY s.student_id";

			ps = conn.prepareStatement(query);
			ps.setString(1, selectedSubject);  // Set the subject_id
			ps.setString(2, selectedSection);  // Set the section_id
			rs = ps.executeQuery();


                // Process the result set
                List<Map<String, String>> students = new ArrayList<>();
                while (rs.next()) {
                    Map<String, String> studentData = new HashMap<>();
                    studentData.put("student_id", rs.getString("student_id"));
                    studentData.put("student_name", rs.getString("first_name") + " " + rs.getString("last_name"));
                    studentData.put("month_1", rs.getString("month_1"));
                    studentData.put("month_2", rs.getString("month_2"));
                    studentData.put("month_3", rs.getString("month_3"));
                    studentData.put("month_4", rs.getString("month_4"));
                    studentData.put("month_5", rs.getString("month_5"));
                    studentData.put("month_6", rs.getString("month_6"));
                    studentData.put("total_attendance", rs.getString("total_attendance"));
                    students.add(studentData);
                }

                // Display the table
        %>

        <table class="table table-bordered mt-4">
            <thead class="thead-dark">
                <tr>
                    <th>Student ID</th>
                    <th>Student Name</th>
                    <th>Month 1</th>
                    <th>Month 2</th>
                    <th>Month 3</th>
                    <th>Month 4</th>
                    <th>Month 5</th>
                    <th>Month 6</th>
                    <th>Total Attendance</th>
                    <th>Update</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (Map<String, String> student : students) {
                        String studentId = student.get("student_id");
                        String studentName = student.get("student_name");
                        String month1 = student.get("month_1");
                        String month2 = student.get("month_2");
                        String month3 = student.get("month_3");
                        String month4 = student.get("month_4");
                        String month5 = student.get("month_5");
                        String month6 = student.get("month_6");
                        String totalAttendance = student.get("total_attendance");
                %>
                <tr>
                    <form action="../UpdateAttendanceServlet" method="post">
                        <td><%= studentId %></td>
                        <td><%= studentName %></td>
                        <td><input type="text" name="month_1" value="<%= month1 %>" class="form-control" /></td>
                        <td><input type="text" name="month_2" value="<%= month2 %>" class="form-control" /></td>
                        <td><input type="text" name="month_3" value="<%= month3 %>" class="form-control" /></td>
                        <td><input type="text" name="month_4" value="<%= month4 %>" class="form-control" /></td>
                        <td><input type="text" name="month_5" value="<%= month5 %>" class="form-control" /></td>
                        <td><input type="text" name="month_6" value="<%= month6 %>" class="form-control" /></td>
                        <td><input type="text" name="total_attendance" value="<%= totalAttendance %>" readonly class="form-control" /></td>
                        <td>
                            <input type="hidden" name="student_id" value="<%= studentId %>" />
                            <input type="hidden" name="subject_id" value="<%= selectedSubject %>" />
                            <input type="hidden" name="section_id" value="<%= selectedSection %>" />
                            <button type="submit" class="btn btn-primary">Update</button>
                        </td>
                    </form>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
        <%
                rs.close();
                ps.close();
            }
            if (conn != null) conn.close();
        %>
    </div>
    <script>
        // Function to manage browser history
        function preventBackNavigation() {
            // Push the current state to the history
            history.pushState(null, null, window.location.href);

            // Add an event listener for the popstate event
            window.onpopstate = function() {
                // Redirect to your desired page when back button is pressed
                window.location.href = "../ffservlet"; // Change this to your desired page
            };
        }

        // Call the preventBackNavigation function on page load
        window.onload = preventBackNavigation;
    </script>
     <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
