package com.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.Userdao;
import com.model.User;


@WebServlet("/register")
public class Register extends HttpServlet {
   @Override
  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	 String username = req.getParameter("username");
	 String password = req.getParameter("password");
	 
	 User user = new User();
	 user.setUsername(username);
	 user.setPassword(password);
	
	 Userdao dao = new Userdao();
	 dao.saveUser(user);
	 
	 resp.sendRedirect("Homepage.jsp");
   }
}
