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

@WebServlet("/LoadQuestionsServlet")
public class LoadQuestionsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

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

                out.println("</div>");
                out.println("</div>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p class='error'>Error loading questions!</p>");
        }
    }
}
