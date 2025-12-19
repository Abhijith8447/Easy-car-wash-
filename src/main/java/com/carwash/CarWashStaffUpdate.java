package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/workStaffUpdate")
public class CarWashStaffUpdate extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    public void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        int id = Integer.parseInt(req.getParameter("id"));
        int carWashId = Integer.parseInt(req.getParameter("car_wash_id"));
        int staffId = Integer.parseInt(req.getParameter("staff_id"));
        String staffName = req.getParameter("staff_name");

        Connection con = null;
        PreparedStatement pst = null;

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            pst = con.prepareStatement(
                "UPDATE car_wash_staff SET car_wash_id=?, staff_id=?, staff_name=? WHERE car_wash_staff_id=?"
            );

            pst.setInt(1, carWashId);
            pst.setInt(2, staffId);
            pst.setString(3, staffName);
            pst.setInt(4, id);

            int n = pst.executeUpdate();

            if (n > 0) {
                resp.sendRedirect("carWashStaff");
            } else {
                out.println("Update Failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (pst != null) pst.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    }
}
