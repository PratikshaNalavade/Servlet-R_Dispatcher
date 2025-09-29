package com.rdispatcher;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class R_DispatcherEx extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String uname =req.getParameter("username");
		String pass =req.getParameter("password");
		
		PrintWriter out=resp.getWriter();
		if(uname.equals("pratu@gmail.com") && pass.equals("Pratu@123"))
		{
			out.println("<h1>"+"Successfully login"+"</h1>");
			
			RequestDispatcher rd= req.getRequestDispatcher("Profile.jsp");
			//rd.forward(req, resp); //it runs only redirect 
			
			rd.include(req, resp);
		}
		else
		{
			out.println("<h1>"+"invalid user"+"</h1>");
			
			RequestDispatcher rd= req.getRequestDispatcher("register.html");
			//rd.forward(req, resp);//

			rd.include(req, resp); //it runs both out.println and redirect to the page
		}
	}

}
