package com.carwash;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/saveBasicSalary")
public class SaveBasicSalaryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int staffId = Integer.parseInt(request.getParameter("staff_id"));
        float basicSalary = Float.parseFloat(request.getParameter("basic_salary"));

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO staff_salary_details (staff_id, basic_salary) VALUES (?, ?)");

            pst.setInt(1, staffId);
            pst.setFloat(2, basicSalary);

            pst.executeUpdate();

            response.sendRedirect("staffSalary");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

