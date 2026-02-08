package seng2050.lab2;
import java.io.IOException; 
import java.io.PrintWriter; 
import jakarta.servlet.ServletException; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse; 
    
public class GreetingServlet extends HttpServlet{
    protected void doPost (HttpServletRequest req, HttpServletResponse resp) 
    throws ServletException, IOException {
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        PrintWriter out = resp.getWriter();
        if (firstName == null || lastName == null) {
            out.println("Sorry, something went wrong with your request. Make sure your parameters include a valid first and last name.");
        }
        else {
            out.println("""
                <!DOCTYPE html>
                <html>
                <head>
                <title>Greetings</title>
                <meta charset="UTF-8">
                </head>
                    """);
            out.println("<body>");
            out.println("<h1>Greetings!</h1>");
            out.println("<p>Hello " + firstName + " " + lastName + "!" + "</p>");
            out.println("</body>");
            out.println("</html>");
        }

    }
}
