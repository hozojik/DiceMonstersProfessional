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

	private static final int MONSTERS_PER_PAGE = 12;

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";

	private static final String MONSTER_LIST_JSP_PATH = "/WEB-INF/monsterList.jsp";

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		configureCharacterEncoding(
				request,
				response);

		Player loginPlayer = getLoginPlayerOrRedirect(
				request,
				response);

		if (loginPlayer == null) {
			return;
		}

		MonsterSearchCondition searchCondition = new MonsterSearchCondition(
				request);

		int currentPage = PaginationUtil.getPage(
				request);

		MonsterboxDAO monsterboxDao = new MonsterboxDAO();

		List<KozinMonster> monsters = findMonsters(
				monsterboxDao,
				loginPlayer.getPlayerId(),
				searchCondition,
				currentPage);

		PageInfo pageInfo = createPageInfo(
				monsterboxDao,
				loginPlayer.getPlayerId(),
				searchCondition,
				currentPage);

		setLevelDisplayInformation(
				monsters);

		setViewAttributes(
				request,
				monsters,
				pageInfo);

		forwardToMonsterListPage(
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

	private void configureCharacterEncoding(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		request.setCharacterEncoding(
				"UTF-8");

		response.setContentType(
				"text/html; charset=UTF-8");
	}

	private Player getLoginPlayerOrRedirect(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		HttpSession session = request.getSession(
				false);

		if (session == null) {

			redirectToLogin(
					request,
					response);

			return null;
		}

		Player loginPlayer = (Player) session.getAttribute(
				LOGIN_PLAYER_SESSION_KEY);

		if (loginPlayer == null) {

			redirectToLogin(
					request,
					response);

			return null;
		}

		return loginPlayer;
	}

	private void redirectToLogin(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ LOGIN_SERVLET_PATH);
	}

	private List<KozinMonster> findMonsters(
			MonsterboxDAO monsterboxDao,
			int playerId,
			MonsterSearchCondition searchCondition,
			int currentPage) {

		return monsterboxDao.findMonsterListPaging(
				playerId,
				searchCondition.getMonsterName(),
				searchCondition.getSort(),
				searchCondition.getElement(),
				searchCondition.getRank(),
				searchCondition.getGender(),
				null,
				currentPage,
				MONSTERS_PER_PAGE);
	}

	private PageInfo createPageInfo(
			MonsterboxDAO monsterboxDao,
			int playerId,
			MonsterSearchCondition searchCondition,
			int currentPage) {

		int totalMonsterCount = monsterboxDao.getMonsterListCount(
				playerId,
				searchCondition.getMonsterName(),
				searchCondition.getElement(),
				searchCondition.getRank(),
				searchCondition.getGender(),
				null);

		return new PageInfo(
				currentPage,
				MONSTERS_PER_PAGE,
				totalMonsterCount);
	}

	private void setLevelDisplayInformation(
			List<KozinMonster> monsters) {

		for (KozinMonster monster : monsters) {

			monster.setMaxLevel(
					MonsterLevelUtil.MAX_LEVEL);

			int requiredExperience = calculateRequiredExperience(
					monster);

			monster.setMaxExp(
					requiredExperience);
		}
	}

	private int calculateRequiredExperience(
			KozinMonster monster) {

		if (monster.getLevel() >= MonsterLevelUtil.MAX_LEVEL) {

			return 0;
		}

		return MonsterLevelUtil.calcMaxExp(
				monster.getRank(),
				monster.getLevel());
	}

	private void setViewAttributes(
			HttpServletRequest request,
			List<KozinMonster> monsters,
			PageInfo pageInfo) {

		request.setAttribute(
				"monsterList",
				monsters);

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
	}

	private void forwardToMonsterListPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				MONSTER_LIST_JSP_PATH);

		dispatcher.forward(
				request,
				response);
	}
}