<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Section</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="text-center">Create Section</h1>
        <form action="../../create_section_servlet" method="post">
            <div class="form-group">
                <label for="section_id">Section ID:</label>
                <input type="text" class="form-control" id="section_id" name="section_id" required>
            </div>
            <div class="form-group">
                <label for="section_name">Section Name:</label>
                <input type="text" class="form-control" id="section_name" name="section_name" required>
            </div>
            <div class="form-group">
                <label for="section_name">Department ID:</label>
                <input type="text" class="form-control" id="section_name" name="department_id" required>
            </div>
            <button type="submit" class="btn btn-primary">Create Section</button>
        </form>
    </div>
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>
