package com.sunbeam.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.sunbeam.Dao.CandidateDao;
import com.sunbeam.Dao.CandidateDaoImpl;
import com.sunbeam.pojos.Candidate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editcandidate")
public class EditCandidateServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processResult(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processResult(req, resp);
	}

	protected void processResult(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


		int candidateId = Integer.parseInt(req.getParameter("candid"));

		try (CandidateDao candidateDao = new CandidateDaoImpl()) {
			Candidate candidate = candidateDao.findCandidateById(candidateId);
			
			resp.setContentType("text/html");
			PrintWriter out = resp.getWriter();
			
			out.println("<html>");
	         out.println("<head>");
	         out.println("<title>Edit Candidate</title>");
	         out.println("</head>");  
	         out.println("<body>");
			 out.println("<h2>Edit Candidate Details </h2>");
			 out.printf("Name : <input type='text' name='name' value='%s'> <br/><br/>\n", candidate.getName());
			 out.printf("Party-Name : <input type='text' name='party' value='%s'> <br/><br/>\n", candidate.getParty());
			 out.printf("Votes: <input type='number' name='votes' value='%d'> <br/><br/>\n", candidate.getVotes());
			 out.println("<a href='results'>Back</a>");
			 out.println("</body>");
			 out.println("</html>");
			

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
