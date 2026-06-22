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

import dao.MonsterboxDAO;
import dao.PlayerDAO;
import model.KozinMonster;
import model.MonsterSearchCondition;
import model.PageInfo;
import model.Player;
import util.PaginationUtil;

@WebServlet("/BattleMonsterSelectServlet")
public class BattleMonsterSelectServlet extends HttpServlet {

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

		String enemyPlayerIdParam = request.getParameter(
				"enemyPlayerId");

		if (enemyPlayerIdParam == null
				|| enemyPlayerIdParam.isEmpty()) {

			response.sendRedirect(
					request.getContextPath()
							+ "/BattlePlayerServlet");

			return;
		}

		int enemyPlayerId = Integer.parseInt(
				enemyPlayerIdParam);

		PlayerDAO playerDao = new PlayerDAO();

		Player enemyPlayer = playerDao.findById(
				enemyPlayerId);

		if (enemyPlayer == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/BattlePlayerServlet");

			return;
		}

		MonsterSearchCondition condition = new MonsterSearchCondition(
				request);

		int page = PaginationUtil.getPage(
				request);

		int limit = 12;

		MonsterboxDAO monsterDao = new MonsterboxDAO();

		List<KozinMonster> monsterList = monsterDao.findMonsterListPaging(
				enemyPlayerId,
				condition.getMonsterName(),
				condition.getSort(),
				condition.getElement(),
				condition.getRank(),
				condition.getGender(),
				null,
				page,
				limit);

		int totalCount = monsterDao.getMonsterListCount(
				enemyPlayerId,
				condition.getMonsterName(),
				condition.getElement(),
				condition.getRank(),
				condition.getGender(),
				null);

		PageInfo pageInfo = new PageInfo(
				page,
				limit,
				totalCount);

		session.setAttribute(
				"enemyPlayerId",
				enemyPlayerId);

		request.setAttribute(
				"enemyPlayer",
				enemyPlayer);

		request.setAttribute(
				"enemyPlayerId",
				enemyPlayerId);

		request.setAttribute(
				"monsterList",
				monsterList);

		request.setAttribute(
				"currentPage",
				pageInfo.getPage());

		request.setAttribute(
				"hasNextPage",
				pageInfo.isHasNextPage());

		request.setAttribute(
				"totalCount",
				pageInfo.getTotalCount());
		
		request.setAttribute(
				"maxPage",
				pageInfo.getMaxPage());

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/battleMonsterSelect.jsp");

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
