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
import model.KozinMonster;
import model.MonsterLevelUtil;
import model.MonsterSearchCondition;
import model.PageInfo;
import model.Player;
import util.PaginationUtil;

@WebServlet("/MonsterListServlet")
public class MonsterListServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(
				"UTF-8");

		response.setContentType(
				"text/html; charset=UTF-8");

		HttpSession session = request.getSession(
				false);

		if (session == null
				|| session.getAttribute(
						"loginPlayer") == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");

			return;
		}

		Player loginPlayer = (Player) session.getAttribute(
				"loginPlayer");

		MonsterSearchCondition condition = new MonsterSearchCondition(
				request);

		int page = PaginationUtil.getPage(
				request);

		int limit = 12;

		MonsterboxDAO dao = new MonsterboxDAO();

		List<KozinMonster> monsterList = dao.findMonsterListPaging(
				loginPlayer.getPlayerId(),
				condition.getMonsterName(),
				condition.getSort(),
				condition.getElement(),
				condition.getRank(),
				condition.getGender(),
				null,
				page,
				limit);

		int totalCount = dao.getMonsterListCount(
				loginPlayer.getPlayerId(),
				condition.getMonsterName(),
				condition.getElement(),
				condition.getRank(),
				condition.getGender(),
				null);

		PageInfo pageInfo = new PageInfo(
				page,
				limit,
				totalCount);

		for (KozinMonster monster : monsterList) {

			if (monster.getLevel() >= MonsterLevelUtil.MAX_LEVEL) {

				monster.setMaxExp(
						0);

				monster.setMaxLevel(
						MonsterLevelUtil.MAX_LEVEL);

			} else {

				monster.setMaxExp(
						MonsterLevelUtil.calcMaxExp(
								monster.getRank(),
								monster.getLevel()));

				monster.setMaxLevel(
						MonsterLevelUtil.MAX_LEVEL);
			}
		}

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
				"/WEB-INF/monsterList.jsp");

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
