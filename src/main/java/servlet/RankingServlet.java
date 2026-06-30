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

	private static final String PARAMETER_RANKING_TYPE = "type";

	private static final String ATTRIBUTE_RANKING_TYPE = "type";
	private static final String ATTRIBUTE_RANKING_LIST = "rankingList";

	private static final String RANKING_PAGE_PATH = "/WEB-INF/ranking.jsp";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RankingType rankingType = resolveRankingType(request);
		RankingDAO rankingDAO = new RankingDAO();
		List<Ranking> rankingList = findRankingList(rankingDAO, rankingType);

		setRankingAttributes(request, rankingType, rankingList);
		forwardToRankingPage(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}

	private RankingType resolveRankingType(HttpServletRequest request) {

		String requestedRankingType = request.getParameter(
				PARAMETER_RANKING_TYPE);

		return RankingType.fromRequestValue(requestedRankingType);
	}

	private List<Ranking> findRankingList(
			RankingDAO rankingDAO,
			RankingType rankingType) {

		switch (rankingType) {
		case MONTHLY:
			return rankingDAO.findMonthlyRanking();

		case WEEKLY:
			return rankingDAO.findWeeklyRanking();

		case TOTAL:
		default:
			return rankingDAO.findTotalRanking();
		}
	}

	private void setRankingAttributes(
			HttpServletRequest request,
			RankingType rankingType,
			List<Ranking> rankingList) {

		request.setAttribute(
				ATTRIBUTE_RANKING_TYPE,
				rankingType.getRequestValue());

		request.setAttribute(
				ATTRIBUTE_RANKING_LIST,
				rankingList);
	}

	private void forwardToRankingPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				RANKING_PAGE_PATH);

		dispatcher.forward(request, response);
	}

	private enum RankingType {

		TOTAL("total"), MONTHLY("monthly"), WEEKLY("weekly");

		private final String requestValue;

		RankingType(String requestValue) {
			this.requestValue = requestValue;
		}

		private String getRequestValue() {
			return requestValue;
		}

		private static RankingType fromRequestValue(
				String requestedRankingType) {

			if (requestedRankingType == null
					|| requestedRankingType.isBlank()) {

				return TOTAL;
			}

			for (RankingType rankingType : values()) {

				if (rankingType.requestValue.equals(
						requestedRankingType)) {

					return rankingType;
				}
			}

			return TOTAL;
		}
	}
}