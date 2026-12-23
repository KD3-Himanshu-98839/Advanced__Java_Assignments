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
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/candlist")
public class CandidateListServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<Candidate> list = new ArrayList<>();
		try(CandidateDao candDao = new CandidateDaoImpl()) {
			list = candDao.findAllCandidates();
		} catch (Exception e) {
			e.printStackTrace();	// print exception on console
			throw new ServletException(e); 	// send exception to web container -- display on resp page
		}

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Candidate List</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h2>Candidates</h2>");
		out.println("<form method='post' action='vote'>");
		out.println("<table border='1' cellpadding='8' cellspacing='0'>");

		// Table Header
		out.println("<thead>");
		out.println("  <tr>");
		out.println("    <th>Select</th>");
		out.println("    <th>Candidate Name</th>");
		out.println("    <th>Party</th>");
		out.println("  </tr>");
		out.println("</thead>");

		// Table Body
		out.println("<tbody>");
		for (Candidate cand : list) {
		    out.printf(
		        "  <tr>" +
		        "    <td><input type='radio' name='candidate' value='%d' /></td>" +
		        "    <td>%s</td>" +
		        "    <td>%s</td>" +
		        "  </tr>\n",
		        cand.getId(), cand.getName(), cand.getParty()
		    );
		}
		out.println("</tbody>");

		out.println("</table>");
//		for (Candidate cand : list) {
//			// <input type='radio' name='candidate' value='candId'/> Candidate Name (Party) <br/>
//			out.printf("<input type='radio' name='candidate' value='%d'/> %s (%s) <br/>\n",
//					cand.getId(), cand.getName(), cand.getParty());
//		}
		out.println("<br/><input type='submit' value='vote'/>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
		



	}
}

