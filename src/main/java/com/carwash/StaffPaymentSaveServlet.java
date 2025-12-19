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


@WebServlet("/staffPaymentSave")
public class StaffPaymentSaveServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String UN = "root";
    final String PW = "abhijithmysql";

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String carWashId = req.getParameter("car_wash_id");
        String amount = req.getParameter("amount");
        String paymentMode = req.getParameter("payment_mode");
        String paymentStatus = req.getParameter("payment_status");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, UN, PW);

            String sql = "INSERT INTO payment_details (car_wash_id, amount, payment_date, payment_mode, payment_status) "
                    + "VALUES (?, ?, CURDATE(), ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(carWashId));
            ps.setBigDecimal(2, new java.math.BigDecimal(amount));
            ps.setString(3, paymentMode);
            ps.setString(4, paymentStatus);

            ps.executeUpdate();

            con.close();

            resp.sendRedirect("staffPaymentForm");

        } catch (Exception e) {
            resp.getWriter().println("Error: " + e.getMessage());
        }
    }
}
