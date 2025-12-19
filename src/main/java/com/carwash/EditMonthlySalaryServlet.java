package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/editMonthlySalary")
public class EditMonthlySalaryServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {

        int id = Integer.parseInt(req.getParameter("mid"));

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement pst = con.prepareStatement(
                    "SELECT m.monthly_salary_id, d.full_name, m.salary_month, m.salary FROM staff_monthly_salary_details m JOIN staff d ON m.staff_id=d.staff_id WHERE m.monthly_salary_id=?");

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            out.println("<html><body><center>");
            out.println("<h2>Edit Monthly Salary</h2>");

            if (rs.next()) {
                out.println("<form method='post' action='updateMonthlySalary'>");

                out.println("<input type='hidden' name='mid' value='" + id + "'/>");

                out.println("Staff: <input type='text' value='" + rs.getString(2) + "' readonly><br><br>");
                out.println("Month: <input type='date' name='salary_month' value='" + rs.getString(3) + "' required><br><br>");
                out.println("Salary: <input type='text' name='salary' value='" + rs.getFloat(4) + "' required><br><br>");

                out.println("<input type='submit' value='UPDATE'>");
                out.println("</form>");
            }

            out.println("</center></body></html>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

