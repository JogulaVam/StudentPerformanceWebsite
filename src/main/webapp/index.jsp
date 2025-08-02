<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Record System Login</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(to bottom right, #f0f2f5, #ffffff);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .container {
            display: flex;
            justify-content: space-around;
            width: 100%;
            max-width: 900px;
        }
        .card {
            background-color: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 400px;
        }
        .login-header {
            text-align: center;
            margin-bottom: 20px;
        }
        h2, h4 {
            font-weight: 700;
            color: #333;
        }
        .form-select, .form-control {
            margin-bottom: 15px;
        }
        .btn-student {
            width: 100%;
            background-color: #dc3545;  /* Changed to red */
            color: white;
            padding: 10px;
            font-size: 16px;
            border-radius: 5px;
        }
        .btn-student:hover {
            background-color: #c82333;
        }
        .btn-faculty-admin {
            width: 100%;
            background-color: #007bff;
            color: white;
            padding: 10px;
            font-size: 16px;
            border-radius: 5px;
        }
        .btn-faculty-admin:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>
    <div class="container">
        <!-- Student Login Card -->
        <div class="card">
            <h3 class="text-center mb-4">Student Login</h3>
            <!-- Login Form -->
            <form action="./StudentLoginServlet" method="post">
                <div class="form-group">
                    <label for="studentId">Student ID</label>
                    <input type="text" class="form-control" id="studentId" name="studentId" placeholder="Enter your student ID" required>
                </div>
                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password" class="form-control" id="password" name="password" placeholder="Enter your password" required>
                </div>
                <button type="submit" class="btn btn-student btn-block">Login</button>
            </form>
            <!-- Display error message if there is an error -->
            <c:if test="${not empty errorMessage}">
                <div class="alert  mt-3">
                    ${errorMessage}
                </div>
            </c:if>
        </div>

        <!-- Faculty/Admin Login Card -->
        <div class="card">
            <div class="login-header">
                <h4>Faculty / Admin Login</h4>
            </div>
            <form action="indexloginServlet" method="POST">
                <!-- User Type Selection -->
                <div class="mb-3">
                    <label for="userType" class="form-label">Select User Type</label>
                    <select class="form-select" id="userType" name="loginType" required>
                        <option value="" selected disabled>Choose...</option>
                        <option value="faculty">Faculty</option>
                        <option value="admin">Admin</option>
                    </select>
                </div>
                <!-- Username Input -->
                <div class="mb-3">
                    <label for="facultyAdminUsername" class="form-label">Username</label>
                    <input type="text" class="form-control" id="facultyAdminUsername" name="username" placeholder="Enter your username" required>
                </div>
                <!-- Password Input -->
                <div class="mb-3">
                    <label for="facultyAdminPassword" class="form-label">Password</label>
                    <input type="password" class="form-control" id="facultyAdminPassword" name="password" placeholder="Enter your password" required>
                </div>
                <!-- Submit Button -->
                <button type="submit" class="btn btn-faculty-admin">Login as Faculty/Admin</button>
            </form>
            <!-- Display error message if there is an error -->
            <c:if test="${not empty errorMessage}">
                <div class="alert  mt-3">
                    ${errorMessage}
                </div>
            </c:if>
        </div>
    </div>
    
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.2/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
