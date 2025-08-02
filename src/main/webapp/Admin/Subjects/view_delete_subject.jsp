<%@ page import="Servlet.DBUtil" %>
<%@ page import="java.sql.*" %>
<%@ page import="Admin.Subject" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View/Delete Subjects</title>
    <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container">
        <h1 class="text-center">View/Delete Subjects</h1>

        <!-- Table to display subjects -->
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Subject ID</th>
                    <th>Subject Name</th>
                    <th>Credits</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% 
                // Fetch subjects from the database
                try (Connection conn = DBUtil.getConnection();
                     PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Subjects");
                     ResultSet rs = stmt.executeQuery()) {
                     
                    while (rs.next()) {
                        %>
                        <tr>
                            <td><%= rs.getString("subject_id") %></td>
                            <td><%= rs.getString("subject_name") %></td>
                            <td><%= rs.getInt("credits") %></td>
                            <td>
                                <form action="view_delete_subject_servlet" method="POST" style="display:inline;">
            						<input type="hidden" name="action" value="delete">
            						<input type="hidden" name="subject_id" value="<%= rs.getString("subject_id") %>">
            						<input type="hidden" name="section_id" value="<%= rs.getString("subject_id") %>">
            						<button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to delete this section?');">Delete</button>
        						</form>
                            </td>
                        </tr>
                        <% 
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                    out.println("<p>Error fetching subject data.</p>");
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
