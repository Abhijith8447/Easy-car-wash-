package com.carwash;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/complaintUpdate")
public class ComplaintUpdateServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASS = "abhijithmysql";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int complaint_id = Integer.parseInt(request.getParameter("complaint_id"));
        String complaint = request.getParameter("complaint");
        String resolved = request.getParameter("resolved");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String updateSQL = "UPDATE complaint_details SET complaint=?, resolved=? WHERE complaint_id=?";
            PreparedStatement ps = con.prepareStatement(updateSQL);

            ps.setString(1, complaint);
            ps.setString(2, resolved);
            ps.setInt(3, complaint_id);

            ps.executeUpdate();
            con.close();

            
            response.sendRedirect("complaint");

        } catch (Exception e) {
            response.getWriter().println("<p style='color:red'>Error: " + e.getMessage() + "</p>");
        }
    }
}
