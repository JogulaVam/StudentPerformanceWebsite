<%@ page import="Admin.Student" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View and Delete Students</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="text-center">Students</h1>
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Student ID</th>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Section</th>
                    <th>Date of Birth</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% 
                // Assuming you have a list of students in a variable named 'students'
                // Replace with your actual data retrieval logic
                List<Student> students = (List<Student>) request.getAttribute("students");
                for (Student student : students) {
                %>
                <%
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    Date dob = student.getDob(); // assuming this returns java.util.Date
%>
                
                <tr>
                    <td><%= student.getStudentId() %></td>
                    <td><%= student.getFirstName() %></td>
                    <td><%= student.getLastName() %></td>
                    <td><%= student.getEmail() %></td>
                    <td><%= student.getPhone() %></td>
                    <td><%= student.getSectionId() %></td>
					<td><%= sdf.format(dob) %></td>                   
					 <td>
                        <a href="student_edit_servlet?id=<%= student.getStudentId() %>" class="btn btn-warning btn-sm">Edit</a>
                        <form action="view_delete_student_servlet" method="POST" style="display:inline;">
            				<input type="hidden" name="action" value="delete">
            				<input type="hidden" name="student_id" value="<%= student.getStudentId() %>">
            				<input type="hidden" name="section_id" value="<%= student.getStudentId() %>">
            				<button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to delete this section?');">Delete</button>
        				</form>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
