package seng2050.lab2;

import java.io.IOException; 
import java.io.PrintWriter; 
import jakarta.servlet.ServletException; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse; 

public class generateValidHTML extends HttpServlet {
    protected void doGet (HttpServletRequest req, HttpServletResponse resp) 
    throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        out.println("""
            <!DOCTYPE html>
            <html>
            <head>
            <title>Example HTML Page</title>
            <meta charset="UTF-8">
            </head>
            <body>
            <h1>Welcome</h1>
            <p>Welcome to my HTML page example. It is very cool. Why?</p>
            <ol>
                <li>Because I made it</li>
                <li>See above</li>
            </ol> 
            </body>
            </html>

        """);
    }
}

