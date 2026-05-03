package org.example.loginpage;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/welcomeServlet")
public class LoginFilter implements Filter{
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        System.out.println("Filter...");

        HttpSession session = req.getSession();
        Customer customer = (Customer) req.getAttribute("loggedCustomer");
        if (customer == null) {
            res.sendRedirect("ErrorLogin.html");
        }
        else {
            chain.doFilter(request , response);
        }
    }
}
