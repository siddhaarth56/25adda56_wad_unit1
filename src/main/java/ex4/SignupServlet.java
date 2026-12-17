
package ex4;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User u = new User(username, password, email);

        UserDAO dao = new UserDAO();

        out.println("<html><body>");

        if (dao.register(u)) {

            out.println("<h2>Sign-up Successful!</h2>");
            out.println("<p>Your account has been created.</p>");
            out.println("<a href='login.html'>Login Now</a>");

        } else {

            out.println("<h2>Username Already Exists</h2>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>");
        out.println("<p>Register Number :721225ADDA56"
            + " | Date time: " + new java.util.Date() + "</p>");

        out.println("</body></html>");
    }
}
