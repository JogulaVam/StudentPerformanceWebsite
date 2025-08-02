<%@ page import="Admin.Faculty" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Faculty</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="text-center">Edit Faculty</h1>
        <form action="edit_faculty_servlet" method="post">
            <% 
                Faculty faculty = (Faculty) request.getAttribute("faculty");
                if (faculty != null) {
            %>
                <input type="hidden" name="faculty_id" value="<%= faculty.getFacultyId() %>">
                <div class="form-group">
                    <label for="first_name">First Name</label>
                    <input type="text" class="form-control" id="first_name" name="first_name" value="<%= faculty.getFirstName() %>" required>
                </div>
                <div class="form-group">
                    <label for="last_name">Last Name</label>
                    <input type="text" class="form-control" id="last_name" name="last_name" value="<%= faculty.getLastName() %>" required>
                </div>
                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" class="form-control" id="email" name="email" value="<%= faculty.getEmail() %>" required>
                </div>
                <div class="form-group">
                    <label for="phone">Phone</label>
                    <input type="text" class="form-control" id="phone" name="phone" value="<%= faculty.getPhone() %>">
                </div>
                <div class="form-group">
                    <label for="department_id">Department ID</label>
                    <input type="text" class="form-control" id="department_id" name="department_id" value="<%= faculty.getDepartmentId() %>">
                </div>
                <button type="submit" class="btn btn-primary">Update</button>
            <% 
                } else {
                    out.println("<p>Faculty not found.</p>");
                }
            %>
        </form>
    </div>
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
