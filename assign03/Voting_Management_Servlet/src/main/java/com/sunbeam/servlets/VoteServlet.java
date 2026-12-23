package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import com.sunbeam.Dao.CandidateDao;
import com.sunbeam.Dao.CandidateDaoImpl;
import com.sunbeam.Dao.UserDao;
import com.sunbeam.Dao.UserDaoImpl;
import com.sunbeam.pojos.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/vote")
public class VoteServlet extends HttpServlet {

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
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		HttpSession session = req.getSession();
		User user = (User) session.getAttribute("user");

		if (user.isStatus()) {
			out.println("<html>");
			out.println("<head>");
			out.println("<title>Vote Page</title>");
			out.println("</head>");
			out.println("<body>");
			out.println("<h2>Already Voted..</h2>");
			out.println("<h3>Duplicte vote are not allowed..!!</h3>");
			out.println("<a href='logout'>LogOut</a>");
			out.println("</body>");
			out.println("</html>");
			return;
		}

		user.setStatus(true);

		try (UserDao userDao = new UserDaoImpl()) {
			userDao.updateUser(user);

		} catch (Exception e) {
			e.printStackTrace();
		}

		int candidateId = Integer.parseInt(req.getParameter("candidate"));

		try (CandidateDao candidateDao = new CandidateDaoImpl()) {
			int count = candidateDao.incrementVote(candidateId);
			System.out.println("Candidate voted incremented : " + count);

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		 out.println("<html>");
         out.println("<head>");
         out.println("<title>Vote</title>");
         out.println("</head>");  
         out.println("<body>");
		 out.println("<h2>Congratulations!</h2>");
		 out.println("Your vote registered successfully.<br/><br/>\n");
		 out.println("<a href='logout'>Sign Out</a>");
		 out.println("</body>");
		 out.println("</html>");

	}

}
