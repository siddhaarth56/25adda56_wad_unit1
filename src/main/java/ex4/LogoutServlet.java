
package ex4;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>You have logged out successfully!</h2>");
        out.println("<a href='login.html'>Login Again</a>");

        out.println("<hr>");
        out.println("<p>Register Number :721225ADDA56"
            + " | Date time: " + new java.util.Date() + "</p>");

        out.println("</body></html>");
    }
}
