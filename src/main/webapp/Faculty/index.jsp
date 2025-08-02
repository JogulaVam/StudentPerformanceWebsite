<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Session validation to check if the faculty is logged in
    String facultyId = (String) session.getAttribute("facultyId");
    if (facultyId == null) {
        response.sendRedirect("index.jsp"); // Redirect to the login page if not logged in
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Faculty Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f7f7f7;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .dashboard-container {
            background-color: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
            text-align: center;
        }
        h2 {
            font-weight: 700;
            margin-bottom: 30px;
            color: #333;
        }
        .btn-custom {
            width: 100%;
            padding: 15px;
            margin: 10px 0;
            font-size: 18px;
            border-radius: 5px;
            background-color: #007bff;
            color: white;
        }
        .btn-custom:hover {
            background-color: #0056b3;
        }
        .button-container {
            display: flex;
            flex-direction: column;
            justify-content: space-between;
        }
    </style>
</head>
<body>
    <div class="dashboard-container">
        <h2>Faculty Dashboard</h2>
        <div class="button-container">
            <!-- View Student Data -->
            <a href="Faculty/login.jsp" class="btn btn-custom">View Student Data</a>
            <!-- Update Student Marks -->
            <a href="Faculty/InchargeDashboard.jsp" class="btn btn-custom">Update Student Marks</a>
            <!-- Update Student Attendance -->
            <a href="Faculty/InchargeAttendanceDashboard.jsp" class="btn btn-custom">Update Student Attendance</a>
            <!-- Logout Button -->
            <form action="./LogoutServlet" method="post">
                <button type="submit" class="btn btn-danger btn-custom">Logout</button>
            </form>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
