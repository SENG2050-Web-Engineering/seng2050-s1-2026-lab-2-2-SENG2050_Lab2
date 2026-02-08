package seng2050.lab2;
import java.io.IOException; 
import java.io.PrintWriter; 
import jakarta.servlet.ServletException; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse; 
    
public class HtmlGenTest extends HttpServlet{
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) 
    throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        out.println(HtmlGen.doctype());
        out.println("<head>");
        out.println(HtmlGen.title("HTML Generating test"));
        out.println(HtmlGen.css("""
            h1 {
                color: red;
            }
            h2 {
                color: lightblue;
            }
            """));
        out.println(HtmlGen.script("""
            function sayHello() {
                alert('Hello to you too!')
            }
            """));
        out.println("</head>");
        out.println("<body>");
        out.println(HtmlGen.h1("Welcome!"));
        out.println(HtmlGen.h2("Hi there!"));
        out.println(HtmlGen.h3("You should say hello."));
        out.println("<button type=\"button\" onclick=\"sayHello()\">Click this say hello!</button>");
        out.println("</body>");
        out.println("</html>");
    }

}
