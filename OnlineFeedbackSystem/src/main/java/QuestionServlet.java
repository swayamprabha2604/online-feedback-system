import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/QuestionServlet")
public class QuestionServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String questionText = request.getParameter("question_text");
        String subject = request.getParameter("subject");

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO questions (question_text, subject) VALUES (?, ?)");
            stmt.setString(1, questionText);
            stmt.setString(2, subject);
            stmt.executeUpdate();
            response.sendRedirect("admin_dashboard.html");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
