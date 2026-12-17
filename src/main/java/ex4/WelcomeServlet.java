
package ex4;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        // Check whether the user is logged in
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Welcome</title></head>");
        out.println("<body>");

        out.println("<h2>Welcome to Canteen Management System</h2>");
        out.println("<h3>Hello, " + escapeHtml(username) + "!</h3>");

        out.println("<h3>Registered Users</h3>");
        out.println("<table border='1' cellpadding='8'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("</tr>");

        try {
            UserDAO dao = new UserDAO();
            List<User> users = dao.getAllUsers();

            for (User user : users) {
                out.println("<tr>");
                out.println("<td>" + user.getId() + "</td>");
                out.println("<td>" + escapeHtml(user.getUsername()) + "</td>");
                out.println("<td>" + escapeHtml(user.getEmail()) + "</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            out.println("<tr><td colspan='3'>Unable to retrieve users.</td></tr>");
            e.printStackTrace();
        }

        out.println("</table>");

        out.println("<br>");
        out.println("<a href='LogoutServlet'>Logout</a>");

        out.println("<hr>");
        out.println("<footer>");
        out.println("Register Number :721225ADDA56 | Date time: "
                + new java.util.Date());
        out.println("</footer>");

        out.println("</body>");
        out.println("</html>");
    }

    // Prevent HTML characters in database values from being interpreted as HTML
    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
}
