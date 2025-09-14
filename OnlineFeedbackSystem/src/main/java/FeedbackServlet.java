import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/FeedbackServlet")
public class FeedbackServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Feedback Form</title>");
        out.println("<link rel='stylesheet' href='styles.css'>");
        out.println("</head><body>");
        out.println("<div class='feedback-container'>");
        out.println("<h2>Feedback Form</h2>");
        out.println("<form action='SubmitFeedbackServlet' method='post'>");

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM questions ORDER BY id ASC");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int questionId = rs.getInt("id");
                String questionText = rs.getString("question_text");

                out.println("<div class='question-block'>");
                out.println("<p class='question-text'>" + questionText + "</p>");
                out.println("<div class='rating-options'>");

                for (int i = 1; i <= 5; i++) {
                    out.println("<label><input type='radio' name='answer_" + questionId + "' value='" + i + "'> " + i + "</label>");
                }

                out.println("</div></div>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p class='error'>Error loading questions!</p>");
        }

        out.println("<br><input type='submit' value='Submit Feedback'>");
        out.println("</form></div></body></html>");
    }
}
