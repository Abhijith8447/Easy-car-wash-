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

@WebServlet("/staffCarWashSave")
public class StaffCarWashSaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    Connection con = null;
    PreparedStatement pst = null;

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String vehicle_id = request.getParameter("vehicle_no");
        String wash_date = request.getParameter("wash_date");
        String status = request.getParameter("status");

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            pst = con.prepareStatement(
                "INSERT INTO car_wash_details(vehicle_no, wash_date, status) VALUES(?,?,?)"
            );

            pst.setString(1, vehicle_id);
            pst.setString(2, wash_date);
            pst.setString(3, status);

            pst.executeUpdate();

            
            response.sendRedirect("staffCarWashAdd");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        } finally {
            try {
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }
}
