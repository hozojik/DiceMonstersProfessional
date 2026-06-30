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

	private static final int MONSTERS_PER_PAGE = 12;
	private static final int MINIMUM_MIX_LEVEL = 10;

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";
	private static final String FIRST_MIX_MONSTER_SESSION_KEY = "mixMonster1";
	private static final String SECOND_MIX_MONSTER_SESSION_KEY = "mixMonster2";
	private static final String ERROR_MESSAGE_SESSION_KEY = "errorMessage";

	private static final String MONSTER_LIST_ATTRIBUTE = "monsterList";
	private static final String CURRENT_PAGE_ATTRIBUTE = "currentPage";
	private static final String HAS_NEXT_PAGE_ATTRIBUTE = "hasNextPage";
	private static final String TOTAL_COUNT_ATTRIBUTE = "totalCount";
	private static final String MAX_PAGE_ATTRIBUTE = "maxPage";
	private static final String FIRST_MIX_MONSTER_ID_ATTRIBUTE = "mixMonster1";
	private static final String SECOND_MIX_MONSTER_ID_ATTRIBUTE = "mixMonster2";
	private static final String FIRST_MIX_MONSTER_ATTRIBUTE = "mix1";
	private static final String SECOND_MIX_MONSTER_ATTRIBUTE = "mix2";
	private static final String TOTAL_OWNED_MONSTER_COUNT_ATTRIBUTE = "totalOwnedMonsterCount";
	private static final String TOTAL_MIX_ELIGIBLE_MONSTER_COUNT_ATTRIBUTE = "totalMixEligibleMonsterCount";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";
	private static final String MIX_MONSTER_JSP_PATH = "/WEB-INF/mixMonster.jsp";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(request, response);
			return;
		}

		int playerId = loginPlayer.getPlayerId();
		MonsterSearchCondition searchCondition = new MonsterSearchCondition(request);
		int currentPage = PaginationUtil.getPage(request);

		MonsterboxDAO monsterBoxDao = new MonsterboxDAO();

		List<KozinMonster> mixCandidateMonsters = findMixCandidateMonsters(
				monsterBoxDao,
				playerId,
				searchCondition,
				currentPage);

		PageInfo pageInfo = createPageInfo(
				monsterBoxDao,
				playerId,
				searchCondition,
				currentPage);

		Integer firstMixMonsterBoxId = getSelectedMonsterBoxId(
				session,
				FIRST_MIX_MONSTER_SESSION_KEY);

		Integer secondMixMonsterBoxId = getSelectedMonsterBoxId(
				session,
				SECOND_MIX_MONSTER_SESSION_KEY);

		KozinMonster firstMixMonster = findSelectedMonster(
				monsterBoxDao,
				firstMixMonsterBoxId,
				playerId);

		KozinMonster secondMixMonster = findSelectedMonster(
				monsterBoxDao,
				secondMixMonsterBoxId,
				playerId);

		int totalOwnedMonsterCount = countOwnedMonsters(
				monsterBoxDao,
				playerId);

		int totalMixEligibleMonsterCount = countMixEligibleMonsters(
				monsterBoxDao,
				playerId);

		moveErrorMessageToRequest(request, session);

		setMonsterListAttributes(
				request,
				mixCandidateMonsters,
				pageInfo,
				totalOwnedMonsterCount,
				totalMixEligibleMonsterCount);

		setSelectedMonsterAttributes(
				request,
				firstMixMonsterBoxId,
				secondMixMonsterBoxId,
				firstMixMonster,
				secondMixMonster);

		forwardToMixMonsterPage(request, response);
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

	private List<KozinMonster> findMixCandidateMonsters(
			MonsterboxDAO monsterBoxDao,
			int playerId,
			MonsterSearchCondition searchCondition,
			int currentPage) {

		return monsterBoxDao.findMonsterListPaging(
				playerId,
				searchCondition.getMonsterName(),
				searchCondition.getSort(),
				searchCondition.getElement(),
				searchCondition.getRank(),
				searchCondition.getGender(),
				MINIMUM_MIX_LEVEL,
				currentPage,
				MONSTERS_PER_PAGE);
	}

	private PageInfo createPageInfo(
			MonsterboxDAO monsterBoxDao,
			int playerId,
			MonsterSearchCondition searchCondition,
			int currentPage) {

		int totalMonsterCount = monsterBoxDao.getMonsterListCount(
				playerId,
				searchCondition.getMonsterName(),
				searchCondition.getElement(),
				searchCondition.getRank(),
				searchCondition.getGender(),
				MINIMUM_MIX_LEVEL);

		return new PageInfo(
				currentPage,
				MONSTERS_PER_PAGE,
				totalMonsterCount);
	}

	private int countOwnedMonsters(
			MonsterboxDAO monsterBoxDao,
			int playerId) {

		return monsterBoxDao.getMonsterListCount(
				playerId,
				null,
				null,
				null,
				null,
				null);
	}

	private int countMixEligibleMonsters(
			MonsterboxDAO monsterBoxDao,
			int playerId) {

		return monsterBoxDao.getMonsterListCount(
				playerId,
				null,
				null,
				null,
				null,
				MINIMUM_MIX_LEVEL);
	}

	private Integer getSelectedMonsterBoxId(
			HttpSession session,
			String sessionAttributeName) {

		return (Integer) session.getAttribute(sessionAttributeName);
	}

	private KozinMonster findSelectedMonster(
			MonsterboxDAO monsterBoxDao,
			Integer monsterBoxId,
			int playerId) {

		if (monsterBoxId == null) {
			return null;
		}

		return monsterBoxDao.findBattleMonster(
				monsterBoxId,
				playerId);
	}

	private void moveErrorMessageToRequest(
			HttpServletRequest request,
			HttpSession session) {

		String errorMessage = (String) session.getAttribute(ERROR_MESSAGE_SESSION_KEY);

		request.setAttribute(
				ERROR_MESSAGE_SESSION_KEY,
				errorMessage);

		session.removeAttribute(ERROR_MESSAGE_SESSION_KEY);
	}

	private void setMonsterListAttributes(
			HttpServletRequest request,
			List<KozinMonster> mixCandidateMonsters,
			PageInfo pageInfo,
			int totalOwnedMonsterCount,
			int totalMixEligibleMonsterCount) {

		request.setAttribute(
				MONSTER_LIST_ATTRIBUTE,
				mixCandidateMonsters);

		request.setAttribute(
				CURRENT_PAGE_ATTRIBUTE,
				pageInfo.getPage());

		request.setAttribute(
				HAS_NEXT_PAGE_ATTRIBUTE,
				pageInfo.isHasNextPage());

		request.setAttribute(
				TOTAL_COUNT_ATTRIBUTE,
				pageInfo.getTotalCount());

		request.setAttribute(
				MAX_PAGE_ATTRIBUTE,
				pageInfo.getMaxPage());

		request.setAttribute(
				TOTAL_OWNED_MONSTER_COUNT_ATTRIBUTE,
				totalOwnedMonsterCount);

		request.setAttribute(
				TOTAL_MIX_ELIGIBLE_MONSTER_COUNT_ATTRIBUTE,
				totalMixEligibleMonsterCount);
	}

	private void setSelectedMonsterAttributes(
			HttpServletRequest request,
			Integer firstMixMonsterBoxId,
			Integer secondMixMonsterBoxId,
			KozinMonster firstMixMonster,
			KozinMonster secondMixMonster) {

		request.setAttribute(
				FIRST_MIX_MONSTER_ID_ATTRIBUTE,
				firstMixMonsterBoxId);

		request.setAttribute(
				SECOND_MIX_MONSTER_ID_ATTRIBUTE,
				secondMixMonsterBoxId);

		request.setAttribute(
				FIRST_MIX_MONSTER_ATTRIBUTE,
				firstMixMonster);

		request.setAttribute(
				SECOND_MIX_MONSTER_ATTRIBUTE,
				secondMixMonster);
	}

	private void redirectToLogin(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ LOGIN_SERVLET_PATH);
	}

	private void forwardToMixMonsterPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(MIX_MONSTER_JSP_PATH);

		dispatcher.forward(request, response);
	}
}
