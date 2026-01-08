package com.controller;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Servlet2 extends HttpServlet {


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletConfig servletConfig = getServletConfig();
		String value = servletConfig.getInitParameter("url");
		System.out.println(value);
		
		
		ServletContext servletContext = getServletContext();
		String value1 = servletContext.getInitParameter("key");
		System.out.println(value1);
		
		// fetching dynamically allocated context value
		// String value2 = (String) servletContext.getAttribute("username");
		
		response.sendRedirect("index.html");
		
	}

}
