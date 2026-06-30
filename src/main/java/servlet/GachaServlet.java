package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.GachaDAO;
import dao.GachaHistoryDAO;
import dao.ItemBoxDAO;
import dao.MonsterBookDAO;
import dao.MonsterboxDAO;
import dao.PlayerDAO;
import model.MonsterMaster;
import model.Player;

@WebServlet("/GachaServlet")
public class GachaServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String LOGIN_PLAYER = "loginPlayer";
	private static final String NEW_PLAYER = "newPlayer";
	private static final String MONSTER = "monster";
	private static final String MONSTER_LIST = "monsterList";
	private static final String GENDER = "gender";
	private static final String GENDER_LIST = "genderList";
	private static final String GACHA_MODE = "gachaMode";

	private static final String ATTRIBUTE_GOLD = "gold";
	private static final String ATTRIBUTE_TICKET_COUNT = "ticketCount";
	private static final String ATTRIBUTE_MESSAGE = "message";

	private static final String MODE_SINGLE = "single";
	private static final String MODE_TEN = "ten";

	private static final String GACHA_TOP_JSP = "/gacha/gachaTop.jsp";
	private static final String GACHA_LOADING_JSP = "gacha/gachaLoading.jsp";
	private static final String LOGIN_SERVLET = "LoginServlet";
	private static final String GACHA_SERVLET = "GachaServlet";

	private static final int MONSTER_TICKET_ITEM_ID = 5;

	private static final int SINGLE_GACHA_COUNT = 1;
	private static final int TEN_GACHA_COUNT = 10;

	private static final int SINGLE_GACHA_GOLD_COST = 1000;
	private static final int TEN_GACHA_GOLD_COST = 10000;

	private static final int HISTORY_TYPE_SINGLE = 1;
	private static final int HISTORY_TYPE_TEN = 2;

	private static final char ADD_MONSTER_FAILED = 'U';

	private static final String MESSAGE_TUTORIAL_ONLY_TEN_GACHA = "チュートリアル中は10連ガチャを引いてください。";

	private static final String MESSAGE_TICKET_CONSUME_FAILED = "モンスターガチャ券の消費に失敗しました。";

	private static final String MESSAGE_GOLD_CONSUME_FAILED = "ゴールド消費に失敗しました。";

	private static final String MESSAGE_SINGLE_COST_SHORTAGE = "モンスターガチャ券または1000Gが必要です。";

	private static final String MESSAGE_TEN_COST_SHORTAGE = "モンスターガチャ券10枚または10000Gが必要です。";

	private static final String MESSAGE_GACHA_FAILED = "抽選処理に失敗しました。";

	private static final String MESSAGE_MONSTER_REGISTER_FAILED = "モンスター登録に失敗しました。";

	private static final String MESSAGE_MONSTER_REGISTER_ERROR = "モンスター登録中にエラーが発生しました。";

	private static final String MESSAGE_SYSTEM_ERROR = "システムエラーが発生しました。";

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Player player = getLoginPlayer(session);

		if (player != null) {
			setPlayerInfo(
					request,
					player.getPlayerId());
		}

		request.setAttribute(
				NEW_PLAYER,
				session.getAttribute(NEW_PLAYER));

		forwardToGachaTop(
				request,
				response);
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();

		Player player =
		        getLoginPlayer(session);

		if (player == null) {

		    response.sendRedirect(LOGIN_SERVLET);

		    return;
		}

		// ★追加ここから
		if (Boolean.TRUE.equals(
		        session.getAttribute("gachaProcessing"))) {

		    response.sendRedirect(
		            GACHA_SERVLET);

		    return;
		}

		session.setAttribute(
		        "gachaProcessing",
		        true);
		// ★追加ここまで

		String mode = request.getParameter("mode");

		if (mode == null) {
			response.sendRedirect(GACHA_SERVLET);
			return;
		}

		int playerId = player.getPlayerId();

		if (isTutorialInvalidMode(session, mode)) {
			forwardGachaTopWithMessage(
					request,
					response,
					playerId,
					MESSAGE_TUTORIAL_ONLY_TEN_GACHA);
			return;
		}

		try {
			switch (mode) {
			case MODE_SINGLE:
				executeSingleGacha(
						request,
						response,
						playerId);
				break;

			case MODE_TEN:
				executeTenGacha(
						request,
						response,
						playerId,
						isTutorialTenGacha(session, mode));
				break;

			default:
				response.sendRedirect(GACHA_SERVLET);
				break;
			}

		} catch (Exception e) {
			e.printStackTrace();
			
		

			forwardGachaTopWithMessage(
					request,
					response,
					playerId,
					MESSAGE_SYSTEM_ERROR);
			
		} finally {

		    session.removeAttribute(
		            "gachaProcessing");
		}
	}

	private Player getLoginPlayer(HttpSession session) {

		return (Player) session.getAttribute(LOGIN_PLAYER);
	}

	private boolean isTutorialInvalidMode(
			HttpSession session,
			String mode) {

		Boolean newPlayer = (Boolean) session.getAttribute(NEW_PLAYER);

		return Boolean.TRUE.equals(newPlayer)
				&& !MODE_TEN.equals(mode);
	}

	private boolean isTutorialTenGacha(
			HttpSession session,
			String mode) {

		Boolean newPlayer = (Boolean) session.getAttribute(NEW_PLAYER);

		return Boolean.TRUE.equals(newPlayer)
				&& MODE_TEN.equals(mode);
	}

	private void setPlayerInfo(
			HttpServletRequest request,
			int playerId) {

		PlayerDAO playerDAO = new PlayerDAO();
		ItemBoxDAO itemBoxDAO = new ItemBoxDAO();

		request.setAttribute(
				ATTRIBUTE_GOLD,
				playerDAO.getGold(playerId));

		request.setAttribute(
				ATTRIBUTE_TICKET_COUNT,
				itemBoxDAO.getMonsterTicketCount(playerId));
	}

	private void forwardGachaTopWithMessage(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerId,
			String message)
			throws ServletException, IOException {

		setPlayerInfo(
				request,
				playerId);

		HttpSession session = request.getSession(false);

		if (session != null) {
			request.setAttribute(
					NEW_PLAYER,
					session.getAttribute(NEW_PLAYER));
		}

		request.setAttribute(
				ATTRIBUTE_MESSAGE,
				message);

		forwardToGachaTop(
				request,
				response);
	}

	private void forwardToGachaTop(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher(GACHA_TOP_JSP)
				.forward(
						request,
						response);
	}

	private void executeSingleGacha(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerId)
			throws ServletException, IOException {

		if (!consumeGachaCost(
				request,
				response,
				playerId,
				SINGLE_GACHA_COUNT,
				SINGLE_GACHA_GOLD_COST,
				MESSAGE_SINGLE_COST_SHORTAGE)) {

			return;
		}

		GachaDAO gachaDAO = new GachaDAO();
		MonsterMaster resultMonster = gachaDAO.executeGacha();

		if (resultMonster == null) {
			forwardGachaTopWithMessage(
					request,
					response,
					playerId,
					MESSAGE_GACHA_FAILED);
			return;
		}

		char gender = registerGachaResult(
				playerId,
				resultMonster,
				HISTORY_TYPE_SINGLE);

		if (gender == ADD_MONSTER_FAILED) {
			forwardGachaTopWithMessage(
					request,
					response,
					playerId,
					MESSAGE_MONSTER_REGISTER_FAILED);
			return;
		}

		HttpSession session = request.getSession();

		session.setAttribute(
				MONSTER,
				resultMonster);

		session.setAttribute(
				GENDER,
				gender);

		session.setAttribute(
				GACHA_MODE,
				MODE_SINGLE);

		response.sendRedirect(GACHA_LOADING_JSP);
	}

	private void executeTenGacha(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerId,
			boolean tutorialTenGacha)
			throws ServletException, IOException {

		if (!tutorialTenGacha
				&& !consumeGachaCost(
						request,
						response,
						playerId,
						TEN_GACHA_COUNT,
						TEN_GACHA_GOLD_COST,
						MESSAGE_TEN_COST_SHORTAGE)) {

			return;
		}

		GachaDAO gachaDAO = new GachaDAO();
		List<MonsterMaster> resultList = gachaDAO.executeTenGacha();

		if (resultList == null
				|| resultList.isEmpty()) {

			forwardGachaTopWithMessage(
					request,
					response,
					playerId,
					MESSAGE_GACHA_FAILED);
			return;
		}

		List<Character> genderList = registerTenGachaResults(
				request,
				response,
				playerId,
				resultList);

		if (genderList == null) {
			return;
		}

		HttpSession session = request.getSession();

		session.setAttribute(
				MONSTER_LIST,
				resultList);

		session.setAttribute(
				GENDER_LIST,
				genderList);

		session.setAttribute(
				GACHA_MODE,
				MODE_TEN);

		session.removeAttribute(NEW_PLAYER);

		response.sendRedirect(GACHA_LOADING_JSP);
	}

	private boolean consumeGachaCost(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerId,
			int ticketCost,
			int goldCost,
			String shortageMessage)
			throws ServletException, IOException {

		ItemBoxDAO itemBoxDAO = new ItemBoxDAO();
		PlayerDAO playerDAO = new PlayerDAO();

		if (itemBoxDAO.getMonsterTicketCount(playerId) >= ticketCost) {
			return consumeTicket(
					request,
					response,
					playerId,
					itemBoxDAO,
					ticketCost);
		}

		if (playerDAO.getGold(playerId) >= goldCost) {
			return consumeGold(
					request,
					response,
					playerId,
					playerDAO,
					goldCost);
		}

		forwardGachaTopWithMessage(
				request,
				response,
				playerId,
				shortageMessage);

		return false;
	}

	private boolean consumeTicket(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerId,
			ItemBoxDAO itemBoxDAO,
			int ticketCost)
			throws ServletException, IOException {

		if (itemBoxDAO.useItem(
				playerId,
				MONSTER_TICKET_ITEM_ID,
				ticketCost)) {

			return true;
		}

		forwardGachaTopWithMessage(
				request,
				response,
				playerId,
				MESSAGE_TICKET_CONSUME_FAILED);

		return false;
	}

	private boolean consumeGold(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerId,
			PlayerDAO playerDAO,
			int goldCost)
			throws ServletException, IOException {

		if (playerDAO.useGold(
				playerId,
				goldCost)) {

			return true;
		}

		forwardGachaTopWithMessage(
				request,
				response,
				playerId,
				MESSAGE_GOLD_CONSUME_FAILED);

		return false;
	}

	private char registerGachaResult(
			int playerId,
			MonsterMaster monster,
			int historyType) {

		MonsterboxDAO monsterboxDAO = new MonsterboxDAO();

		char gender = monsterboxDAO.addMonster(
				playerId,
				monster.getMonsterId());

		if (gender == ADD_MONSTER_FAILED) {
			return ADD_MONSTER_FAILED;
		}

		new MonsterBookDAO()
				.registerMonster(
						playerId,
						monster.getMonsterId());

		new GachaHistoryDAO()
				.insert(
						playerId,
						historyType,
						monster.getMonsterId());

		return gender;
	}

	private List<Character> registerTenGachaResults(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerId,
			List<MonsterMaster> resultList)
			throws ServletException, IOException {

		MonsterboxDAO monsterboxDAO = new MonsterboxDAO();
		MonsterBookDAO monsterBookDAO = new MonsterBookDAO();
		GachaHistoryDAO gachaHistoryDAO = new GachaHistoryDAO();

		List<Character> genderList = new ArrayList<>();

		for (MonsterMaster monster : resultList) {

			if (monster == null) {
				continue;
			}

			char gender = monsterboxDAO.addMonster(
					playerId,
					monster.getMonsterId());

			if (gender == ADD_MONSTER_FAILED) {
				forwardGachaTopWithMessage(
						request,
						response,
						playerId,
						MESSAGE_MONSTER_REGISTER_ERROR);
				return null;
			}

			monsterBookDAO.registerMonster(
					playerId,
					monster.getMonsterId());

			genderList.add(gender);

			gachaHistoryDAO.insert(
					playerId,
					HISTORY_TYPE_TEN,
					monster.getMonsterId());
		}

		return genderList;
	}
}