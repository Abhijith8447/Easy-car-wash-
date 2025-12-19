package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/complaintEdit")
public class ComplaintEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASS = "abhijithmysql";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int complaint_id = Integer.parseInt(request.getParameter("id"));
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Edit Complaint</h2>");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String query = "SELECT * FROM complaint_details WHERE complaint_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, complaint_id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<form method='post' action='complaintUpdate'>");

                out.println("<input type='hidden' name='complaint_id' value='" + complaint_id + "' />");

               
                out.println("<label>Car Wash ID:</label>");
                out.println("<input type='text' name='car_wash_id' value='" 
                            + rs.getInt("car_wash_id") + "' readonly /><br><br>");

                
                out.println("<label>Complaint:</label><br>");
                out.println("<textarea name='complaint' rows='5' cols='50' required>" 
                            + rs.getString("complaint") + "</textarea><br><br>");

                
                out.println("<label>Resolved:</label>");
                out.println("<select name='resolved'>");
                out.println("<option value='no' " + ("no".equals(rs.getString("resolved")) ? "selected" : "") + ">No</option>");
                out.println("<option value='yes' " + ("yes".equals(rs.getString("resolved")) ? "selected" : "") + ">Yes</option>");
                out.println("</select><br><br>");

                out.println("<input type='submit' value='Update Complaint' />");
                out.println("</form>");
            } else {
                out.println("<p style='color:red'>Complaint not found!</p>");
            }

            con.close();
        } catch (Exception e) {
            out.println("<p style='color:red'>Error: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
    }
}
