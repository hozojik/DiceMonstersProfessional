package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.MonsterBookDAO;
import dao.MonsterboxDAO;
import model.KozinMonster;
import model.MonsterLevelUtil;

@WebServlet("/MonsterEvolutionServlet")
public class MonsterEvolutionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("playerId") == null) {
			response.sendRedirect(request.getContextPath() + "/login.jsp");
			return;
		}

		int playerId = (Integer) session.getAttribute("playerId");
		int monsterBoxId = Integer.parseInt(request.getParameter("monsterBoxId"));

		MonsterboxDAO dao = new MonsterboxDAO();

		KozinMonster monster = dao.findTrainingMonster(
				monsterBoxId,
				playerId);

		if (monster == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterListServlet");

			return;
		}

		/*
		 * ★4・★5は進化不可
		 */
		if (monster.getRank() >= 4) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterDetailServlet?monsterBoxId="
							+ monsterBoxId);

			return;
		}

		String errorMsg = (String) session.getAttribute(
				"errorMsg");

		if (errorMsg != null) {

			request.setAttribute(
					"errorMsg",
					errorMsg);

			session.removeAttribute(
					"errorMsg");
		}

		ItemBoxDAO itemDao = new ItemBoxDAO();

		int evolutionStoneCount = itemDao.getQuantity(
				playerId,
				1);

		int requiredItemCount = 0;

		switch (monster.getRank()) {
		case 1:
			requiredItemCount = 5;
			break;

		case 2:
			requiredItemCount = 10;
			break;

		case 3:
			requiredItemCount = 15;
			break;
		}

		request.setAttribute(
				"monster",
				monster);

		request.setAttribute(
				"evolutionStoneCount",
				evolutionStoneCount);

		request.setAttribute(
				"requiredItemCount",
				requiredItemCount);

		request.setAttribute(
				"nextRank",
				monster.getRank() + 1);

		request.getRequestDispatcher(
				"/WEB-INF/monsterEvolution.jsp")
				.forward(
						request,
						response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("playerId") == null) {
			response.sendRedirect(request.getContextPath() + "/login.jsp");
			return;
		}

		int playerId = (Integer) session.getAttribute("playerId");
		int monsterBoxId = Integer.parseInt(request.getParameter("monsterBoxId"));

		MonsterboxDAO monsterDao = new MonsterboxDAO();

		KozinMonster monster = monsterDao.findTrainingMonster(
				monsterBoxId,
				playerId);

		if (monster == null || monster.getRank() >= 4) {
			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterListServlet");
			return;
		}

		int requiredLevel = 0;
		int requiredItemCount = 0;

		switch (monster.getRank()) {
		case 1:
			requiredLevel = 20;
			requiredItemCount = 5;
			break;

		case 2:
			requiredLevel = 40;
			requiredItemCount = 10;
			break;

		case 3:
			requiredLevel = 60;
			requiredItemCount = 15;
			break;

		default:
			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterEvolutionServlet?monsterBoxId="
							+ monsterBoxId);
			return;
		}

		if (monster.getLevel() < requiredLevel) {

			session.setAttribute(
					"errorMsg",
					"レベルが不足しています");

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterEvolutionServlet?monsterBoxId="
							+ monsterBoxId);

			return;
		}

		ItemBoxDAO itemDao = new ItemBoxDAO();

		if (!itemDao.useItem(
				playerId,
				1,
				requiredItemCount)) {

			session.setAttribute(
					"errorMsg",
					"進化石が不足しています");

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterEvolutionServlet?monsterBoxId="
							+ monsterBoxId);

			return;
		}

		int nextRank = monster.getRank() + 1;

		int newMonsterId = monsterDao.findEvolutionMonsterId(
				monster.getElementId(),
				nextRank);

		if (newMonsterId == -1) {

			session.setAttribute(
					"errorMsg",
					"進化先が存在しません");

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterEvolutionServlet?monsterBoxId="
							+ monsterBoxId);

			return;
		}

		if (!monsterDao.evolveMonster(
				monsterBoxId,
				newMonsterId,
				MonsterLevelUtil.calcMaxExp(
						nextRank,
						1))) {

			session.setAttribute(
					"errorMsg",
					"進化に失敗しました");

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterEvolutionServlet?monsterBoxId="
							+ monsterBoxId);

			return;
		}

		new MonsterBookDAO().registerMonster(
				playerId,
				newMonsterId);

		response.sendRedirect(
				request.getContextPath()
						+ "/MonsterDetailServlet?monsterBoxId="
						+ monsterBoxId
						+ "&source=evolution");

	}
}