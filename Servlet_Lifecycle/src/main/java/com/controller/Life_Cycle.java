package com.controller;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



public class Life_Cycle extends HttpServlet {
	static {
		System.out.println("SERVLET LOADING");
	}
       
    
    public Life_Cycle() {
    	System.out.println("SERVLET INSTANTIATION");
    }

	
	public void init(ServletConfig config) throws ServletException {
		System.out.println("SERVLET ALLOCATION");
	}


	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("SERVICE");
	}
	
	
	public void destroy() {
		System.out.println("SERVLET DE-ALLOCATION");
	}


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

}
