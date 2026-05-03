package org.example.loginpage;

import java.io.*;
import java.util.*;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.sql.*;

@WebServlet(name = "loginServlet" , value = "/loginServlet")
public class LoginServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request , HttpServletResponse response) throws IOException , ServletException{
        response.setContentType("text/html;charset=UTF-8");

        //Logic
        //Load Data
        // 1. استقبال البيانات من صفحة الـ HTML
        String pass = request.getParameter("pas");
        String usrName = request.getParameter("usr");

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            // 2. الاتصال بقاعدة بيانات أوراكل
//            Class.forName("oracle.jdbc.OracleDriver");
//            Connection con = DriverManager.getConnection(
//                    "jdbc:oracle:thin:@localhost:1521:FREE", "system", "4596410");
            Connection con = (Connection) getServletContext().getAttribute("dbConnection");

            // 3. الاستعلام
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usrName);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // 4. عمل Object من كلاس Customer
                Customer customer = new Customer();

                // 5. سحب البيانات من الداتا بيز وتخزينها في الـ Object
                // لاحظ إننا سحبنا الـ id كـ Int، وسحبنا الـ username وحطيناه في الـ name
                customer.setId(rs.getInt("id"));
                customer.setName(rs.getString("username"));

                // 6. تخزين الـ Object ده في الـ Session علشان تقدر تستخدمه في أي صفحة تانية
                HttpSession session = request.getSession();
                session.setAttribute("loggedCustomer", customer);

                //Request Dispatcher
                RequestDispatcher v =  request.getRequestDispatcher("welcomeServlet");
                v.forward(request , response);
            } else {
                // لو البيانات غلط
                out.println("<h2 style='color:red'>Invalid Username or Password!</h2>");
            }

//            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    protected void doGet(HttpServletRequest request , HttpServletResponse response) throws  IOException , ServletException{
        processRequest(request , response);
    }
    protected void doPost(HttpServletRequest request , HttpServletResponse response) throws  IOException , ServletException{
            processRequest(request , response);
    }
}
