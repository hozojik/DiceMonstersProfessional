package servlet;

import java.io.IOException;
import java.net.URLEncoder;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.MonsterboxDAO;
import model.KozinMonster;

@WebServlet("/EvolutionConfirmServlet")
public class EvolutionConfirmServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		Integer playerId = (Integer) session.getAttribute(
				"playerId");

		if (playerId == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/login.jsp");

			return;
		}

		int monsterBoxId = Integer.parseInt(
				request.getParameter(
						"monsterBoxId"));

		MonsterboxDAO monsterDao = new MonsterboxDAO();

		KozinMonster monster = monsterDao.findTrainingMonster(
				monsterBoxId,
				playerId);

		if (monster == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterListServlet");

			return;
		}

		if (monster.getRank() >= 4) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterEvolutionServlet?monsterBoxId="
							+ monsterBoxId);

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
		}

		ItemBoxDAO itemDao = new ItemBoxDAO();

		int evolutionStoneCount = itemDao.getQuantity(
				playerId,
				4);

		if (monster.getLevel() < requiredLevel) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterEvolutionServlet?monsterBoxId="
							+ monsterBoxId
							+ "&errorMsg="
							+ URLEncoder.encode(
									"レベルが不足しています",
									"UTF-8"));

			return;
		}

		if (evolutionStoneCount < requiredItemCount) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterEvolutionServlet?monsterBoxId="
							+ monsterBoxId
							+ "&errorMsg="
							+ URLEncoder.encode(
									"進化石が不足しています",
									"UTF-8"));

			return;
		}

		request.setAttribute(
				"monster",
				monster);

		request.setAttribute(
				"nextRank",
				monster.getRank() + 1);

		request.setAttribute(
				"evolutionStoneCount",
				evolutionStoneCount);

		request.setAttribute(
				"requiredItemCount",
				requiredItemCount);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/evolutionConfirm.jsp");

		dispatcher.forward(
				request,
				response);
	}

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doPost(
				request,
				response);
	}
}