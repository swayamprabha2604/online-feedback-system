import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/SubmitFeedbackServlet")
public class SubmitFeedbackServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect("login.html"); // redirect if no session or not logged in
            return;
        }

        int userId = (int) session.getAttribute("user_id");

        try (Connection conn = DatabaseConnection.getConnection()) {
            Enumeration<String> parameterNames = request.getParameterNames();
            boolean hasAnswers = false;

            while (parameterNames.hasMoreElements()) {
                String paramName = parameterNames.nextElement();
                if (paramName.startsWith("answer_")) {
                    int questionId = Integer.parseInt(paramName.substring(7));
                    int answer = Integer.parseInt(request.getParameter(paramName));

                    PreparedStatement stmt = conn.prepareStatement(
                        "INSERT INTO feedback (user_id, question_id, answer) VALUES (?, ?, ?)"
                    );
                    stmt.setInt(1, userId);
                    stmt.setInt(2, questionId);
                    stmt.setInt(3, answer);
                    stmt.executeUpdate();

                    hasAnswers = true;
                }
            }

            if (hasAnswers) {
                response.sendRedirect("feedback_success.html");
            } else {
                response.setContentType("text/html");
                response.getWriter().println("<h3>No answers submitted. Please go back and try again.</h3>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setContentType("text/html");
            response.getWriter().println("<h3>Error submitting feedback. Please try again.</h3>");
        }
    }
}
