package com.shruthi.ServletEx;



import java.io.IOException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet {
	
	
	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException
	{
		System.out.println("In Service");
		res.getWriter().println("Hello Shruthi it's your first program");
	}

}
