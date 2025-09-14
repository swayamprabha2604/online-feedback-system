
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
import javax.servlet.http.HttpSession;

@WebServlet("/FeedbackFormServlet")
public class FeedbackFormServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("user_id");

        if (userId == null) {
            response.sendRedirect("user_login.html");
            return;
        }

        out.println("<html><head><title>Feedback Form</title></head><body>");
        out.println("<h2>Submit Your Feedback</h2>");
        out.println("<form action='FeedbackSubmitServlet' method='post'>");

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM questions");
            ResultSet rs = stmt.executeQuery();

            if (!rs.isBeforeFirst()) { // If no questions exist
                out.println("<p>No questions available.</p>");
            } else {
                while (rs.next()) {
                    int questionId = rs.getInt("id");
                    String questionText = rs.getString("question_text");

                    out.println("<p><strong>" + questionText + "</strong></p>");
                    out.println("<input type='hidden' name='question_id_" + questionId + "' value='" + questionId + "'>");
                    out.println("<input type='number' name='answer_" + questionId + "' min='1' max='5' required><br>");
                }
                out.println("<br><input type='submit' value='Submit Feedback'>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error loading questions!</p>");
        }

        out.println("</form>");
        out.println("</body></html>");
    }
}
