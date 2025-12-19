package com.carwash;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/complaintSave")
public class ComplaintSaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASS = "abhijithmysql";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int car_wash_id = Integer.parseInt(request.getParameter("car_wash_id"));
        String complaint = request.getParameter("complaint");
        String resolved = request.getParameter("resolved");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            String insertSQL = "INSERT INTO complaint_details (car_wash_id, complaint, resolved) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertSQL);

            ps.setInt(1, car_wash_id);
            ps.setString(2, complaint);
            ps.setString(3, resolved);

            ps.executeUpdate();
            con.close();

           
            response.sendRedirect("complaint");

        } catch (Exception e) {
            response.getWriter().println("<p style='color:red'>Error: " + e.getMessage() + "</p>");
        }
    }
}
