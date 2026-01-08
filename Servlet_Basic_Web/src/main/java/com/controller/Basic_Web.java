package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Basic_Web extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fullname = request.getParameter("fullname");
		String password = request.getParameter("password");
		
		System.out.println(fullname + " "+password);
		
		PrintWriter writer = response.getWriter();
		writer.print("<h1>Login Successful</h1>");  // Tight Coupling
		
		// response.sendRedirect("home.html");
	}
	
}
