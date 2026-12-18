
package in.kce.hospital.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kce.hospital.dao.UserDAO;
import in.kce.hospital.model.User;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = new User(username, password);

        UserDAO dao = new UserDAO();

        boolean status = dao.register(user);

        out.println("<html><body>");

        if (status) {
            out.println("<h2>Registration Successful!</h2>");
            out.println("<a href='login.html'>Login Here</a>");
        } else {
            out.println("<h2>Registration Failed!</h2>");
            out.println("<p>Username may already exist or database connection failed.</p>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>");
        out.println("Register Number: 40<br>");
        out.println("Server Time: " + new java.util.Date());

        out.println("</body></html>");
    }
}
