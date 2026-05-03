package org.example.loginpage;

import java.io.*;
import java.util.*;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.sql.*;

@WebServlet(name = "welcomeServlet" , value = "/welcomeServlet")
public class WelcomeServlet extends HttpServlet{
    protected void processRequest(HttpServletRequest request , HttpServletResponse response) throws IOException , ServletException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        Customer customer = (Customer) session.getAttribute("loggedCustomer");

        if (customer != null) {
            out.println("<h1>Welcome Back, " + customer.getName() + "</h1>");
            out.println("<p>Your ID is: " + customer.getId() + "</p>");
        }
        else{
            response.sendRedirect("ErrorLogin.html");
        }
    }
    protected void doGet(HttpServletRequest request , HttpServletResponse response) throws  IOException , ServletException{
        processRequest(request , response);
    }
    protected void doPost(HttpServletRequest request , HttpServletResponse response) throws IOException , ServletException{
        processRequest(request , response);
    }
}
