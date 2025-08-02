<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="Admin.*" %>
<%@ page import="java.util.List" %>

<%
    // Check if the session exists and contains the studentId
    String studentId = (String) session.getAttribute("studentId");
    if (studentId == null) {
        response.sendRedirect("index.jsp");
        return;
    }
    
    // Prevent caching of the page
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0
    response.setDateHeader("Expires", 0); // Proxies
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <title>Student Dashboard</title>
    <!-- Bootstrap CSS -->
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .dashboard-container {
            margin-top: 50px;
        }
        .card {
            margin-bottom: 20px;
        }
        .card-header {
            font-weight: bold;
            background-color: #007bff;
            color: white;
        }
        .btn-custom {
            background-color: #007bff;
            color: white;
        }
        .btn-custom:hover {
            background-color: #0056b3;
        }
        .table-container {
            overflow-x: auto;
        }
        .table {
            min-width: 1200px; /* Adjust as needed */
        }
    </style>
</head>
<body>
    <div class="container dashboard-container">
        <h2 class="text-center mb-4">Student Dashboard</h2>
        
        <!-- Logout Button -->
        <div class="text-right mb-3">
            <form action="./LogoutServlet" method="post">
                <button type="submit" class="btn btn-danger">Logout</button>
            </form>
        </div>

        <!-- Student Details Section -->
        <div class="card">
            <div class="card-header">Student Details</div>
            <div class="card-body">
                <p><strong>Student ID:</strong> ${student.studentId}</p>
                <p><strong>Full Name:</strong> ${student.firstName} ${student.lastName}</p>
                <p><strong>Date of Birth:</strong> ${student.dob}</p>
                <p><strong>Email:</strong> ${student.email}</p>
                <p><strong>Phone:</strong> ${student.phone}</p>
                <p><strong>Section:</strong> ${student.sectionName}</p>
            </div>
        </div>

        <!-- Subject Marks Section -->
        <div class="card">
            <div class="card-header">
                <h4>Subject Marks</h4>
            </div>
            <div class="card-body">
                <div class="table-container">
                    <%
                        List<SubjectMark> subjectMarks = (List<SubjectMark>) request.getAttribute("subjectMarks");
                        if (subjectMarks != null && !subjectMarks.isEmpty()) {
                    %>
                    <table class="table table-striped table-bordered">
                        <thead>
                            <tr>
                                <th>Subject</th>
                                <th>Midterm 1</th>
                                <th>Midterm 2</th>
                                <th>Semester Exam</th>
                                <th>Assignment 1</th>
                                <th>Assignment 2</th>
                                <th>Month 1 Attendance</th>
                                <th>Month 2 Attendance</th>
                                <th>Month 3 Attendance</th>
                                <th>Month 4 Attendance</th>
                                <th>Month 5 Attendance</th>
                                <th>Month 6 Attendance</th>
                                <th>Total Attendance</th>
                                <th>GPA</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                for (SubjectMark mark : subjectMarks) {
                            %>
                            <tr>
                                <td><%= mark.getSubjectName() %></td>
                                <td><%= mark.getMidterm1() %></td>
                                <td><%= mark.getMidterm2() %></td>
                                <td><%= mark.getSemesterExam() %></td>
                                <td><%= mark.getAssignment1() %></td>
                                <td><%= mark.getAssignment2() %></td>
                                <td><%= mark.getMonth1() %></td>
                                <td><%= mark.getMonth2() %></td>
                                <td><%= mark.getMonth3() %></td>
                                <td><%= mark.getMonth4() %></td>
                                <td><%= mark.getMonth5() %></td>
                                <td><%= mark.getMonth6() %></td>
                                <td><%= mark.getTotalAttendance() %></td>
                                <td><%= mark.getGpa() %></td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                    <% } else { %>
                    <p>No subject marks found.</p>
                    <% } %>
                </div>
            </div>
        </div>

        <!-- Achievements Section -->
        <div class="card">
            <div class="card-header">Achievements</div>
            <div class="card-body">
                <%
                    List<Achievement> achievements = (List<Achievement>) request.getAttribute("achievements");
                    if (achievements != null && !achievements.isEmpty()) {
                %>
                <ul class="list-group mb-3">
                    <%
                        for (Achievement achievement : achievements) {
                    %>
                    <li class="list-group-item d-flex justify-content-between align-items-center">
                        <div>
                            <strong><%= achievement.getAchievementDescription() %></strong> - <%= achievement.getAchievementDate() %>
                        </div>
                        <form action="./UpdateAchievementsServlet" method="post" style="display:inline;">
                            <input type="hidden" name="achievement_id" value="<%= achievement.getAchievementId() %>">
                            <input type="hidden" name="student_id" value="${student.studentId}">
                            <input type="hidden" name="action" value="delete">
                            <button type="submit" class="btn btn-danger btn-sm">Delete</button>
                        </form>
                    </li>
                    <% } %>
                </ul>
                <% } else { %>
                <p>No achievements found.</p>
                <% } %>
                <!-- Form to Add Achievements -->
                <form action="./UpdateAchievementsServlet" method="post">
                    <div class="form-group">
                        <label for="achievement">Add New Achievement</label>
                        <input type="text" class="form-control" id="achievement" name="achievement_description" placeholder="Enter achievement details">
                        <input type="hidden" name="student_id" value="${student.studentId}">
                        <input type="hidden" name="action" value="add">
                    </div>
                    <button type="submit" class="btn btn-custom">Add Achievement</button>
                </form>
            </div>
        </div>

        <!-- Events Section -->
        <div class="card">
            <div class="card-header">Events</div>
            <div class="card-body">
                <%
                    List<Event> events = (List<Event>) request.getAttribute("events");
                    if (events != null && !events.isEmpty()) {
                %>
                <ul class="list-group mb-3">
                    <%
                        for (Event event : events) {
                    %>
                    <li class="list-group-item d-flex justify-content-between align-items-center">
                    	<div>
                        <strong><%= event.getEventDescription() %></strong> - <%= event.getEventDate() %>
                         </div>
                         <form action="./UpdateEventsServlet" method="post" style="display:inline;">
                            <input type="hidden" name="event_id" value="<%= event.getEventId() %>">
                            <input type="hidden" name="student_id" value="${student.studentId}">
                            <input type="hidden" name="action" value="delete">
                            <button type="submit" class="btn btn-danger btn-sm">Delete</button>
                        </form>
                        
                    </li>
                    <% } %>
                </ul>
                <% } else { %>
                <p>No events found.</p>
                <% } %>
                <!-- Form to Add Events -->
                <form action="./UpdateEventsServlet" method="post">
                    <div class="form-group">
                        <label for="event">Add New Event</label>
                        <input type="text" class="form-control" id="event" name="event_description" placeholder="Enter event details">
                        <input type="hidden" name="student_id" value="${student.studentId}">
                        <input type="hidden" name="action" value="insert">
                    </div>
                    <button type="submit" class="btn btn-custom">Add Event</button>
                </form>
            </div>
        </div>

    </div>

    <!-- Bootstrap JS and dependencies -->
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.9.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
