package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Set;

import com.sunbeam.Dao.UserDao;
import com.sunbeam.Dao.UserDaoImpl;
import com.sunbeam.pojos.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LogInServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	protected void processRequest(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		String email = req.getParameter("email");
		String password = req.getParameter("password");

		try (UserDao userDao = new UserDaoImpl()) {
			User user = userDao.findUserByEmail(email);

			if (user != null && user.getPassword().equals(password)) {
				System.out.println("LoginSucessful.");
				
				String userName = user.getFirstName() + user.getLastName();
				Cookie cookie = new Cookie("uname", userName);
//				cookie.setMaxAge(3600); 
				cookie.setMaxAge(3600); // temporary cookie
				resp.addCookie(cookie);
				
				HttpSession session = req.getSession();
				session.setAttribute("user", user);
				
				
				if (user.getRole().equals("voter")) {
					resp.sendRedirect("candlist");

				} else if(user.getRole().equals("admin")) {
					resp.sendRedirect("results");

				}
			} else {
				resp.setContentType("text/html");
				PrintWriter out = resp.getWriter();
				out.println("<html>");
				out.println("<head>");
				out.println("<title>Login</title>");
				out.println("</head>");
				out.println("<body>");
				out.println("<h2>Login Failed</h2>");
				out.println("<a href='index.html'>Login Again</a>");
				out.println("</body>");
				out.println("</html>");

			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
