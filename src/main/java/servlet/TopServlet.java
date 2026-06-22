package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.BattleDAO;
import dao.MonsterBookDAO;
import dao.MonsterboxDAO;
import model.Player;

@WebServlet("/TopServlet")
public class TopServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(
				false);

		if (session == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");

			return;
		}

		Player loginPlayer = (Player) session.getAttribute(
				"loginPlayer");

		if (loginPlayer == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");

			return;
		}

		Boolean newPlayer = (Boolean) session.getAttribute(
				"newPlayer");

		request.setAttribute(
				"newPlayer",
				newPlayer);

		int playerId = loginPlayer.getPlayerId();

		MonsterboxDAO monsterDao = new MonsterboxDAO();

		MonsterBookDAO bookDao = new MonsterBookDAO();

		BattleDAO battleDao = new BattleDAO();

		int monsterCount = monsterDao.findByPlayerId(
				playerId)
				.size();

		int discoveryCount = bookDao.getDiscoveryCount(
				playerId);

		int winCount = battleDao.getWinCount(
				playerId);

		request.setAttribute(
				"monsterCount",
				monsterCount);

		request.setAttribute(
				"discoveryCount",
				discoveryCount);

		request.setAttribute(
				"winCount",
				winCount);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/top.jsp");

		dispatcher.forward(
				request,
				response);
	}

}
