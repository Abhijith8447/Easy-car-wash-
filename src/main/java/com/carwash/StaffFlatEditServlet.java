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
@WebServlet("/StaffFlatEdit")
public class StaffFlatEditServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	final String DRIVER = "com.mysql.cj.jdbc.Driver";
	final String URL = "jdbc:mysql://localhost:3306/car_wash_project";
	final String USER = "root";
	final String PASSWORD = "abhijithmysql";
   
	Connection con = null;
	PreparedStatement pst = null;
	ResultSet rs = null;
    public void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException {


		try {
		
			
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL,USER,PASSWORD);
			String id = request.getParameter("fid");
			int fid = Integer.parseInt(id);
			
			System.out.println(fid);
			pst = con.prepareStatement("select * from flat_details where flat_id = ?");
			pst.setInt(1, fid);
			rs = pst.executeQuery();
			
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			
			HttpSession session = request.getSession(false);
			String name = (String)session.getAttribute("user");
									
			out.println("<html><body>");			
		    
			out.println("<h1> Flat Details</h1><br>");
			out.println("<form name='flat' method='post' action='StaffFlatUpdate'>");
			while(rs.next()) {
			out.println("<input type='hidden' name='flat_id' value='" + rs.getString(1) + "' />");
		    out.println("Flat Name : <input type='text' name='flat_name' value='" + rs.getString(2) + "' /><br><br>\"");
		    out.println("Flat Address : <input type='text' name='flat_address' value='" + rs.getString(3) + "' /><br><br>");
			}
		    out.println("<input type='submit' value='Update'/>");
		    out.println("</form>");
		    out.println("</body></html>");
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
    }
}
