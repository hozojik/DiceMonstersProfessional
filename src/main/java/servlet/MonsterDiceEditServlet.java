package servlet;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.Monster_actDAO;
import dao.MonsterboxDAO;
import model.Act;
import model.KozinMonster;
import model.Player;

@WebServlet("/MonsterDiceEditServlet")
public class MonsterDiceEditServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String SESSION_LOGIN_PLAYER = "loginPlayer";
	private static final String SESSION_CSRF_TOKEN = "monsterDiceEditCsrfToken";

	private static final String PARAMETER_MONSTER_BOX_ID = "monsterBoxId";
	private static final String PARAMETER_DICE_POSITION = "dicePosition";
	private static final String PARAMETER_ACT_ID = "actId";
	private static final String PARAMETER_PAGE = "page";
	private static final String PARAMETER_CSRF_TOKEN = "csrfToken";

	private static final String ATTRIBUTE_MONSTER = "monster";
	private static final String ATTRIBUTE_DICE_POSITION = "dicePosition";
	private static final String ATTRIBUTE_AVAILABLE_ACT_LIST = "availableActList";
	private static final String ATTRIBUTE_CURRENT_PAGE = "currentPage";
	private static final String ATTRIBUTE_HAS_NEXT_PAGE = "hasNextPage";
	private static final String ATTRIBUTE_TOTAL_COUNT = "totalCount";
	private static final String ATTRIBUTE_ERROR_MESSAGE = "errorMessage";
	private static final String ATTRIBUTE_CSRF_TOKEN = "csrfToken";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";
	private static final String MONSTER_LIST_SERVLET_PATH = "/MonsterListServlet";
	private static final String MONSTER_DICE_SERVLET_PATH = "/MonsterDiceServlet";
	private static final String MONSTER_DICE_EDIT_SERVLET_PATH = "/MonsterDiceEditServlet";
	private static final String MONSTER_DICE_EDIT_PAGE_PATH = "/WEB-INF/monsterDiceEdit.jsp";

	private static final String ERROR_REQUIRED_TAG = "攻撃タグと失敗タグは最低1つ必要です";
	private static final String ERROR_UNAVAILABLE_ACT = "選択できない行動です";

	private static final int DEFAULT_PAGE = 1;
	private static final int ACTS_PER_PAGE = 15;
	private static final int MINIMUM_DICE_POSITION = 1;
	private static final int MAXIMUM_DICE_POSITION = 6;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(request, response);
			return;
		}

		Integer monsterBoxId = getIntParameter(request, PARAMETER_MONSTER_BOX_ID);
		Integer dicePosition = getIntParameter(request, PARAMETER_DICE_POSITION);

		if (!isValidMonsterBoxId(monsterBoxId) || !isValidDicePosition(dicePosition)) {
			redirectToMonsterList(request, response);
			return;
		}

		int currentPage = getCurrentPage(request);
		int playerId = loginPlayer.getPlayerId();

		MonsterboxDAO monsterBoxDAO = new MonsterboxDAO();
		KozinMonster monster = monsterBoxDAO.findBattleMonster(monsterBoxId, playerId);

		if (monster == null) {
			redirectToMonsterList(request, response);
			return;
		}

		Monster_actDAO monsterActDAO = new Monster_actDAO();

		setDiceEditPageAttributes(
				request,
				monsterActDAO,
				monster,
				dicePosition,
				currentPage);

		setCsrfTokenAttribute(request, session);
		forwardToDiceEditPage(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(request, response);
			return;
		}

		Integer monsterBoxId = getIntParameter(request, PARAMETER_MONSTER_BOX_ID);
		Integer dicePosition = getIntParameter(request, PARAMETER_DICE_POSITION);
		Integer actId = getIntParameter(request, PARAMETER_ACT_ID);

		if (!isValidMonsterBoxId(monsterBoxId) || !isValidDicePosition(dicePosition)) {
			redirectToMonsterList(request, response);
			return;
		}

		if (actId == null || actId <= 0 || !isValidCsrfToken(request, session)) {
			redirectToDiceEdit(request, response, monsterBoxId, dicePosition);
			return;
		}

		int playerId = loginPlayer.getPlayerId();

		MonsterboxDAO monsterBoxDAO = new MonsterboxDAO();
		KozinMonster monster = monsterBoxDAO.findBattleMonster(monsterBoxId, playerId);

		if (monster == null) {
			redirectToMonsterList(request, response);
			return;
		}

		Monster_actDAO monsterActDAO = new Monster_actDAO();

		if (!monsterActDAO.canChangeAct(monsterBoxId, dicePosition, actId)) {
			forwardToDiceEditPageWithError(
					request,
					response,
					session,
					monsterActDAO,
					monster,
					dicePosition,
					ERROR_REQUIRED_TAG);
			return;
		}

		boolean updateSucceeded = monsterActDAO.updateAct(monsterBoxId, dicePosition, actId, playerId);

		if (!updateSucceeded) {
			forwardToDiceEditPageWithError(
					request,
					response,
					session,
					monsterActDAO,
					monster,
					dicePosition,
					ERROR_UNAVAILABLE_ACT);
			return;
		}

		redirectToMonsterDice(request, response, monsterBoxId);
	}

	private Player getLoginPlayer(HttpSession session) {
		if (session == null) {
			return null;
		}

		Object loginPlayer = session.getAttribute(SESSION_LOGIN_PLAYER);
		return loginPlayer instanceof Player ? (Player) loginPlayer : null;
	}

	private Integer getIntParameter(HttpServletRequest request, String parameterName) {
		String parameterValue = request.getParameter(parameterName);

		if (parameterValue == null || parameterValue.isBlank()) {
			return null;
		}

		try {
			return Integer.parseInt(parameterValue);
		} catch (NumberFormatException exception) {
			return null;
		}
	}

	private int getCurrentPage(HttpServletRequest request) {
		Integer requestedPage = getIntParameter(request, PARAMETER_PAGE);

		if (requestedPage == null || requestedPage < DEFAULT_PAGE) {
			return DEFAULT_PAGE;
		}

		return requestedPage;
	}

	private boolean isValidMonsterBoxId(Integer monsterBoxId) {
		return monsterBoxId != null && monsterBoxId > 0;
	}

	private boolean isValidDicePosition(Integer dicePosition) {
		return dicePosition != null
				&& dicePosition >= MINIMUM_DICE_POSITION
				&& dicePosition <= MAXIMUM_DICE_POSITION;
	}

	private void setDiceEditPageAttributes(
			HttpServletRequest request,
			Monster_actDAO monsterActDAO,
			KozinMonster monster,
			int dicePosition,
			int requestedPage) {

		int totalCount = monsterActDAO.getAvailableActsCount(
				monster.getElementId(),
				monster.getLevel(),
				monster.getRank());

		int maximumPage = Math.max(
				DEFAULT_PAGE,
				(totalCount + ACTS_PER_PAGE - 1) / ACTS_PER_PAGE);

		int currentPage = Math.min(
				Math.max(requestedPage, DEFAULT_PAGE),
				maximumPage);

		List<Act> availableActList = monsterActDAO.findAvailableActsPaging(
				monster.getElementId(),
				monster.getLevel(),
				monster.getRank(),
				currentPage,
				ACTS_PER_PAGE);

		boolean hasNextPage = currentPage < maximumPage;

		request.setAttribute(ATTRIBUTE_MONSTER, monster);
		request.setAttribute(ATTRIBUTE_DICE_POSITION, dicePosition);
		request.setAttribute(ATTRIBUTE_AVAILABLE_ACT_LIST, availableActList);
		request.setAttribute(ATTRIBUTE_CURRENT_PAGE, currentPage);
		request.setAttribute(ATTRIBUTE_HAS_NEXT_PAGE, hasNextPage);
		request.setAttribute(ATTRIBUTE_TOTAL_COUNT, totalCount);
	}

	private void setCsrfTokenAttribute(
			HttpServletRequest request,
			HttpSession session) {

		Object storedToken = session.getAttribute(SESSION_CSRF_TOKEN);
		String csrfToken;

		if (storedToken instanceof String && !((String) storedToken).isBlank()) {
			csrfToken = (String) storedToken;
		} else {
			csrfToken = UUID.randomUUID().toString();
			session.setAttribute(SESSION_CSRF_TOKEN, csrfToken);
		}

		request.setAttribute(ATTRIBUTE_CSRF_TOKEN, csrfToken);
	}

	private boolean isValidCsrfToken(
			HttpServletRequest request,
			HttpSession session) {

		if (session == null) {
			return false;
		}

		Object storedToken = session.getAttribute(SESSION_CSRF_TOKEN);
		String requestToken = request.getParameter(PARAMETER_CSRF_TOKEN);

		return storedToken instanceof String
				&& requestToken != null
				&& storedToken.equals(requestToken);
	}

	private void forwardToDiceEditPageWithError(
			HttpServletRequest request,
			HttpServletResponse response,
			HttpSession session,
			Monster_actDAO monsterActDAO,
			KozinMonster monster,
			int dicePosition,
			String errorMessage)
			throws ServletException, IOException {

		int currentPage = getCurrentPage(request);

		setDiceEditPageAttributes(
				request,
				monsterActDAO,
				monster,
				dicePosition,
				currentPage);

		request.setAttribute(ATTRIBUTE_ERROR_MESSAGE, errorMessage);
		setCsrfTokenAttribute(request, session);
		forwardToDiceEditPage(request, response);
	}

	private void redirectToLogin(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		redirect(request, response, LOGIN_SERVLET_PATH);
	}

	private void redirectToMonsterList(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		redirect(request, response, MONSTER_LIST_SERVLET_PATH);
	}

	private void redirectToMonsterDice(
			HttpServletRequest request,
			HttpServletResponse response,
			int monsterBoxId)
			throws IOException {

		String destinationPath = MONSTER_DICE_SERVLET_PATH
				+ "?"
				+ PARAMETER_MONSTER_BOX_ID
				+ "="
				+ monsterBoxId;

		redirect(request, response, destinationPath);
	}

	private void redirectToDiceEdit(
			HttpServletRequest request,
			HttpServletResponse response,
			int monsterBoxId,
			int dicePosition)
			throws IOException {

		String destinationPath = MONSTER_DICE_EDIT_SERVLET_PATH
				+ "?"
				+ PARAMETER_MONSTER_BOX_ID
				+ "="
				+ monsterBoxId
				+ "&"
				+ PARAMETER_DICE_POSITION
				+ "="
				+ dicePosition;

		redirect(request, response, destinationPath);
	}

	private void redirect(
			HttpServletRequest request,
			HttpServletResponse response,
			String destinationPath)
			throws IOException {

		response.sendRedirect(request.getContextPath() + destinationPath);
	}

	private void forwardToDiceEditPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(MONSTER_DICE_EDIT_PAGE_PATH);

		dispatcher.forward(request, response);
	}
}
