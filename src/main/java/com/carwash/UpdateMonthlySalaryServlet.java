package com.carwash;

import java.io.IOException;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/updateMonthlySalary")
public class UpdateMonthlySalaryServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {

        int id = Integer.parseInt(req.getParameter("mid"));
        String month = req.getParameter("salary_month");
        String salary = req.getParameter("salary");

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement pst = con.prepareStatement(
                    "UPDATE staff_monthly_salary_details SET salary_month=?, salary=? WHERE monthly_salary_id=?");

            pst.setString(1, month);
            pst.setString(2, salary);
            pst.setInt(3, id);

            pst.executeUpdate();

            resp.sendRedirect("staffSalary");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
