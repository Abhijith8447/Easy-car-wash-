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

@WebServlet("/carWashStaff")
public class CarWashStaffServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    Connection con = null;
    PreparedStatement pstCarWashList = null;
    PreparedStatement pstStaffList = null;
    PreparedStatement pstStaffOnly = null;
    PreparedStatement pstList = null;
    ResultSet rsCarWash = null;
    ResultSet rsStaff = null;
    ResultSet rsStaffOnly = null;
    ResultSet rsList = null;
    int i = 1;

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        try {

            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            
            pstCarWashList = con.prepareStatement("SELECT car_wash_id FROM car_wash_details");
            rsCarWash = pstCarWashList.executeQuery();

            
            pstStaffList = con.prepareStatement("SELECT staff_id, full_name FROM staff");
            rsStaff = pstStaffList.executeQuery();

            
            pstStaffOnly = con.prepareStatement("SELECT full_name FROM staff");
            rsStaffOnly = pstStaffOnly.executeQuery();

            
            pstList = con.prepareStatement("SELECT * FROM car_wash_staff");
            rsList = pstList.executeQuery();

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<html><body>");
            out.println("<h1>Car Wash Staff Assignment</h1><br>");

            out.println("<form name='carwashstaff' method='post' action='carWashStaffSave'>");

            
            out.println("Select Car Wash ID: <select name='car_wash_id' required>");
            out.println("<option value=''>-- Select --</option>");
            while (rsCarWash.next()) {
                out.println("<option value='" + rsCarWash.getInt("car_wash_id") + "'>"
                        + rsCarWash.getInt("car_wash_id") + "</option>");
            }
            out.println("</select><br><br>");

          
            out.println("Staff ID: <select name='staff_id' required>");
            out.println("<option value=''>-- Select Staff --</option>");
            while (rsStaff.next()) {
                out.println("<option value='" + rsStaff.getInt("staff_id") + "'>"
                        + rsStaff.getInt("staff_id") + " | " + rsStaff.getString("full_name") + "</option>");
            }
            out.println("</select><br><br>");

           
            out.println("Staff Name: <select name='staff_name' required>");
            out.println("<option value=''>-- Select Name --</option>");
            while (rsStaffOnly.next()) {
                out.println("<option value='" + rsStaffOnly.getString("full_name") + "'>"
                        + rsStaffOnly.getString("full_name") + "</option>");
            }
            out.println("</select><br><br>");

            out.println("<input type='submit' value='Save'/>");
            out.println("</form><br><br>");

            
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>SL NO</th>");
            out.println("<th>CAR WASH STAFF ID</th>");
            out.println("<th>CAR WASH ID</th>");
            out.println("<th>STAFF ID</th>");
            out.println("<th>STAFF NAME</th>");
            out.println("<th>ACTION</th>");
            out.println("<th>ACTION</th>");
            out.println("</tr>");

            while (rsList.next()) {
                out.println("<tr>");
                out.println("<td>" + i + "</td>");
                out.println("<td>" + rsList.getInt("car_wash_staff_id") + "</td>");
                out.println("<td>" + rsList.getInt("car_wash_id") + "</td>");
                out.println("<td>" + rsList.getInt("staff_id") + "</td>");
                out.println("<td>" + rsList.getString("staff_name") + "</td>");
                out.println("<td><a href='workStaffEdit?wid=" + rsList.getInt("car_wash_staff_id") + "'>Edit</a></td>");
                out.println("<td><a href='workStaffDelete?wid=" + rsList.getInt("car_wash_staff_id") + "'>Delete</a></td>");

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
                if (rsCarWash != null) rsCarWash.close();
                if (rsStaff != null) rsStaff.close();
                if (rsStaffOnly != null) rsStaffOnly.close();
                if (rsList != null) rsList.close();

                if (pstCarWashList != null) pstCarWashList.close();
                if (pstStaffList != null) pstStaffList.close();
                if (pstStaffOnly != null) pstStaffOnly.close();
                if (pstList != null) pstList.close();

                if (con != null) con.close();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
