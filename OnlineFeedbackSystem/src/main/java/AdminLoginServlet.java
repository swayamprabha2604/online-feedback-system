
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email.equals("admin@example.com") && password.equals("admin123")) {
            HttpSession session = request.getSession();
            session.setAttribute("admin", true);
            response.sendRedirect("admin_dashboard.html");
        } else {
            response.getWriter().println("Invalid Admin Credentials!");
        }
    }
}
