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
@WebServlet("/ForgotPassword")
public class ForgotPassword extends HttpServlet{
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String mail = req.getParameter("mail");
	String newpassword = req.getParameter("newpass");
	String confirmPassword = req.getParameter("cnpass");
	
	String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
	String update = "update details set password=? where mail=?";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connetion = DriverManager.getConnection(url);
		PreparedStatement ps = connetion.prepareStatement(update);
		ps.setString(2, mail);
		PrintWriter pw = resp.getWriter();
		if (newpassword.equals(confirmPassword)) {
			ps.setString(1, newpassword);
			int num = ps.executeUpdate();
			if (num!=0) {
				//System.out.println("Success");
				//pw.println("Updated");
				RequestDispatcher rd = req.getRequestDispatcher("MailPassword.html");
				rd.forward(req, resp);
			} else {
				//pw.println("Not Updated");
				RequestDispatcher rd = req.getRequestDispatcher("ForgotPassword.html");
				rd.include(req, resp);
			}
		} else {
			pw.println("Password Mismatch");
		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
