<%@ page import="java.util.List" %>
<%@ page import="Admin.Faculty" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View and Delete Faculty</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="text-center">Faculty</h1>
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Faculty ID</th>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Department</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% 
                // Assuming you have a list of faculty in a variable named 'facultyList'
                // Replace with your actual data retrieval logic
                List<Faculty> facultyList = (List<Faculty>) request.getAttribute("facultyList");
                for (Faculty faculty : facultyList) {
                %>
                <tr>
                    <td><%= faculty.getFacultyId() %></td>
                    <td><%= faculty.getFirstName() %></td>
                    <td><%= faculty.getLastName() %></td>
                    <td><%= faculty.getEmail() %></td>
                    <td><%= faculty.getPhone() %></td>
                    <td><%= faculty.getDepartmentId() %></td>
                    <td>
                        <a href="edit_faculty_servlet?id=<%= faculty.getFacultyId() %>" class="btn btn-warning btn-sm">Edit</a>
                         <form action="view_delete_faculty_servlet" method="POST" style="display:inline;">
            				<input type="hidden" name="action" value="delete">
            				<input type="hidden" name="faculty_id" value="<%= faculty.getFacultyId() %>">
            				<input type="hidden" name="section_id" value="<%= faculty.getFacultyId() %>">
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
