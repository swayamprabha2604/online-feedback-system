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

@WebServlet("/ViewFeedbackServlet")
public class ViewFeedbackServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>All Submitted Feedback</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f4f4f4; text-align: center; }");
        out.println("h2 { color: #333; }");
        out.println("table { width: 90%; margin: 20px auto; border-collapse: collapse; background: white; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
        out.println("th, td { padding: 12px; border: 1px solid #ddd; text-align: center; }");
        out.println("th { background-color: #007bff; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
        out.println("button { padding: 10px 20px; margin-top: 20px; background-color: #28a745; color: white; border: none; border-radius: 5px; cursor: pointer; }");
        out.println("button:hover { background-color: #218838; }");
        out.println("</style>");
        out.println("</head><body>");

        out.println("<h2>All Submitted Feedback</h2>");

        out.println("<table>");
        out.println("<tr><th>User ID</th><th>Question</th><th>Answer</th><th>Submitted On</th></tr>");

        try (Connection conn = DatabaseConnection.getConnection()) {
            String query = "SELECT f.user_id, q.question_text, f.answer, f.submission_date " +
                           "FROM feedback f JOIN questions q ON f.question_id = q.id ORDER BY f.submission_date DESC";

            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            boolean hasFeedback = false;

            while (rs.next()) {
                hasFeedback = true;
                int userId = rs.getInt("user_id");
                String question = rs.getString("question_text");
                int answer = rs.getInt("answer");
                String date = rs.getString("submission_date");

                out.println("<tr>");
                out.println("<td>" + userId + "</td>");
                out.println("<td>" + question + "</td>");
                out.println("<td>" + answer + "</td>");
                out.println("<td>" + date + "</td>");
                out.println("</tr>");
            }

            if (!hasFeedback) {
                out.println("<tr><td colspan='4'>No feedback has been submitted yet.</td></tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<tr><td colspan='4'>Error fetching feedback data.</td></tr>");
        }

        out.println("</table>");
        out.println("<a href='admin_dashboard.html'><button>Back To Dashboard</button></a>");
        out.println("</body></html>");
    }
}

