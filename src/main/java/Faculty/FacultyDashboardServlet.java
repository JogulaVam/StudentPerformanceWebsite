package Faculty;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/ffservlet") // Adjust according to your actual servlet mapping
public class FacultyDashboardServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check for session validity
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("facultyId") == null) {
            response.sendRedirect("./index.jsp"); // Redirect to login if session is invalid
            return;
        }

        // Set headers to prevent caching
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
        response.setHeader("Pragma", "no-cache"); // HTTP 1.0.
        response.setDateHeader("Expires", 0); // Proxies.

        // Proceed to render the dashboard
        request.getRequestDispatcher("Faculty/index.jsp?facultyId="+session.getAttribute("facultyId")).forward(request, response);
    }
}
