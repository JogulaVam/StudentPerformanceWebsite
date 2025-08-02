<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<%
    // Session validation
    if (session.getAttribute("adminId") == null) {
        response.sendRedirect("index.jsp"); // Redirect to login page if not logged in
        return; // Stop further execution
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .container {
            margin-top: 30px;
        }
        .card {
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1 class="text-center">Admin Dashboard</h1>
        
        <!-- Logout Button -->
        <form action="LogoutServlet" method="post" style="text-align: right; margin-bottom: 20px;">
            <button type="submit" class="btn btn-danger">Logout</button>
        </form>

        <!-- Departments Section -->
        <div class="card">
            <div class="card-header">
                <h4>Departments</h4>
            </div>
            <div class="card-body">
                <a href="Admin/Department/create_department.jsp" class="btn btn-primary">Create Department</a>
                <a href="view_delete_department_servlet" class="btn btn-secondary">View Departments</a>
            </div>
        </div>

        <!-- Sections Section -->
        <div class="card">
            <div class="card-header">
                <h4>Sections</h4>
            </div>
            <div class="card-body">
                <a href="Admin/Section/create_section.jsp" class="btn btn-primary">Create Section</a>
                <a href="view_section_servlet" class="btn btn-secondary">View Sections</a>
            </div>
        </div>

        <!-- Students Section -->
        <div class="card">
            <div class="card-header">
                <h4>Students</h4>
            </div>
            <div class="card-body">
                <a href="Admin/Student/create_student.jsp" class="btn btn-primary">Create Student</a>
                <a href="view_delete_student_servlet" class="btn btn-secondary">View Students</a>
            </div>
        </div>

        <!-- Faculty Section -->
        <div class="card">
            <div class="card-header">
                <h4>Faculty</h4>
            </div>
            <div class="card-body">
                <a href="Admin/Faculty/create_faculty.jsp" class="btn btn-primary">Create Faculty</a>
                <a href="view_delete_faculty_servlet" class="btn btn-secondary">View Faculty</a>
            </div>
        </div>
        
        <!-- Subject Section -->
        <div class="card">
            <div class="card-header">
                <h4>Subject</h4>
            </div>
            <div class="card-body">
                <a href="Admin/Subjects/create_subject.jsp" class="btn btn-primary">Create Subjects</a>
                <a href="view_delete_subject_servlet" class="btn btn-secondary">View Subjects</a>
            </div>
        </div>

    </div>

    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
