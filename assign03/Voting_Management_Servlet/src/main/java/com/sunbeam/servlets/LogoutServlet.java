package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processResult(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processResult(req, resp);
	}
	
	
	protected void processResult(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String userName = "";
		Cookie[] cookie = req.getCookies();
		
		if (cookie != null) {
			for (Cookie c : cookie) {
				if (c.getName().equals("uname")) {
					userName = c.getValue();
				}
			}
		}
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Logout</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2>Thank You!</h2>");
		out.println("Thank You !!"  + userName + "<hr/>"); 
		
		Cookie cookie2 = new Cookie("uname", "");
		cookie2.setMaxAge(0);
		resp.addCookie(cookie2);
		
		
		HttpSession session = req.getSession();
		session.invalidate();
		
		out.println("<a href='index.html'>Login Again</a>");
		out.println("</body>");
		out.println("</html>");

	}
	

}
