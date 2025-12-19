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

@WebServlet("/staffCarWashEdit")
public class StaffCarWashEditServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "abhijithmysql";

	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;

	public void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws IOException, ServletException {

		int cid = Integer.parseInt(request.getParameter("cid"));
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USER, PASSWORD);

			pst = con.prepareStatement("SELECT * FROM car_wash_details WHERE car_wash_id=?");
			pst.setInt(1, cid);
			rs = pst.executeQuery();

			out.println("<html><body>");
			out.println("<h2>Edit Car Wash Details</h2>");

			if (rs.next()) {

				out.println("<form method='post' action='staffCarWashUpdate'>");
				out.println("<input type='hidden' name='car_wash_id' value='" + rs.getInt("car_wash_id") + "'/>");

				out.println("Vehicle No: <input type='text' name='vehicle_no' value='" + rs.getString("vehicle_no") + "' required/><br><br>");
				out.println("Wash Date: <input type='date' name='wash_date' value='" + rs.getString("wash_date") + "' required/><br><br>");
				out.println("Status: <input type='text' name='status' value='" + rs.getString("status") + "' required/><br><br>");

				out.println("<input type='submit' value='Update'/>");
				out.println("</form>");
			}

			out.println("</body></html>");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
