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

@WebServlet("/carWashStaffSave")
public class CarWashStaffSave extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    Connection con = null;
    PreparedStatement pst = null;

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String carWashId = request.getParameter("car_wash_id");
        String staffId = request.getParameter("staff_id");
        String staffName = request.getParameter("staff_name");

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            pst = con.prepareStatement(
                    "INSERT INTO car_wash_staff (car_wash_id, staff_id, staff_name) VALUES (?, ?, ?)"
            );

            pst.setString(1, carWashId);
            pst.setString(2, staffId);
            pst.setString(3, staffName);

            pst.executeUpdate();

            response.sendRedirect("carWashStaff"); 
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
