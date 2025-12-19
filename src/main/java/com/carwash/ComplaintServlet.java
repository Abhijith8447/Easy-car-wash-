package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/complaint")
public class ComplaintServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASS = "abhijithmysql"; 

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Add Complaint</h2>");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASS);

           
            String query = "SELECT car_wash_id, vehicle_no FROM car_wash_details";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            out.println("<form method='post' action='complaintSave'>");

            out.println("<label>Car Wash:</label>");
            out.println("<select name='car_wash_id' required>");
            out.println("<option value=''>--Select--</option>");
            while (rs.next()) {
                out.println("<option value='" + rs.getInt("car_wash_id") + "'>" 
                            + rs.getInt("car_wash_id") + " - " + rs.getString("vehicle_no") 
                            + "</option>");
            }
            out.println("</select><br><br>");

            
            out.println("<label>Complaint:</label><br>");
            out.println("<textarea name='complaint' rows='5' cols='50' placeholder='Enter your complaint here...' required></textarea><br><br>");

            
            out.println("<label>Resolved:</label>");
            out.println("<select name='resolved'>");
            out.println("<option value='no' selected>No</option>");
            out.println("<option value='yes'>Yes</option>");
            out.println("</select><br><br>");

            out.println("<input type='submit' value='Save Complaint' />");
            out.println("</form><br><br>");

            
            out.println("<h2>Complaint List</h2>");
            out.println("<table border='1' cellpadding='8'>");
            out.println("<tr>"
                    + "<th>ID</th>"
                    + "<th>Car Wash ID</th>"
                    + "<th>Complaint</th>"
                    + "<th>Resolved</th>"
                    + "<th>Action</th>"
                    + "</tr>");

            String viewQ = "SELECT * FROM complaint_details";
            PreparedStatement psView = con.prepareStatement(viewQ);
            ResultSet rsView = psView.executeQuery();

            while (rsView.next()) {
                out.println("<tr>"
                        + "<td>" + rsView.getInt("complaint_id") + "</td>"
                        + "<td>" + rsView.getInt("car_wash_id") + "</td>"
                        + "<td>" + rsView.getString("complaint") + "</td>"
                        + "<td>" + rsView.getString("resolved") + "</td>"
                        + "<td><a href='complaintEdit?id=" 
                            + rsView.getInt("complaint_id") + "'>Edit</a></td>"
                        + "</tr>");
            }

            out.println("</table>");
            con.close();

        } catch (Exception e) {
            out.println("<p style='color:red'>Error: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
    }
}
