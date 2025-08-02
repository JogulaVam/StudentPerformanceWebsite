<%@ page import="Admin.Department" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View and Delete Departments</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="text-center">Departments</h1>
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Department ID</th>
                    <th>Department Name</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% 
                // Retrieve the list of departments from the request attribute
                List<Department> departments = (List<Department>) request.getAttribute("departments");
                if (departments != null) {
                    for (Department dept : departments) {
                %>
                <tr>
                <% out.println(dept.getDepartmentId()) ;%>
                    <td><%= dept.getDepartmentId() %></td>
                    <td><%= dept.getDepartmentName() %></td>
                    <td>
                        <form action="view_delete_department_servlet" method="POST" style="display:inline;">
            				<input type="hidden" name="action" value="delete">
            				<input type="hidden" name="department_id" value="<%= dept.getDepartmentId() %>">
            				<input type="hidden" name="section_id" value="<%= dept.getDepartmentId() %>">
            				<button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to delete this section?');">Delete</button>
        				</form>
                    </td>
                </tr>
                <% 
                    }
                } else {
                    out.println("<tr><td colspan='3'>No departments found.</td></tr>");
                }
                %>
            </tbody>
        </table>
    </div>
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
