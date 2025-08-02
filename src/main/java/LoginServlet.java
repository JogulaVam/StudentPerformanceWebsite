import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/indexloginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String loginType = request.getParameter("loginType");
        String email = request.getParameter("username");
        String password = request.getParameter("password");
        String id = "";
        boolean isAuthenticated = false;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_dashboard", "root", "butterfly");
            String query = "";

            if ("admin".equalsIgnoreCase(loginType)) {
                query = "SELECT * FROM Admins WHERE email = ? AND password = ?";
            } else if ("faculty".equalsIgnoreCase(loginType)) {
                query = "SELECT * FROM Faculty WHERE email = ? AND password = ?";
            }

            if (!query.isEmpty()) {
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, email);
                pstmt.setString(2, password); // Ensure proper password handling (e.g., hashing)

                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                     // Set to true only if we found a matching record
                if ("admin".equalsIgnoreCase(loginType)) {
                	id = rs.getString("admin_id"); // or "admin_id" if you query for admin
                    isAuthenticated = true;
                } else if ("faculty".equalsIgnoreCase(loginType)) {
                	id = rs.getString("faculty_id"); // or "admin_id" if you query for admin
                    isAuthenticated = true;
                }
                
                }
                
                rs.close();
                pstmt.close();
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (isAuthenticated) {
            HttpSession session = request.getSession();
            session.setAttribute("facultyId", id); // Store faculty ID in session
            if ("admin".equalsIgnoreCase(loginType)) {
            	session.setAttribute("adminId", id);
                response.sendRedirect("admin_dashboard.jsp");
            } else if ("faculty".equalsIgnoreCase(loginType)) {
            	session.setAttribute("facultyId", id);
                response.sendRedirect("ffservlet");
            }
        } else {
            response.sendRedirect("index.jsp?error=Invalid credentials");
        }
    }
}
