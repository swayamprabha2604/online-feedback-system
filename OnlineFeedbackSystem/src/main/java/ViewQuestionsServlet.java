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

@WebServlet("/ViewQuestionsServlet")
public class ViewQuestionsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Manage Questions</title>");
        out.println("<style>");
        out.println("body { margin: 0; padding: 0; font-family: 'Segoe UI', sans-serif; background-color: #f0f2f5; }");
        out.println(".container { max-width: 1000px; margin: auto; padding: 30px; background: #fff; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
        out.println("h2, h3 { text-align: center; color: #333; }");
        out.println("form.add-form { text-align: center; margin-bottom: 30px; }");
        out.println("form.add-form input[type='text'] { padding: 10px; width: 60%; border: 1px solid #ccc; border-radius: 4px; }");
        out.println("form.add-form input[type='submit'] { padding: 10px 20px; margin-left: 10px; background-color: #28a745; color: white; border: none; border-radius: 4px; cursor: pointer; }");
        out.println("form.add-form input[type='submit']:hover { background-color: #218838; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
        out.println("th, td { padding: 12px; text-align: left; border: 1px solid #ddd; }");
        out.println("th { background-color: #007bff; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
        out.println(".actions { display: flex; gap: 10px; flex-wrap: wrap; }");
        out.println(".actions form { display: flex; gap: 10px; align-items: center; }");
        out.println(".actions input[type='text'] { padding: 5px; width: 250px; border: 1px solid #ccc; border-radius: 4px; }");
        out.println(".actions input[type='submit'] { padding: 6px 14px; border: none; border-radius: 4px; color: white; cursor: pointer; font-weight: bold; }");
        out.println(".edit-btn { background-color: #ffc107; }");
        out.println(".edit-btn:hover { background-color: #e0a800; }");
        out.println(".delete-btn { background-color: #dc3545; }");
        out.println(".delete-btn:hover { background-color: #c82333; }");
        out.println(".back { margin-top: 30px; text-align: center; }");
        out.println(".back button { padding: 10px 20px; background-color: #17a2b8; color: white; border: none; border-radius: 4px; cursor: pointer; }");
        out.println(".back button:hover { background-color: #138496; }");
        out.println("</style>");
        out.println("</head><body>");

        out.println("<div class='container'>");
        out.println("<h2>Manage Questions</h2>");
        out.println("<h3>Add New Question</h3>");

        // Add new question form
        out.println("<form method='post' action='AddQuestionServlet' class='add-form'>");
        out.println("<input type='text' name='question_text' placeholder='Enter a new question' required>");
        out.println("<input type='submit' value='Add Question'>");
        out.println("</form>");

        out.println("<table>");
        out.println("<tr><th>ID</th><th>Question</th><th>Actions</th></tr>");

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM questions");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int questionId = rs.getInt("id");
                String questionText = rs.getString("question_text");

                out.println("<tr>");
                out.println("<td>" + questionId + "</td>");
                out.println("<td>" + questionText + "</td>");
                out.println("<td>");
                out.println("<div class='actions'>");

                // Edit form
                out.println("<form method='post' action='EditQuestionServlet'>");
                out.println("<input type='hidden' name='id' value='" + questionId + "'>");
                out.println("<input type='text' name='question_text' value='" + questionText + "' required>");
                out.println("<input type='submit' class='edit-btn' value='Edit'>");
                out.println("</form>");

                // Delete form
                out.println("<form method='post' action='DeleteQuestionServlet' onsubmit='return confirm(\"Are you sure you want to delete this question?\");'>");
                out.println("<input type='hidden' name='question_id' value='" + questionId + "'>");
                out.println("<input type='submit' class='delete-btn' value='Delete'>");
                out.println("</form>");

                out.println("</div>");
                out.println("</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<tr><td colspan='3' style='color:red;'>Error loading questions.</td></tr>");
        }

        out.println("</table>");

        out.println("<div class='back'>");
        out.println("<a href='admin_dashboard.html'><button>Back to Dashboard</button></a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</body></html>");
    }
}
