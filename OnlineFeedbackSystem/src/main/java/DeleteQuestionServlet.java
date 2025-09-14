import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteQuestionServlet")
public class DeleteQuestionServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String questionId = request.getParameter("question_id");

        if (questionId == null || questionId.trim().isEmpty()) {
            response.sendRedirect("ViewQuestionsServlet?error=Invalid+question+ID");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM questions WHERE id = ?");
            stmt.setInt(1, Integer.parseInt(questionId));
            int rowsDeleted = stmt.executeUpdate();

            if (rowsDeleted > 0) {
                response.sendRedirect("ViewQuestionsServlet?success=Question+deleted+successfully");
            } else {
                response.sendRedirect("ViewQuestionsServlet?error=Question+not+found");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ViewQuestionsServlet?error=Unexpected+error");
        }
    }
}
