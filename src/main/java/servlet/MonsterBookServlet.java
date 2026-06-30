package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterBookDAO;
import dao.MonsterMasterDAO;
import model.MonsterMaster;
import model.MonsterSearchCondition;
import model.Player;

@WebServlet("/MonsterBookServlet")
public class MonsterBookServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String SESSION_LOGIN_PLAYER = "loginPlayer";

	private static final String ATTRIBUTE_MONSTER_LIST = "monsterList";
	private static final String ATTRIBUTE_DISCOVERED_IDS = "discoveredIds";
	private static final String ATTRIBUTE_DISCOVERED_COUNT = "discoveredCount";
	private static final String ATTRIBUTE_TOTAL_COUNT = "totalCount";
	private static final String ATTRIBUTE_FILTERED_COUNT = "filteredCount";
	private static final String ATTRIBUTE_ERROR_MESSAGE = "errorMessage";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";
	private static final String MONSTER_BOOK_PAGE_PATH = "/WEB-INF/monsterBook.jsp";

	private static final String ERROR_MONSTER_BOOK_LOAD_FAILED = "図鑑情報の読み込みに失敗しました";

	private static final String SORT_ID_ASC = "idAsc";
	private static final String SORT_ID_DESC = "idDesc";
	private static final String SORT_RANK_ASC = "rankAsc";
	private static final String SORT_RANK_DESC = "rankDesc";
	private static final String SORT_NAME_ASC = "nameAsc";
	private static final String SORT_NAME_DESC = "nameDesc";

	private static final int ELEMENT_ID_NONE = 1;
	private static final int ELEMENT_ID_FIRE = 2;
	private static final int ELEMENT_ID_WATER = 3;
	private static final int ELEMENT_ID_GRASS = 4;

	private static final String ELEMENT_NAME_NONE = "無";
	private static final String ELEMENT_NAME_FIRE = "火";
	private static final String ELEMENT_NAME_WATER = "水";
	private static final String ELEMENT_NAME_GRASS = "草";
	private static final String ELEMENT_NAME_UNKNOWN = "";

	private static final Comparator<MonsterMaster> MONSTER_ID_ASC_COMPARATOR = Comparator
			.comparingInt(MonsterMaster::getMonsterId);

	private static final Comparator<MonsterMaster> MONSTER_ID_DESC_COMPARATOR = MONSTER_ID_ASC_COMPARATOR.reversed();

	private static final Comparator<MonsterMaster> MONSTER_RANK_ASC_COMPARATOR = Comparator
			.comparingInt(MonsterMaster::getRank)
			.thenComparingInt(MonsterMaster::getMonsterId);

	private static final Comparator<MonsterMaster> MONSTER_RANK_DESC_COMPARATOR = Comparator
			.comparingInt(MonsterMaster::getRank)
			.reversed()
			.thenComparingInt(MonsterMaster::getMonsterId);

	private static final Comparator<MonsterMaster> MONSTER_NAME_ASC_COMPARATOR = Comparator.comparing(
			MonsterMaster::getMonsterName,
			Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER));

	private static final Comparator<MonsterMaster> MONSTER_NAME_DESC_COMPARATOR = MONSTER_NAME_ASC_COMPARATOR
			.reversed();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(request, response);
			return;
		}

		try {
			displayMonsterBook(request, response, loginPlayer);

		} catch (Exception exception) {
			handleMonsterBookLoadError(request, response, exception);
		}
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

		Object loginPlayerAttribute = session.getAttribute(
				SESSION_LOGIN_PLAYER);

		if (!(loginPlayerAttribute instanceof Player)) {
			return null;
		}

		return (Player) loginPlayerAttribute;
	}

	private void displayMonsterBook(
			HttpServletRequest request,
			HttpServletResponse response,
			Player loginPlayer)
			throws ServletException, IOException {

		MonsterMasterDAO monsterMasterDAO = new MonsterMasterDAO();
		MonsterBookDAO monsterBookDAO = new MonsterBookDAO();

		List<MonsterMaster> allMonsterList = monsterMasterDAO.findAllForBook();

		MonsterSearchCondition searchCondition = new MonsterSearchCondition(request);

		List<MonsterMaster> filteredMonsterList = searchMonsterList(
				allMonsterList,
				searchCondition);

		int playerId = loginPlayer.getPlayerId();

		List<Integer> discoveredMonsterIds = monsterBookDAO.findDiscoveredMonsterIds(
				playerId);

		int discoveredMonsterCount = monsterBookDAO.getDiscoveryCount(
				playerId);

		setMonsterBookAttributes(
				request,
				allMonsterList,
				filteredMonsterList,
				discoveredMonsterIds,
				discoveredMonsterCount);

		forwardToMonsterBookPage(request, response);
	}

	private List<MonsterMaster> searchMonsterList(
			List<MonsterMaster> sourceMonsterList,
			MonsterSearchCondition searchCondition) {

		List<MonsterMaster> filteredMonsterList = new ArrayList<>(sourceMonsterList);

		filterByMonsterName(
				filteredMonsterList,
				searchCondition.getMonsterName());

		filterByElement(
				filteredMonsterList,
				searchCondition.getElement());

		filterByRank(
				filteredMonsterList,
				searchCondition.getRank());

		sortMonsterList(
				filteredMonsterList,
				searchCondition.getSort());

		return filteredMonsterList;
	}

	private void filterByMonsterName(
			List<MonsterMaster> monsterList,
			String monsterName) {

		if (monsterName == null || monsterName.isBlank()) {
			return;
		}

		String searchKeyword = monsterName.trim()
				.toLowerCase(Locale.ROOT);

		monsterList.removeIf(
				monster -> monster.getMonsterName() == null
						|| !monster.getMonsterName()
								.toLowerCase(Locale.ROOT)
								.contains(searchKeyword));
	}

	private void filterByElement(
			List<MonsterMaster> monsterList,
			Integer elementId) {

		if (elementId == null) {
			return;
		}

		String elementName = convertElementIdToName(elementId);

		monsterList.removeIf(
				monster -> !elementName.equals(
						monster.getElement()));
	}

	private void filterByRank(
			List<MonsterMaster> monsterList,
			Integer rank) {

		if (rank == null) {
			return;
		}

		monsterList.removeIf(
				monster -> monster.getRank() != rank);
	}

	private void sortMonsterList(
			List<MonsterMaster> monsterList,
			String sortType) {

		monsterList.sort(
				getAllowedComparator(sortType));
	}

	private Comparator<MonsterMaster> getAllowedComparator(
			String sortType) {

		if (sortType == null || sortType.isBlank()) {
			return MONSTER_ID_ASC_COMPARATOR;
		}

		switch (sortType) {
		case SORT_ID_ASC:
			return MONSTER_ID_ASC_COMPARATOR;

		case SORT_ID_DESC:
			return MONSTER_ID_DESC_COMPARATOR;

		case SORT_RANK_ASC:
			return MONSTER_RANK_ASC_COMPARATOR;

		case SORT_RANK_DESC:
			return MONSTER_RANK_DESC_COMPARATOR;

		case SORT_NAME_ASC:
			return MONSTER_NAME_ASC_COMPARATOR;

		case SORT_NAME_DESC:
			return MONSTER_NAME_DESC_COMPARATOR;

		default:
			return MONSTER_ID_ASC_COMPARATOR;
		}
	}

	private String convertElementIdToName(int elementId) {

		return switch (elementId) {
		case ELEMENT_ID_NONE -> ELEMENT_NAME_NONE;
		case ELEMENT_ID_FIRE -> ELEMENT_NAME_FIRE;
		case ELEMENT_ID_WATER -> ELEMENT_NAME_WATER;
		case ELEMENT_ID_GRASS -> ELEMENT_NAME_GRASS;
		default -> ELEMENT_NAME_UNKNOWN;
		};
	}

	private void setMonsterBookAttributes(
			HttpServletRequest request,
			List<MonsterMaster> allMonsterList,
			List<MonsterMaster> filteredMonsterList,
			List<Integer> discoveredMonsterIds,
			int discoveredMonsterCount) {

		request.setAttribute(
				ATTRIBUTE_MONSTER_LIST,
				filteredMonsterList);

		request.setAttribute(
				ATTRIBUTE_DISCOVERED_IDS,
				discoveredMonsterIds);

		request.setAttribute(
				ATTRIBUTE_DISCOVERED_COUNT,
				discoveredMonsterCount);

		request.setAttribute(
				ATTRIBUTE_TOTAL_COUNT,
				allMonsterList.size());

		request.setAttribute(
				ATTRIBUTE_FILTERED_COUNT,
				filteredMonsterList.size());
	}

	private void redirectToLogin(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ LOGIN_SERVLET_PATH);
	}

	private void forwardToMonsterBookPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				MONSTER_BOOK_PAGE_PATH);

		dispatcher.forward(request, response);
	}

	private void handleMonsterBookLoadError(
			HttpServletRequest request,
			HttpServletResponse response,
			Exception exception)
			throws ServletException, IOException {

		exception.printStackTrace();

		request.setAttribute(
				ATTRIBUTE_ERROR_MESSAGE,
				ERROR_MONSTER_BOOK_LOAD_FAILED);

		forwardToMonsterBookPage(request, response);
	}
}