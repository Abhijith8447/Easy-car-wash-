package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/carWashAdd")
public class CarWashDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    Connection con = null;
    PreparedStatement pst = null;
    PreparedStatement pstList = null;
    ResultSet rs = null;
    ResultSet rsList = null;
    int i = 1;

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            
            pstList = con.prepareStatement(
                "SELECT v.vehicle_no, v.vehicle_type, c.customer_name, c.flat_no, " +
                "f.flat_name, f.flat_address " +
                "FROM vehicle_details v " +
                "INNER JOIN customer_details c ON v.customer_id = c.customer_id " +
                "INNER JOIN flat_details f ON c.flat_id = f.flat_id"
            );
            rsList = pstList.executeQuery();

            
            pst = con.prepareStatement("SELECT * FROM car_wash_details");
            rs = pst.executeQuery();

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<html><body>");
            out.println("<h1>Car Wash Details</h1><br>");

            
            out.println("<form name='carwash' method='post' action='carWashSave'>");

            out.println("Select Vehicle: <select name='vehicle_no' required>");
            out.println("<option value=''>-- Select Vehicle --</option>");

            while (rsList.next()) {
                String vno = rsList.getString("vehicle_no");
                String vtype = rsList.getString("vehicle_type");
                String cname = rsList.getString("customer_name");
                String fno = rsList.getString("flat_no");
                String fname = rsList.getString("flat_name");
                String faddr = rsList.getString("flat_address");

                out.println("<option value='" + vno + "'>"
                        + vno + " | " + cname + " | " + vtype + " | Flat No: " + fno
                        + " | " + fname + " | " + faddr +
                        "</option>");
            }

            out.println("</select><br><br>");

            out.println("Wash Date: <input type='date' name='wash_date' required/><br><br>");
            out.println("Status: <input type='text' name='status' placeholder='pending/completed' required/><br><br>");

            out.println("<input type='submit' value='Save'/>");
            out.println("</form><br><br>");

            
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>SL NO</th>");
            out.println("<th>CAR WASH ID</th>");
            out.println("<th>VEHICLE NO</th>");
            out.println("<th>WASH DATE</th>");
            out.println("<th>STATUS</th>");
            out.println("<th>ACTION</th>");
            out.println("<th>ACTION</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + i + "</td>");
                out.println("<td>" + rs.getInt("car_wash_id") + "</td>");
                out.println("<td>" + rs.getString("vehicle_no") + "</td>");
                out.println("<td>" + rs.getString("wash_date") + "</td>");
                out.println("<td>" + rs.getString("status") + "</td>");
                out.println("<td><a href = 'carWashEdit?cid="+rs.getInt("car_wash_id")+"'>Edit</a></td>");
    			out.println("<td><a href = 'carWashDelete?cid="+rs.getInt("car_wash_id")+"'>Delete</a></td>");
                out.println("</tr>");
                i++;
            }

            out.println("</table>");
            out.println("</body></html>");

            out.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (rsList != null) rsList.close();
                if (pst != null) pst.close();
                if (pstList != null) pstList.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
