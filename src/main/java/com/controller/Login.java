package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.Userdao;
import com.model.User;

@WebServlet("/login")
public class Login  extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	 String username = req.getParameter("username");
	 String password = req.getParameter("password");
	 
	Userdao dao = new Userdao();
	
	
	User user = dao.getUserByusernamepass(username, password);
	
	if(user != null) {
		resp.sendRedirect("Homepage.jsp");
	}
	else {
		resp.sendRedirect("Error.jsp");
	}
	 
	}
}
