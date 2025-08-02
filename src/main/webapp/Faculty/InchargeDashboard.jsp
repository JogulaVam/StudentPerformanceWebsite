<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Incharge Dashboard - Edit Marks</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css">
    <script>
        // Submit form on subject or section selection change
        function submitForm() {
            document.getElementById("subjectForm").submit();
        }
    </script>
</head>
<body>
    <div class="container">
        <h2 class="my-4">Incharge Dashboard - Edit Marks</h2>

        <!-- Form for selecting subject and section -->
        <form id="subjectForm" action="InchargeDashboard.jsp" method="post">
            <div class="form-group">
                <label for="section">Select Section:</label>
                <select name="section_id" id="section" class="form-control" onchange="submitForm()">
                    <option value="">-- Select Section --</option>
                    <%
                        Connection conn = null;
                        PreparedStatement ps = null;
                        ResultSet rs = null;
                        String selectedSection = request.getParameter("section_id");
                        String selectedSubject = request.getParameter("subject_id");
                        String url = "jdbc:mysql://localhost:3306/student_dashboard";
                        String user = "root";
                        String password = "butterfly"; // Replace with your MySQL password

                        try {
                            // Establish database connection
                            Class.forName("com.mysql.cj.jdbc.Driver");
                            conn = DriverManager.getConnection(url, user, password);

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

            <div class="form-group">
                <label for="subject">Select Subject:</label>
                <select name="subject_id" id="subject" class="form-control" onchange="submitForm()">
                    <option value="">-- Select Subject --</option>
                    <%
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
                    %>
                </select>
            </div>
        </form>

        <%
            if (selectedSection != null && !selectedSection.isEmpty() && selectedSubject != null && !selectedSubject.isEmpty()) {
                // Query to get students and their marks for the selected section and subject
                String query = "SELECT s.student_id, s.first_name, s.last_name, "
                             + "m.midterm1, m.midterm2, m.semester_exam, m.assignment1, m.assignment2, m.gpa "
                             + "FROM Students s "
                             + "LEFT JOIN Marks m ON s.student_id = m.student_id AND m.subject_id = ? "
                             + "WHERE s.student_id LIKE ? "
                             + "ORDER BY s.student_id";
                ps = conn.prepareStatement(query);
                ps.setString(1, selectedSubject);
                ps.setString(2, selectedSection + "%"); // Filter students based on section
                rs = ps.executeQuery();
        %>
        <table class="table table-bordered mt-4">
            <thead class="thead-dark">
                <tr>
                    <th>Student ID</th>
                    <th>Student Name</th>
                    <th>Midterm 1</th>
                    <th>Midterm 2</th>
                    <th>Semester Exam</th>
                    <th>Assignment 1</th>
                    <th>Assignment 2</th>
                    <th>GPA</th>
                    <th>Update</th>
                </tr>
            </thead>
            <tbody>
                <%
                    while (rs.next()) {
                        String studentId = rs.getString("student_id");
                        String studentName = rs.getString("first_name") + " " + rs.getString("last_name");

                        String midterm1 = rs.getString("midterm1") != null ? rs.getString("midterm1") : "nil";
                        String midterm2 = rs.getString("midterm2") != null ? rs.getString("midterm2") : "nil";
                        String semesterExam = rs.getString("semester_exam") != null ? rs.getString("semester_exam") : "nil";
                        String assignment1 = rs.getString("assignment1") != null ? rs.getString("assignment1") : "nil";
                        String assignment2 = rs.getString("assignment2") != null ? rs.getString("assignment2") : "nil";
                        String gpa = rs.getString("gpa") != null ? rs.getString("gpa") : "nil";
                %>
                <tr>
                    <form action="../UpdateMarksServlet" method="post">
                        <td><%= studentId %></td>
                        <td><%= studentName %></td>
                        <td><input type="text" name="midterm1" value="<%= midterm1 %>" class="form-control" /></td>
                        <td><input type="text" name="midterm2" value="<%= midterm2 %>" class="form-control" /></td>
                        <td><input type="text" name="semester_exam" value="<%= semesterExam %>" class="form-control" /></td>
                        <td><input type="text" name="assignment1" value="<%= assignment1 %>" class="form-control" /></td>
                        <td><input type="text" name="assignment2" value="<%= assignment2 %>" class="form-control" /></td>
                        <td><input type="text" name="gpa" value="<%= gpa %>" readonly class="form-control" /></td>
                        <td>
                            <input type="hidden" name="student_id" value="<%= studentId %>" />
                            <input type="hidden" name="subject_id" value="<%= selectedSubject %>" />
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
