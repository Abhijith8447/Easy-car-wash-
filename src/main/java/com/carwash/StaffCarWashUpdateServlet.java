package com.carwash;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/staffCarWashUpdate")
public class StaffCarWashUpdateServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "abhijithmysql";

	Connection con = null;
	PreparedStatement pst = null;

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {

		int id = Integer.parseInt(request.getParameter("car_wash_id"));
		String vno = request.getParameter("vehicle_no");
		String date = request.getParameter("wash_date");
		String status = request.getParameter("status");

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USER, PASSWORD);

			pst = con.prepareStatement(
					"UPDATE car_wash_details SET vehicle_no=?, wash_date=?, status=? WHERE car_wash_id=?");
			pst.setString(1, vno);
			pst.setString(2, date);
			pst.setString(3, status);
			pst.setInt(4, id);

			int flag = pst.executeUpdate();

			if (flag > 0) {
				response.sendRedirect("staffCarWashAdd");
			} else {
				out.println("Update Failed");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
