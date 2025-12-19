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


@WebServlet("/paymentDelete")
public class PaymentDeleteServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String UN = "root";
    final String PW = "abhijithmysql";

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getParameter("payment_id");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, UN, PW);

            PreparedStatement ps = con.prepareStatement("DELETE FROM payment_details WHERE payment_id=?");
            ps.setInt(1, Integer.parseInt(id));
            ps.executeUpdate();

            con.close();
            resp.sendRedirect("paymentForm");

        } catch (Exception e) {
            resp.getWriter().println("Error: " + e.getMessage());
        }
    }
}
