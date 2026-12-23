package com.sunbeam.servlets;

import java.io.IOException;

import com.sunbeam.Dao.CandidateDao;
import com.sunbeam.Dao.CandidateDaoImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deletecandidate")
public class DeleteServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int candidateId = Integer.parseInt(req.getParameter("candid"));

		try (CandidateDao candidateDao = new CandidateDaoImpl()) {
			int count = candidateDao.deleteCandidateById(candidateId);
			String msg = "Candidated deleted : " + count;
			req.setAttribute("msg", msg);
			RequestDispatcher rd = req.getRequestDispatcher("results");
			rd.forward(req, resp);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
