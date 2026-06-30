package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterboxDAO;
import model.KozinMonster;
import model.MonsterSearchCondition;
import model.Player;
import util.PaginationUtil;

@WebServlet("/BattleTopPvPServlet")
public class BattleTopPvPServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final int MONSTERS_PER_PAGE = 10;
	private static final int DEFAULT_ENEMY_MONSTER_BOX_ID = 0;

	private static final String DEFAULT_SORT = "levelDesc";
	private static final String CHARACTER_ENCODING = "UTF-8";

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";

	private static final String ENEMY_PLAYER_ID_PARAMETER = "enemyPlayerId";
	private static final String ENEMY_MONSTER_BOX_ID_PARAMETER = "enemyMonsterBoxId";

	private static final String MONSTER_LIST_ATTRIBUTE = "monsterList";
	private static final String SORT_ATTRIBUTE = "sort";
	private static final String ELEMENT_ATTRIBUTE = "element";
	private static final String RANK_ATTRIBUTE = "rank";
	private static final String CURRENT_PAGE_ATTRIBUTE = "currentPage";
	private static final String TOTAL_PAGE_ATTRIBUTE = "totalPage";
	private static final String TOTAL_COUNT_ATTRIBUTE = "totalCount";
	private static final String ENEMY_PLAYER_ID_ATTRIBUTE = "enemyPlayerId";
	private static final String ENEMY_MONSTER_BOX_ID_ATTRIBUTE = "enemyMonsterBoxId";

	private static final String LOGIN_SERVLET_PATH = "LoginServlet";
	private static final String BATTLE_PLAYER_SERVLET_PATH = "BattlePlayerServlet";
	private static final String BATTLE_TOP_PVP_JSP_PATH = "/WEB-INF/battleTopPvP.jsp";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(CHARACTER_ENCODING);

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirect(response, LOGIN_SERVLET_PATH);
			return;
		}

		String enemyPlayerIdValue = request.getParameter(ENEMY_PLAYER_ID_PARAMETER);

		if (isMissing(enemyPlayerIdValue)) {
			redirect(response, BATTLE_PLAYER_SERVLET_PATH);
			return;
		}

		int enemyPlayerId;
		int enemyMonsterBoxId;

		try {
			enemyPlayerId = Integer.parseInt(enemyPlayerIdValue);
			enemyMonsterBoxId = getOptionalIntParameter(
					request,
					ENEMY_MONSTER_BOX_ID_PARAMETER,
					DEFAULT_ENEMY_MONSTER_BOX_ID);

		} catch (NumberFormatException e) {
			redirect(response, BATTLE_PLAYER_SERVLET_PATH);
			return;
		}

		int playerId = loginPlayer.getPlayerId();
		MonsterSearchCondition searchCondition = new MonsterSearchCondition(request);

		String sort = resolveSort(searchCondition.getSort());
		int currentPage = PaginationUtil.getPage(request);

		MonsterboxDAO monsterBoxDao = new MonsterboxDAO();

		List<KozinMonster> monsterList = findBattleCandidateMonsters(
				monsterBoxDao,
				playerId,
				searchCondition,
				sort,
				currentPage);

		int totalCount = countBattleCandidateMonsters(
				monsterBoxDao,
				playerId,
				searchCondition);

		int totalPage = calculateTotalPages(totalCount);

		setViewAttributes(
				request,
				monsterList,
				searchCondition,
				sort,
				currentPage,
				totalPage,
				totalCount,
				enemyPlayerId,
				enemyMonsterBoxId);

		forwardToBattleTopPage(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}

	private Player getLoginPlayer(HttpSession session) {

		if (session == null) {
			return null;
		}

		return (Player) session.getAttribute(LOGIN_PLAYER_SESSION_KEY);
	}

	private List<KozinMonster> findBattleCandidateMonsters(
			MonsterboxDAO monsterBoxDao,
			int playerId,
			MonsterSearchCondition searchCondition,
			String sort,
			int currentPage) {

		return monsterBoxDao.findMonsterListPaging(
				playerId,
				searchCondition.getMonsterName(),
				sort,
				searchCondition.getElement(),
				searchCondition.getRank(),
				searchCondition.getGender(),
				null,
				currentPage,
				MONSTERS_PER_PAGE);
	}

	private int countBattleCandidateMonsters(
			MonsterboxDAO monsterBoxDao,
			int playerId,
			MonsterSearchCondition searchCondition) {

		return monsterBoxDao.getMonsterListCount(
				playerId,
				searchCondition.getMonsterName(),
				searchCondition.getElement(),
				searchCondition.getRank(),
				searchCondition.getGender(),
				null);
	}

	private String resolveSort(String sort) {

		if (sort == null || sort.isEmpty()) {
			return DEFAULT_SORT;
		}

		return sort;
	}

	private int getOptionalIntParameter(
			HttpServletRequest request,
			String parameterName,
			int defaultValue) {

		String parameterValue = request.getParameter(parameterName);

		if (isMissing(parameterValue)) {
			return defaultValue;
		}

		return Integer.parseInt(parameterValue);
	}

	private boolean isMissing(String value) {

		return value == null || value.isEmpty();
	}

	private int calculateTotalPages(int totalCount) {

		return (int) Math.ceil(
				(double) totalCount / MONSTERS_PER_PAGE);
	}

	private void setViewAttributes(
			HttpServletRequest request,
			List<KozinMonster> monsterList,
			MonsterSearchCondition searchCondition,
			String sort,
			int currentPage,
			int totalPage,
			int totalCount,
			int enemyPlayerId,
			int enemyMonsterBoxId) {

		request.setAttribute(
				MONSTER_LIST_ATTRIBUTE,
				monsterList);

		request.setAttribute(
				SORT_ATTRIBUTE,
				sort);

		request.setAttribute(
				ELEMENT_ATTRIBUTE,
				searchCondition.getElement());

		request.setAttribute(
				RANK_ATTRIBUTE,
				searchCondition.getRank());

		request.setAttribute(
				CURRENT_PAGE_ATTRIBUTE,
				currentPage);

		request.setAttribute(
				TOTAL_PAGE_ATTRIBUTE,
				totalPage);

		request.setAttribute(
				TOTAL_COUNT_ATTRIBUTE,
				totalCount);

		request.setAttribute(
				ENEMY_PLAYER_ID_ATTRIBUTE,
				enemyPlayerId);

		request.setAttribute(
				ENEMY_MONSTER_BOX_ID_ATTRIBUTE,
				enemyMonsterBoxId);
	}

	private void redirect(
			HttpServletResponse response,
			String servletPath)
			throws IOException {

		response.sendRedirect(servletPath);
	}

	private void forwardToBattleTopPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher(BATTLE_TOP_PVP_JSP_PATH)
				.forward(request, response);
	}
}
