
package ex4;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        HttpSession session = request.getSession();

        Integer attempts = (Integer) session.getAttribute("attempts");

        if (attempts == null) {
            attempts = 0;
        }

        out.println("<html><body>");

        if (attempts >= 3) {

            out.println("<h2>Account Locked!</h2>");
            out.println("<p>Maximum 3 login attempts reached.</p>");

        } else {

            UserDAO dao = new UserDAO();

            if (dao.login(username, password)) {

                session.removeAttribute("attempts");
                session.setAttribute("username", username);

                response.sendRedirect("WelcomeServlet");
                return;

            } else {

                attempts++;
                session.setAttribute("attempts", attempts);

                out.println("<h2>Invalid Username or Password</h2>");

                out.println("<p>Failed Attempts: "
                    + attempts + " / 3</p>");

                if (attempts >= 3) {
                    out.println("<p>Account Locked!</p>");
                } else {
                    out.println("<a href='login.html'>Try Again</a>");
                }
            }
        }

        out.println("<hr>");
        out.println("<p>Register Number :721225ADDA56"
            + " | Date time: " + new java.util.Date() + "</p>");

        out.println("</body></html>");
    }
}
