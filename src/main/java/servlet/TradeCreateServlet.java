package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterMasterDAO;
import dao.MonsterTradeDAO;
import dao.MonsterTradeDAO.TradeCreateResult;
import dao.MonsterboxDAO;
import model.KozinMonster;
import model.MonsterMaster;
import model.MonsterSearchCondition;
import model.Player;
import util.TradeSecurityUtil;

@WebServlet("/TradeCreateServlet")
public class TradeCreateServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final int PAGE_SIZE = 12;
	private static final int DEFAULT_PAGE = 1;

	private static final String CHARACTER_ENCODING = "UTF-8";

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";
	private static final String ERROR_SESSION_KEY = "error";
	private static final String MESSAGE_SESSION_KEY = "message";
	private static final String MONSTER_TRADE_LIST_SESSION_KEY = "monsterTradeList";

	private static final String PAGE_PARAMETER = "page";
	private static final String BUTTON_PARAMETER = "button";
	private static final String OUT_MONSTER_BOX_ID_PARAMETER = "outMonsterBoxId";
	private static final String WANT_MONSTER_ID_PARAMETER = "wantMonsterId";

	private static final String MONSTER_BOX_LIST_ATTRIBUTE = "monsterboxList";
	private static final String MONSTER_LIST_ATTRIBUTE = "monsterList";
	private static final String CURRENT_PAGE_ATTRIBUTE = "currentPage";
	private static final String TOTAL_PAGE_ATTRIBUTE = "totalPage";

	private static final String BACK_BUTTON_VALUE = "戻る";
	private static final String CREATE_BUTTON_VALUE = "作成";

	private static final String LOGIN_SERVLET_PATH = "LoginServlet";
	private static final String TRADE_SERVLET_PATH = "TradeServlet";
	private static final String TRADE_CREATE_SERVLET_PATH = "TradeCreateServlet";
	private static final String TRADE_CREATE_JSP_PATH = "trade/tradeCreate.jsp";

	private static final String DATA_LOAD_ERROR = "データの読み込みに失敗しました";
	private static final String INVALID_OPERATION_ERROR = "不正な操作です";
	private static final String OUT_MONSTER_NOT_SELECTED_ERROR = "出品モンスターを選択してください";
	private static final String WANTED_MONSTER_NOT_SELECTED_ERROR = "欲しいモンスターを選択してください";
	private static final String TRADE_CREATE_SUCCESS_MESSAGE = "出品が完了しました";
	private static final String OUT_MONSTER_NOT_OWNED_ERROR = "自分のモンスターのみ出品できます";
	private static final String WANTED_MONSTER_NOT_FOUND_ERROR = "欲しいモンスターが存在しません";
	private static final String ALREADY_LISTED_ERROR = "このモンスターは既に出品中です";
	private static final String TRADE_CREATE_FAILED_ERROR = "出品に失敗しました";
	private static final String INVALID_INPUT_ERROR = "入力値が不正です";
	private static final String SYSTEM_ERROR = "システムエラーが発生しました";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			response.sendRedirect(LOGIN_SERVLET_PATH);
			return;
		}

		try {
			MonsterboxDAO monsterBoxDao = new MonsterboxDAO();
			List<KozinMonster> allMonsterBoxList = monsterBoxDao.findByPlayerId(loginPlayer.getPlayerId());

			MonsterSearchCondition searchCondition = new MonsterSearchCondition(request);

			List<KozinMonster> filteredMonsterBoxList = searchMonsterBoxList(allMonsterBoxList, searchCondition);

			int currentPage = getRequestedPage(request);
			int totalCount = filteredMonsterBoxList.size();
			int totalPage = calculateTotalPage(totalCount);

			currentPage = normalizePage(currentPage, totalPage);

			List<KozinMonster> displayedMonsterBoxList = getPageContents(filteredMonsterBoxList, currentPage);

			MonsterMasterDAO monsterMasterDao = new MonsterMasterDAO();

			/*
			 * 希望モンスター側は既存のJavaScript検索を使用するため、
			 * サーバー側では全モンスターを取得する。
			 */
			List<MonsterMaster> monsterList = monsterMasterDao.findAllForBook();

			request.setAttribute(
					MONSTER_BOX_LIST_ATTRIBUTE,
					displayedMonsterBoxList);

			request.setAttribute(
					MONSTER_LIST_ATTRIBUTE,
					monsterList);

			request.setAttribute(
					CURRENT_PAGE_ATTRIBUTE,
					currentPage);

			request.setAttribute(
					TOTAL_PAGE_ATTRIBUTE,
					totalPage);

			moveFlashMessagesToRequest(request, session);
			TradeSecurityUtil.exposeToken(request, session);

			request.getRequestDispatcher(TRADE_CREATE_JSP_PATH)
					.forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();

			setErrorMessage(session, DATA_LOAD_ERROR);
			response.sendRedirect(TRADE_SERVLET_PATH);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(CHARACTER_ENCODING);

		HttpSession session = request.getSession();
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			response.sendRedirect(LOGIN_SERVLET_PATH);
			return;
		}

		String button = request.getParameter(BUTTON_PARAMETER);

		if (BACK_BUTTON_VALUE.equals(button)) {
			response.sendRedirect(TRADE_SERVLET_PATH);
			return;
		}

		if (!CREATE_BUTTON_VALUE.equals(button)) {
			setErrorMessage(session, INVALID_OPERATION_ERROR);
			response.sendRedirect(TRADE_CREATE_SERVLET_PATH);
			return;
		}

		if (!TradeSecurityUtil.isValidToken(request, session)) {
			setErrorMessage(session, INVALID_OPERATION_ERROR);
			response.sendRedirect(TRADE_CREATE_SERVLET_PATH);
			return;
		}

		String outMonsterBoxIdValue = request.getParameter(OUT_MONSTER_BOX_ID_PARAMETER);

		if (outMonsterBoxIdValue == null
				|| outMonsterBoxIdValue.isBlank()) {

			setErrorMessage(
					session,
					OUT_MONSTER_NOT_SELECTED_ERROR);

			response.sendRedirect(TRADE_CREATE_SERVLET_PATH);
			return;
		}

		String wantedMonsterIdValue = request.getParameter(WANT_MONSTER_ID_PARAMETER);

		if (wantedMonsterIdValue == null
				|| wantedMonsterIdValue.isBlank()) {

			setErrorMessage(
					session,
					WANTED_MONSTER_NOT_SELECTED_ERROR);

			response.sendRedirect(TRADE_CREATE_SERVLET_PATH);
			return;
		}

		try {
			int outMonsterBoxId = Integer.parseInt(outMonsterBoxIdValue);

			int wantedMonsterId = Integer.parseInt(wantedMonsterIdValue);

			MonsterTradeDAO monsterTradeDao = new MonsterTradeDAO();

			TradeCreateResult result = monsterTradeDao.createTradeSecure(
					outMonsterBoxId,
					wantedMonsterId,
					loginPlayer.getPlayerId());

			handleTradeCreateResult(session, result);

		} catch (NumberFormatException e) {
			setErrorMessage(session, INVALID_INPUT_ERROR);

		} catch (Exception e) {
			e.printStackTrace();
			setErrorMessage(session, SYSTEM_ERROR);
		}

		response.sendRedirect(TRADE_CREATE_SERVLET_PATH);
	}

	private Player getLoginPlayer(HttpSession session) {
		if (session == null) {
			return null;
		}

		return (Player) session.getAttribute(
				LOGIN_PLAYER_SESSION_KEY);
	}

	private void handleTradeCreateResult(
			HttpSession session,
			TradeCreateResult result) {

		switch (result) {
		case SUCCESS:
			session.removeAttribute(
					MONSTER_TRADE_LIST_SESSION_KEY);

			setSuccessMessage(
					session,
					TRADE_CREATE_SUCCESS_MESSAGE);
			break;

		case OUT_MONSTER_NOT_OWNED:
			setErrorMessage(
					session,
					OUT_MONSTER_NOT_OWNED_ERROR);
			break;

		case WANTED_MONSTER_NOT_FOUND:
			setErrorMessage(
					session,
					WANTED_MONSTER_NOT_FOUND_ERROR);
			break;

		case ALREADY_LISTED:
			setErrorMessage(
					session,
					ALREADY_LISTED_ERROR);
			break;

		default:
			setErrorMessage(
					session,
					TRADE_CREATE_FAILED_ERROR);
			break;
		}
	}

	private void setSuccessMessage(
			HttpSession session,
			String message) {

		session.removeAttribute(ERROR_SESSION_KEY);
		session.setAttribute(MESSAGE_SESSION_KEY, message);
	}

	private void setErrorMessage(
			HttpSession session,
			String errorMessage) {

		session.removeAttribute(MESSAGE_SESSION_KEY);
		session.setAttribute(ERROR_SESSION_KEY, errorMessage);
	}

	private void moveFlashMessagesToRequest(
			HttpServletRequest request,
			HttpSession session) {

		String message = (String) session.getAttribute(MESSAGE_SESSION_KEY);

		if (message != null) {
			request.setAttribute(MESSAGE_SESSION_KEY, message);
			session.removeAttribute(MESSAGE_SESSION_KEY);
		}

		String error = (String) session.getAttribute(ERROR_SESSION_KEY);

		if (error != null) {
			request.setAttribute(ERROR_SESSION_KEY, error);
			session.removeAttribute(ERROR_SESSION_KEY);
		}
	}

	private List<KozinMonster> searchMonsterBoxList(
			List<KozinMonster> sourceMonsterList,
			MonsterSearchCondition condition) {

		List<KozinMonster> filteredMonsterList = new ArrayList<>(sourceMonsterList);

		String monsterName = condition.getMonsterName();

		if (monsterName != null && !monsterName.isBlank()) {
			String keyword = monsterName.toLowerCase(Locale.ROOT);

			filteredMonsterList.removeIf(
					monster -> monster.getMonsterName() == null
							|| !monster.getMonsterName()
									.toLowerCase(Locale.ROOT)
									.contains(keyword));
		}

		Integer rank = condition.getRank();

		if (rank != null) {
			filteredMonsterList.removeIf(
					monster -> monster.getRank() != rank);
		}

		Integer element = condition.getElement();

		if (element != null) {
			String elementName = convertElementIdToName(element);

			filteredMonsterList.removeIf(
					monster -> !elementName.equals(
							monster.getElement()));
		}

		Character gender = condition.getGender();

		if (gender != null) {
			filteredMonsterList.removeIf(
					monster -> !gender.equals(
							monster.getGender()));
		}

		sortMonsterBoxList(
				filteredMonsterList,
				condition.getSort());

		return filteredMonsterList;
	}

	private void sortMonsterBoxList(
			List<KozinMonster> monsterList,
			String sort) {

		if (sort == null || sort.isBlank()) {
			return;
		}

		Comparator<KozinMonster> comparator = null;

		switch (sort) {
		case "levelDesc":
			comparator = Comparator
					.comparingInt(KozinMonster::getLevel)
					.reversed();
			break;

		case "levelAsc":
			comparator = Comparator
					.comparingInt(KozinMonster::getLevel);
			break;

		case "rankDesc":
			comparator = Comparator
					.comparingInt(KozinMonster::getRank)
					.reversed();
			break;

		case "rankAsc":
			comparator = Comparator
					.comparingInt(KozinMonster::getRank);
			break;

		case "nameAsc":
			comparator = Comparator.comparing(
					KozinMonster::getMonsterName,
					Comparator.nullsLast(
							String.CASE_INSENSITIVE_ORDER));
			break;

		case "nameDesc":
			comparator = Comparator.comparing(
					KozinMonster::getMonsterName,
					Comparator.nullsLast(
							String.CASE_INSENSITIVE_ORDER.reversed()));
			break;

		default:
			break;
		}

		if (comparator != null) {
			monsterList.sort(comparator);
		}
	}

	private String convertElementIdToName(int elementId) {
		return switch (elementId) {
		case 1 -> "無";
		case 2 -> "火";
		case 3 -> "水";
		case 4 -> "草";
		default -> "";
		};
	}

	private int getRequestedPage(HttpServletRequest request) {
		String pageValue = request.getParameter(PAGE_PARAMETER);

		if (pageValue == null) {
			return DEFAULT_PAGE;
		}

		try {
			return Integer.parseInt(pageValue);

		} catch (NumberFormatException e) {
			return DEFAULT_PAGE;
		}
	}

	private int calculateTotalPage(int totalCount) {
		int totalPage = (int) Math.ceil(
				(double) totalCount / PAGE_SIZE);

		return Math.max(DEFAULT_PAGE, totalPage);
	}

	private int normalizePage(int page, int totalPage) {
		return Math.max(
				DEFAULT_PAGE,
				Math.min(page, totalPage));
	}

	private List<KozinMonster> getPageContents(
			List<KozinMonster> monsterList,
			int page) {

		int startIndex = (page - 1) * PAGE_SIZE;

		int endIndex = Math.min(
				startIndex + PAGE_SIZE,
				monsterList.size());

		return monsterList.subList(
				startIndex,
				endIndex);
	}
}
