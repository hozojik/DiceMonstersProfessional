package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.PlayerDAO;
import model.Player;

@WebServlet("/BattlePlayerServlet")
public class BattlePlayerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession(false);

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

		String playerName = request.getParameter("playerName");

		if (playerName == null) {
			playerName = "";
		}

		playerName = playerName.trim();

		int page = 1;
		int limit = 15;

		String pageStr = request.getParameter("page");

		if (pageStr != null) {
			try {
				page = Integer.parseInt(pageStr);
			} catch (NumberFormatException e) {
				page = 1;
			}
		}

		if (page < 1) {
			page = 1;
		}

		PlayerDAO playerDao = new PlayerDAO();

		int totalCount = playerDao.countBattlePlayers(
				loginPlayer.getPlayerId(),
				playerName);

		int totalPages = (int) Math.ceil(
				totalCount / (double) limit);

		if (totalPages < 1) {
			totalPages = 1;
		}

		if (page > totalPages) {
			page = totalPages;
		}

		List<Player> playerList = playerDao.findBattlePlayers(
				loginPlayer.getPlayerId(),
				playerName,
				page,
				limit);

		request.setAttribute(
				"playerList",
				playerList);

		request.setAttribute(
				"playerName",
				playerName);

		request.setAttribute(
				"page",
				page);

		request.setAttribute(
				"totalPages",
				totalPages);

		request.setAttribute(
				"totalCount",
				totalCount);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/battlePlayer.jsp");

		dispatcher.forward(
				request,
				response);
	}

	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(
				request,
				response);
	}
}