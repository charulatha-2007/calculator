package addnumbers;

import jakarta.servlet.ServletException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class addnumbers
 */
@WebServlet("/addnumbers")
public class addnumbers extends HttpServlet {
	@Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        // Get numbers from HTML form
        int num1 = Integer.parseInt(request.getParameter("num1"));
        int num2 = Integer.parseInt(request.getParameter("num2"));

        int sum = num1 + num2;

        // Prepare response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Addition Result</h2>");
        out.println("<p>" + num1 + " + " + num2 + " = " + sum + "</p>");
        out.println("<br><a href='addition.html'>Add Again</a>");
        out.println("</body></html>");
    }
}