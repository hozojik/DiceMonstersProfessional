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
import model.MonsterSearchCondition;
import model.PageInfo;
import model.Player;
import util.PaginationUtil;

@WebServlet("/MixMonsterServlet")
public class MixMonsterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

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


		MonsterboxDAO dao = new MonsterboxDAO();

		MonsterSearchCondition condition = new MonsterSearchCondition(
				request);

		int page = PaginationUtil.getPage(
				request);

		int limit = 12;
		
		List<KozinMonster> monsterList =
				dao.findMonsterListPaging(
						loginPlayer.getPlayerId(),
						condition.getMonsterName(),
						condition.getSort(),
						condition.getElement(),
						condition.getRank(),
						condition.getGender(),
						10,
						page,
						limit);
		
		int totalCount =
				dao.getMonsterListCount(
						loginPlayer.getPlayerId(),
						condition.getMonsterName(),
						condition.getElement(),
						condition.getRank(),
						condition.getGender(),
						10);
		
		PageInfo pageInfo =
				new PageInfo(
						page,
						limit,
						totalCount);

		Integer mixMonster1 = (Integer) session.getAttribute(
				"mixMonster1");

		Integer mixMonster2 = (Integer) session.getAttribute(
				"mixMonster2");

		KozinMonster mix1 = null;
		KozinMonster mix2 = null;

		if (mixMonster1 != null) {

			mix1 = dao.findBattleMonster(
					mixMonster1);
		}

		if (mixMonster2 != null) {

			mix2 = dao.findBattleMonster(
					mixMonster2);
		}

		String errorMessage = (String) session.getAttribute(
				"errorMessage");

		request.setAttribute(
				"errorMessage",
				errorMessage);

		session.removeAttribute(
				"errorMessage");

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

		request.setAttribute(
				"mixMonster1",
				mixMonster1);

		request.setAttribute(
				"mixMonster2",
				mixMonster2);

		request.setAttribute(
				"mix1",
				mix1);

		request.setAttribute(
				"mix2",
				mix2);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/mixMonster.jsp");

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
