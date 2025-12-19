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
import javax.servlet.http.HttpSession;

@WebServlet("/staffSalary")
public class StaffSalaryServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
    final String DRIVER = "com.mysql.cj.jdbc.Driver";
    final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
    final String USER = "root";
    final String PASSWORD = "abhijithmysql";

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName(DRIVER);
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            
            HttpSession session = request.getSession(false);
			String name = (String) session.getAttribute("user");
			
			
			out.println("<h1>Welcome " + name + "</h1><br><br>");
			
			

            
            out.println("<h2><u>Staff Salary Details</u></h2>");

            // ----------- BASIC SALARY FORM--------------
            out.println("<h3>Add Basic Salary</h3>");
            out.println("<form method='post' action='saveBasicSalary'>");

            PreparedStatement pst = con.prepareStatement("SELECT staff_id, full_name FROM staff");
            ResultSet rs = pst.executeQuery();

            out.println("Select Staff: <select name='staff_id'>");
            while (rs.next()) {
                out.println("<option value='" + rs.getInt(1) + "'>" + rs.getString(2) + "</option>");
            }
            out.println("</select><br><br>");

            out.println("Basic Salary: <input type='text' name='basic_salary' required><br><br>");
            out.println("<input type='submit' value='SAVE'>");
            out.println("</form><hr>");

            // ----------- MONTHLY SALARY FORM -------------
            out.println("<h3>Add Monthly Salary</h3>");
            out.println("<form method='post' action='saveMonthlySalary'>");

            pst = con.prepareStatement("SELECT staff_id, full_name FROM staff");
            rs = pst.executeQuery();

            out.println("Select Staff: <select name='staff_id'>");
            while (rs.next()) {
                out.println("<option value='" + rs.getInt(1) + "'>" + rs.getString(2) + "</option>");
            }
            out.println("</select><br><br>");

            out.println("Salary Date: <input type='date' name='salary_month' required><br><br>");
            out.println("Salary Amount: <input type='text' name='salary' required><br><br>");
            out.println("<input type='submit' value='SAVE'>");
            out.println("</form><hr>");

            // ----------- TABLE 1 - BASIC SALARY --------------
            out.println("<h3>Basic Salary Details</h3>");
            out.println("<table border='4'>");
            out.println("<tr><th>ID</th><th>Staff</th><th>Basic Salary</th></tr>");

            pst = con.prepareStatement(
                    "SELECT s.salary_id, d.full_name, s.basic_salary FROM staff_salary_details s JOIN staff d ON s.staff_id = d.staff_id");
            rs = pst.executeQuery();

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt(1) + "</td>");
                out.println("<td>" + rs.getString(2) + "</td>");
                out.println("<td>" + rs.getFloat(3) + "</td>");
                out.println("<td><a href='editBasicSalary?sid=" + rs.getInt(1) + "'>Edit</a></td>");
                out.println("<td><a href='deleteBasicSalary?sid=" + rs.getInt(1) + "'>Delete</a></td>");

                out.println("</tr>");
            }
            out.println("</table><br><hr>");

            // ----------- TABLE 2 - MONTHLY SALARY --------------
            out.println("<h3>Monthly Salary Details</h3>");
            out.println("<table border='4'>");
            out.println("<tr><th>ID</th><th>Staff</th><th>Month</th><th>Salary</th><th>EDIT</th><th>DELETE</th></tr>");

            pst = con.prepareStatement(
                    "SELECT m.monthly_salary_id, d.full_name, m.salary_month, m.salary FROM staff_monthly_salary_details m JOIN staff d ON m.staff_id = d.staff_id");
            rs = pst.executeQuery();

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt(1) + "</td>");
                out.println("<td>" + rs.getString(2) + "</td>");
                out.println("<td>" + rs.getString(3) + "</td>");
                out.println("<td>" + rs.getFloat(4) + "</td>");
                out.println("<td><a href='editMonthlySalary?mid=" + rs.getInt(1) + "'>Edit</a></td>");
                out.println("<td><a href='deleteMonthlySalary?mid=" + rs.getInt(1) + "'>Delete</a></td>");

                out.println("</tr>");
            }
            out.println("</table>");

            out.println("</center></body></html>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}