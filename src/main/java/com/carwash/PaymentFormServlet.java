package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/paymentForm")
public class PaymentFormServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASS = "abhijithmysql";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Add Payment</h2>");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            out.println("<form action='paymentSave' method='post'>");

            
            out.println("Car Wash ID: <select name='car_wash_id'>");
            PreparedStatement ps = con.prepareStatement("SELECT car_wash_id, vehicle_no FROM car_wash_details");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                out.println("<option value='" + rs.getInt("car_wash_id") + "'>"
                        + rs.getInt("car_wash_id") + " - " + rs.getString("vehicle_no") + "</option>");
            }
            out.println("</select><br><br>");

            
            out.println("Amount: <input type='text' name='amount'><br><br>");

            
            out.println("Payment Date: <input type='date' name='payment_date'><br><br>");

            
            out.println("Payment Mode: <select name='payment_mode'>");
            out.println("<option value='cash'>Cash</option>");
            out.println("<option value='upi'>UPI</option>");
            out.println("<option value='card'>Card</option>");
            out.println("</select><br><br>");

            
            out.println("Payment Status: <select name='payment_status'>");
            out.println("<option value='paid'>Paid</option>");
            out.println("<option value='unpaid'>Unpaid</option>");
            out.println("</select><br><br>");

            out.println("<input type='submit' value='Save Payment'>");
            out.println("</form><br><hr>");

            // ---------------------- VIEW TABLE ---------------------
            out.println("<h2>Payment Records</h2>");
            out.println("<table border='1' cellpadding='8'>");
            out.println("<tr>"
                    + "<th>Payment ID</th>"
                    + "<th>Car Wash ID</th>"
                    + "<th>Amount</th>"
                    + "<th>Date</th>"
                    + "<th>Mode</th>"
                    + "<th>Status</th>"
                    + "<th>Edit</th>"
                    + "<th>Delete</th>"
                    + "</tr>");

            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM payment_details");
            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                out.println("<tr>"
                        + "<td>" + rs2.getInt("payment_id") + "</td>"
                        + "<td>" + rs2.getInt("car_wash_id") + "</td>"
                        + "<td>" + rs2.getDouble("amount") + "</td>"
                        + "<td>" + rs2.getString("payment_date") + "</td>"
                        + "<td>" + rs2.getString("payment_mode") + "</td>"
                        + "<td>" + rs2.getString("payment_status") + "</td>"
                        + "<td><a href='paymentEdit?payment_id=" + rs2.getInt("payment_id") + "'>Edit</a></td>"
                        + "<td><a href='paymentDelete?payment_id=" + rs2.getInt("payment_id") + "'>Delete</a></td>"
                        + "</tr>");
            }

            out.println("</table>");

            con.close();

        } catch (Exception e) {
            out.println("Error: " + e);
        }
    }
}
