
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Admin Dashboard</title>");
        out.println("<link rel='stylesheet' href='styles.css'></head><body>");
        out.println("<h2>Feedback Submissions</h2>");
        out.println("<table border='1'><tr><th>User Name</th><th>Question</th><th>Answer</th></tr>");

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT users.name, questions.question_text, feedback.answer " +
                "FROM feedback " +
                "JOIN users ON feedback.user_id = users.id " +
                "JOIN questions ON feedback.question_id = questions.id"
            );
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                out.println("<tr><td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("question_text") + "</td>");
                out.println("<td>" + rs.getInt("answer") + "</td></tr>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error loading feedback!</p>");
        }

        out.println("</table>");
        out.println("<br><a href='admin_dashboard.html'><button>Back</button></a>");
        out.println("</body></html>");
    }
}
