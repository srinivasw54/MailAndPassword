package com.mailPassword;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/NewRegistration")
public class NewRegistration extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	String name = req.getParameter("name");
	String mobile = req.getParameter("mobile");
	String mail = req.getParameter("mail");
	String password = req.getParameter("pass");
	
	String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
	String reg = "insert into details (NAME,MAIL,PASSWORD,MOBILE)values(?,?,?,?)";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps = connection.prepareStatement(reg);
		ps.setString(1, name);
		ps.setString(2, mail);
		ps.setString(3, password);
		ps.setString(4, mobile);
		int num = ps.executeUpdate();
		PrintWriter pw = resp.getWriter();
		if (num!=0) {
			//pw.println("Registration (Success)..........!");
			RequestDispatcher rd = req.getRequestDispatcher("MailPassword.html");
			rd.forward(req, resp);
		} else {
			pw.println("Not Registration........!");
			RequestDispatcher rd = req.getRequestDispatcher("New.html");
			rd.forward(req, resp);
		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}	
}
