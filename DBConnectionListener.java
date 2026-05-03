package org.example.loginpage;

import javax.servlet.*;
import javax.servlet.annotation.WebListener;
import java.sql.*;

@WebListener
public class DBConnectionListener implements ServletContextListener{
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Server Starting... Opening DB Connection");
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:FREE", "system", "4596410");
            ServletContext context = sce.getServletContext();
            context.setAttribute("dbConnection", con);

            System.out.println("DB Connection stored in Context successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Server Shutting down... Closing DB Connection");
        try {
            ServletContext context = sce.getServletContext();
            Connection con = (Connection) context.getAttribute("dbConnection");
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("DB Connection closed successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
