package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.RankingDAO;
import model.Ranking;

@WebServlet("/RankingServlet")
public class RankingServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RankingDAO dao = new RankingDAO();

		String type = request.getParameter(
				"type");

		if (type == null
				|| type.isBlank()) {

			type = "total";
		}

		List<Ranking> rankingList;

		switch (type) {

		case "monthly":

			rankingList = dao.findMonthlyRanking();

			break;

		case "weekly":

			rankingList = dao.findWeeklyRanking();

			break;

		default:

			rankingList = dao.findTotalRanking();

			type = "total";

			break;
		}

		request.setAttribute(
				"type",
				type);

		request.setAttribute(
				"rankingList",
				rankingList);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/ranking.jsp");

		dispatcher.forward(
				request,
				response);
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(
				request,
				response);
	}
}