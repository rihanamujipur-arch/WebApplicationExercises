
package in.kce.hospital.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        out.println("<html><body>");

        if (session == null ||
            session.getAttribute("username") == null) {

            out.println("<h2>Please login first!</h2>");
            out.println("<a href='login.html'>Login</a>");

        } else {

            String username =
                (String) session.getAttribute("username");

            out.println("<h2>Welcome to Hospital Management System!</h2>");
            out.println("<h3>Hello, " + username + "!</h3>");
            out.println("<p>Login Successful!</p>");

            out.println("<p>Register Number: 40</p>");
            out.println("<p>Server Time: " + new java.util.Date() + "</p>");
        }

        out.println("</body></html>");
    }
}
