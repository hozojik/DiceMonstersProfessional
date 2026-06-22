package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.Monster_actDAO;
import dao.MonsterboxDAO;
import model.Act;
import model.KozinMonster;

@WebServlet("/MonsterDiceEditServlet")
public class MonsterDiceEditServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int monsterBoxId = Integer.parseInt(
				request.getParameter("monsterBoxId"));

		int dicePosition = Integer.parseInt(
				request.getParameter("dicePosition"));

		int page = 1;
		int limit = 15;

		try {

			String pageParam = request.getParameter(
					"page");

			if (pageParam != null) {

				page = Integer.parseInt(
						pageParam);
			}

		} catch (NumberFormatException e) {

			page = 1;
		}

		MonsterboxDAO monsterDao = new MonsterboxDAO();

		KozinMonster monster = monsterDao.findBattleMonster(
				monsterBoxId);

		if (monster == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterListServlet");

			return;
		}

		Monster_actDAO actDao = new Monster_actDAO();

		List<Act> availableActList = actDao.findAvailableActsPaging(
				monster.getElementId(),
				monster.getLevel(),
				monster.getRank(),
				page,
				limit);

		int totalCount = actDao.getAvailableActsCount(
				monster.getElementId(),
				monster.getLevel(),
				monster.getRank());

		boolean hasNextPage = page * limit < totalCount;

		request.setAttribute(
				"monster",
				monster);

		request.setAttribute(
				"dicePosition",
				dicePosition);

		request.setAttribute(
				"availableActList",
				availableActList);

		request.setAttribute(
				"currentPage",
				page);

		request.setAttribute(
				"hasNextPage",
				hasNextPage);

		request.setAttribute(
				"totalCount",
				totalCount);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/monsterDiceEdit.jsp");

		dispatcher.forward(
				request,
				response);
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		int monsterBoxId = Integer.parseInt(
				request.getParameter("monsterBoxId"));

		int dicePosition = Integer.parseInt(
				request.getParameter("dicePosition"));

		int actId = Integer.parseInt(
				request.getParameter("actId"));

		Monster_actDAO actDao = new Monster_actDAO();

		if (!actDao.canChangeAct(
				monsterBoxId,
				dicePosition,
				actId)) {

			int page = 1;
			int limit = 15;

			try {

				String pageParam = request.getParameter(
						"page");

				if (pageParam != null) {

					page = Integer.parseInt(
							pageParam);
				}

			} catch (NumberFormatException e) {

				page = 1;
			}

			MonsterboxDAO monsterDao = new MonsterboxDAO();

			KozinMonster monster = monsterDao.findBattleMonster(
					monsterBoxId);

			List<Act> availableActList = actDao.findAvailableActsPaging(
					monster.getElementId(),
					monster.getLevel(),
					monster.getRank(),
					page,
					limit);

			int totalCount = actDao.getAvailableActsCount(
					monster.getElementId(),
					monster.getLevel(),
					monster.getRank());

			boolean hasNextPage = page * limit < totalCount;

			request.setAttribute(
					"monster",
					monster);

			request.setAttribute(
					"dicePosition",
					dicePosition);

			request.setAttribute(
					"availableActList",
					availableActList);

			request.setAttribute(
					"currentPage",
					page);

			request.setAttribute(
					"hasNextPage",
					hasNextPage);

			request.setAttribute(
					"totalCount",
					totalCount);

			request.setAttribute(
					"errorMessage",
					"攻撃タグと失敗タグは最低1つ必要です");

			RequestDispatcher dispatcher = request.getRequestDispatcher(
					"/WEB-INF/monsterDiceEdit.jsp");

			dispatcher.forward(
					request,
					response);

			return;
		}

		actDao.updateAct(
				monsterBoxId,
				dicePosition,
				actId);

		response.sendRedirect(
				request.getContextPath()
						+ "/MonsterDiceServlet?monsterBoxId="
						+ monsterBoxId);
	}

}
