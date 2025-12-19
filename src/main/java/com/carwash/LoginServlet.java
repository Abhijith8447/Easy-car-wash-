package com.carwash;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userName = request.getParameter("username");
        String password = request.getParameter("password");

        String dbUser = null;
        String dbRole = null;

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement pst = con.prepareStatement(
                    "SELECT user_name, user_role FROM login WHERE user_name = ? AND user_password = ?"
            );

            pst.setString(1, userName);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                dbUser = rs.getString("user_name");
                dbRole = rs.getString("user_role");
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        
        if (dbUser == null || dbRole == null) {
            response.sendRedirect("index.html");  
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("user", dbUser);

        
        if (dbRole.equals("admin")) {
            response.sendRedirect("admin");
        } else if (dbRole.equals("staff")) {
            response.sendRedirect("staff");
        } else {
            response.sendRedirect("index.html");
        }
    }
}
