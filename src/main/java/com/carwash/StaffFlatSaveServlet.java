package com.carwash;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/staffFlatSave")
public class StaffFlatSaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    Connection con = null;
    PreparedStatement pst = null;

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            String flatName = request.getParameter("flat_name");
            String flatAddress = request.getParameter("flat_address");

            
            pst = con.prepareStatement("insert into flat_details(flat_name, flat_address) values(?, ?)");
            pst.setString(1, flatName);
            pst.setString(2, flatAddress);

            int flag = pst.executeUpdate();

            if (flag > 0)
                response.sendRedirect("staffFlat");
            else
                response.sendRedirect("staff");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

