package com.carwash;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deleteMonthlySalary")
public class DeleteMonthlySalaryServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {

        int id = Integer.parseInt(req.getParameter("mid"));

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement pst = con.prepareStatement("DELETE FROM staff_monthly_salary_details WHERE monthly_salary_id=?");
            pst.setInt(1, id);
            pst.executeUpdate();

            resp.sendRedirect("staffSalary");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
