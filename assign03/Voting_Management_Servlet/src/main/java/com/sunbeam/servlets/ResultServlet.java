package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.sunbeam.Dao.CandidateDao;
import com.sunbeam.Dao.CandidateDaoImpl;
import com.sunbeam.pojos.Candidate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/results")
public class ResultServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processResult(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processResult(req, resp);
	}

	protected void processResult(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		List<Candidate> list = new ArrayList<>();

		try (CandidateDao candidateDao = new CandidateDaoImpl()) {
			list = candidateDao.findAllCandidates();
		} catch (Exception e) {
			e.printStackTrace();
		}

		for (Candidate candidate : list) {
			System.out.println(candidate);
		}

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.println("<h2>Result</h2>");
		out.println("<table border='1'>");
		out.println("<thead>");
		out.println("<tr>");
		out.println("<th>Id</th>");
		out.println("<th>Name</th>");
		out.println("<th>Party</th>");
		out.println("<th>Votes</th>");
		out.println("<th>Edit</th>");
		out.println("<th>Delete</th>");
		out.println("</tr>");
		out.println("</thead>");

		String userName = "";
		Cookie[] cookie = req.getCookies();

		if (cookie != null) {
			for (Cookie c : cookie) {
				if (c.getName().equals("uname")) {
					userName = c.getValue();
				}
			}
		} else {
			out.print("<h2>No user Found</h2>");
		}

		out.println("<h2>Hello, " + userName + "<hr/></h2>");
		out.println("<hr/>");

		for (Candidate cand : list) {
			out.println("<tr>");
			out.printf("<td>%d</td>\n", cand.getId());
			out.printf("<td>%s</td>\n", cand.getName());
			out.printf("<td>%s</td>\n", cand.getParty());
			out.printf("<td>%d</td>\n", cand.getVotes());
			out.println("<td>");
			out.printf("<a href='editcandidate?candid=%d'><img src='images/edit.png' alt='Edit' height='25px'></a>\n",cand.getId());
			out.println("</td>");
			out.println("<td>");
			out.printf("<a href='deletecandidate?candid=%d'><img src='images/delete.jpg' alt='Delete' height='25px'></a>\n",cand.getId());
			out.println("</td>");

			out.println("</tr>");
		}
		out.println("</table>");
		out.println("<br/>");
		out.println("<a href='announce.html'>Announcement</a>");
		out.println("<a href='logout'>Sign Out</a>");
		out.println("</body>");
		out.println("</html>");
	}

}
