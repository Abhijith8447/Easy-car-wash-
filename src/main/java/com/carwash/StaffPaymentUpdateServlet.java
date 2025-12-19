package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/staffPaymentUpdate")
public class StaffPaymentUpdateServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String UN = "root";
    final String PW = "abhijithmysql";

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            // Read values
            int payment_id = Integer.parseInt(req.getParameter("payment_id"));
            int car_wash_id = Integer.parseInt(req.getParameter("car_wash_id"));
            String amount = req.getParameter("amount");
            String payment_mode = req.getParameter("payment_mode");
            String payment_status = req.getParameter("payment_status");

            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, UN, PW);

            // UPDATE QUERY
            PreparedStatement ps = con.prepareStatement(
                "UPDATE payment_details SET car_wash_id=?, amount=?, payment_mode=?, payment_status=? WHERE payment_id=?"
            );

            ps.setInt(1, car_wash_id);
            ps.setBigDecimal(2, new java.math.BigDecimal(amount));
            ps.setString(3, payment_mode);
            ps.setString(4, payment_status);
            ps.setInt(5, payment_id);

            int updated = ps.executeUpdate();

            con.close();

            if (updated > 0) {
                // correct redirect
                resp.sendRedirect("staffPaymentForm");
            } else {
                out.println("Update failed!");
            }

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

