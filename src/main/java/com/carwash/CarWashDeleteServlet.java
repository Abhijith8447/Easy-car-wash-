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

@WebServlet("/carWashDelete")
public class CarWashDeleteServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "abhijithmysql";

	Connection con = null;
	PreparedStatement pst = null;

	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {

		int cid = Integer.parseInt(request.getParameter("cid"));
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL, USER, PASSWORD);

			pst = con.prepareStatement("DELETE FROM car_wash_details WHERE car_wash_id=?");
			pst.setInt(1, cid);

			int flag = pst.executeUpdate();

			if (flag > 0) {
				response.sendRedirect("carWashAdd");
			} else {
				out.println("Delete Failed");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
