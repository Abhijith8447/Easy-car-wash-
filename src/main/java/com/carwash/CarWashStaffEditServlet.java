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

@WebServlet("/workStaffEdit")
public class CarWashStaffEditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    public void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        int id = Integer.parseInt(req.getParameter("wid"));

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            pst = con.prepareStatement("SELECT * FROM car_wash_staff WHERE car_wash_staff_id = ?");
            pst.setInt(1, id);
            rs = pst.executeQuery();

            out.println("<html><body>");
            out.println("<h1>Edit Car Wash Staff </h1>");

            if (rs.next()) {

                out.println("<form method='post' action='workStaffUpdate'>");
                out.println("<input type='hidden' name='id' value='" + id + "'/>");

                out.println("Car Wash ID: <input type='text' name='car_wash_id' value='" +
                        rs.getInt("car_wash_id") + "' required/><br><br>");

                out.println("Staff ID: <input type='text' name='staff_id' value='" +
                        rs.getInt("staff_id") + "' required/><br><br>");

                out.println("Staff Name: <input type='text' name='staff_name' value='" +
                        rs.getString("staff_name") + "' required/><br><br>");

                out.println("<input type='submit' value='Update'/>");
                out.println("</form>");
            }

            out.println("</body></html>");

        } catch (Exception e) {
            e.printStackTrace();
        } 
    }
}
