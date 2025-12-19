package com.carwash;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/updateBasicSalary")
public class UpdateBasicSalaryServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {

        int salaryId = Integer.parseInt(req.getParameter("salary_id"));
        String basic = req.getParameter("basic_salary");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement pst = con.prepareStatement("UPDATE staff_salary_details SET basic_salary=? WHERE salary_id=?");
            pst.setString(1, basic);
            pst.setInt(2, salaryId);

            pst.executeUpdate();

            resp.sendRedirect("staffSalary");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
