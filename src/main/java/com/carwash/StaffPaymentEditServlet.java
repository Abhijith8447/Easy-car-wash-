package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/staffPaymentEdit")
public class StaffPaymentEditServlet extends HttpServlet {

    
	private static final long serialVersionUID = 1L;
	final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String UN = "root";
    final String PW = "abhijithmysql";

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String id = req.getParameter("payment_id");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, UN, PW);

            PreparedStatement ps = con.prepareStatement("SELECT * FROM payment_details WHERE payment_id=?");
            ps.setInt(1, Integer.parseInt(id));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<h2>Edit Payment</h2>");
                out.println("<form action='staffPaymentUpdate' method='post'>");

                // hidden payment id
                out.println("<input type='hidden' name='payment_id' value='" + rs.getInt("payment_id") + "'>");

                // car wash id
                out.println("Car Wash ID: <input type='text' name='car_wash_id' value='" +
                        rs.getInt("car_wash_id") + "' readonly><br><br>");

                // amount
                out.println("Amount: <input type='text' name='amount' value='" +
                        rs.getBigDecimal("amount") + "'><br><br>");

                // payment mode
                out.println("Payment Mode: <input type='text' name='payment_mode' value='" +
                        rs.getString("payment_mode") + "'><br><br>");

                // payment status
                out.println("Payment Status: <input type='text' name='payment_status' value='" +
                        rs.getString("payment_status") + "'><br><br>");

                out.println("<button type='submit'>Update</button>");
                out.println("</form>");
            }

            con.close();

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
