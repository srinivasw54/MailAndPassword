package com.mailPassword;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/MailPassword")
public class MailPassword extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String mail = req.getParameter("mail");
		String password = req.getParameter("pass");
		
		String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
		String mailCh = "select * from details where MAIL=?";
		String check = "select * from details where MAIL=? AND PASSWORD=?";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(mailCh);
			PreparedStatement ps1 = connection.prepareStatement(check);
			ps.setString(1, mail);
			ResultSet res = ps.executeQuery();
			PrintWriter pw = resp.getWriter();
			if (res.next()) {
				ps1.setString(1, mail);
				ps1.setString(2, password);
				ResultSet res1 = ps1.executeQuery();
				if (res1.next()) {
					pw.println("<h1 style=color:green;><center>LOG IN SUCCESS....</center></h1>");
				} else {
					pw.println("<h1 style=color:red;>Incorrect Password......?</h1>");
				}
			} else {
				pw.println("<h1 style=color:red;>Incorrect Mail Entered...?</h1>");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
