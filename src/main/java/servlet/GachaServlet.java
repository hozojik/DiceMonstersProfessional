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

	private void setPlayerInfo(HttpServletRequest request, int playerID) {

		PlayerDAO playerDAO = new PlayerDAO();
		ItemBoxDAO itemBoxDAO = new ItemBoxDAO();

		request.setAttribute(
				"gold",
				playerDAO.getGold(playerID));

		request.setAttribute(
				"ticketCount",
				itemBoxDAO.getMonsterTicketCount(playerID));
	}

	private void handleError(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerID,
			String message)
			throws ServletException, IOException {

		setPlayerInfo(
				request,
				playerID);

		HttpSession session = request.getSession(false);

		if (session != null) {

			request.setAttribute(
					"newPlayer",
					session.getAttribute(
							"newPlayer"));
		}

		request.setAttribute(
				"message",
				message);

		request.getRequestDispatcher(
				"/gacha/gachaTop.jsp")
				.forward(
						request,
						response);
	}

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		Player player = (Player) session.getAttribute(
				"loginPlayer");

		if (player != null) {

			setPlayerInfo(
					request,
					player.getPlayerId());
		}

		Boolean newPlayer = (Boolean) session.getAttribute(
				"newPlayer");

		request.setAttribute(
				"newPlayer",
				newPlayer);

		request.getRequestDispatcher(
				"/gacha/gachaTop.jsp")
				.forward(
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

		Player player = (Player) session.getAttribute("loginPlayer");

		if (player == null) {
			response.sendRedirect("LoginServlet");
			return;
		}

		int playerID = player.getPlayerId();

		String mode = request.getParameter("mode");

		if (mode == null) {
			response.sendRedirect("GachaServlet");
			return;
		}

		Boolean newPlayer = (Boolean) session.getAttribute(
				"newPlayer");

		if (Boolean.TRUE.equals(newPlayer)
				&& !"ten".equals(mode)) {

			handleError(
					request,
					response,
					playerID,
					"チュートリアル中は10連ガチャを引いてください");

			return;

		}

		try {

			if ("single".equals(mode)) {

				executeSingleGacha(
						request,
						response,
						playerID);

			} else if ("ten".equals(mode)) {

				executeTenGacha(
						request,
						response,
						playerID);

			} else {

				response.sendRedirect(
						"GachaServlet");
			}

		} catch (Exception e) {

			e.printStackTrace();

			handleError(
					request,
					response,
					playerID,
					"システムエラーが発生しました");
		}
	}

	private void executeSingleGacha(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerID)
			throws ServletException, IOException {

		ItemBoxDAO itemDAO = new ItemBoxDAO();

		PlayerDAO playerDAO = new PlayerDAO();

		if (itemDAO.getMonsterTicketCount(playerID) > 0) {

			if (!itemDAO.useItem(
					playerID,
					5,
					1)) {

				handleError(
						request,
						response,
						playerID,
						"モンスターガチャ券の消費に失敗しました");

				return;
			}

		} else if (playerDAO.getGold(playerID) >= 1000) {

			if (!playerDAO.useGold(
					playerID,
					1000)) {

				handleError(
						request,
						response,
						playerID,
						"ゴールド消費に失敗しました");

				return;
			}

		} else {

			handleError(
					request,
					response,
					playerID,
					"モンスターガチャ券または1000Gが必要です");

			return;
		}

		GachaDAO gachaDAO = new GachaDAO();

		MonsterMaster resultMonster = gachaDAO.executeGacha();

		if (resultMonster == null) {

			handleError(
					request,
					response,
					playerID,
					"抽選処理に失敗しました");

			return;
		}

		MonsterboxDAO monsterDAO = new MonsterboxDAO();

		char gender = monsterDAO.addMonster(
				playerID,
				resultMonster.getMonsterId());

		if (gender == '\0') {

			handleError(
					request,
					response,
					playerID,
					"モンスター登録に失敗しました");

			return;
		}

		new MonsterBookDAO()
				.registerMonster(
						playerID,
						resultMonster.getMonsterId());

		new GachaHistoryDAO()
				.insert(
						playerID,
						1,
						resultMonster.getMonsterId());

		HttpSession session = request.getSession();

		session.setAttribute(
				"monster",
				resultMonster);

		session.setAttribute(
				"gender",
				gender);

		session.setAttribute(
				"gachaMode",
				"single");

		response.sendRedirect(
				"gacha/gachaLoading.jsp");
	}

	private void executeTenGacha(
			HttpServletRequest request,
			HttpServletResponse response,
			int playerID)
			throws ServletException, IOException {

		ItemBoxDAO itemDAO = new ItemBoxDAO();

		PlayerDAO playerDAO = new PlayerDAO();

		if (itemDAO.getMonsterTicketCount(playerID) >= 10) {

			if (!itemDAO.useItem(
					playerID,
					5,
					10)) {

				handleError(
						request,
						response,
						playerID,
						"モンスターガチャ券の消費に失敗しました");

				return;
			}

		} else if (playerDAO.getGold(playerID) >= 10000) {

			if (!playerDAO.useGold(
					playerID,
					10000)) {

				handleError(
						request,
						response,
						playerID,
						"ゴールド消費に失敗しました");

				return;
			}

		} else {

			handleError(
					request,
					response,
					playerID,
					"モンスターガチャ券10枚または10000Gが必要です");

			return;
		}

		GachaDAO gachaDAO = new GachaDAO();

		List<MonsterMaster> resultList = gachaDAO.executeTenGacha();

		if (resultList == null
				|| resultList.isEmpty()) {

			handleError(
					request,
					response,
					playerID,
					"抽選処理に失敗しました");

			return;
		}

		MonsterboxDAO monsterDAO = new MonsterboxDAO();

		MonsterBookDAO bookDao = new MonsterBookDAO();

		GachaHistoryDAO historyDAO = new GachaHistoryDAO();

		List<Character> genderList = new ArrayList<>();

		for (MonsterMaster monster : resultList) {

			if (monster != null) {

				char gender = monsterDAO.addMonster(
						playerID,
						monster.getMonsterId());

				if (gender == '\0') {

					handleError(
							request,
							response,
							playerID,
							"モンスター登録中にエラーが発生しました");

					return;
				}

				bookDao.registerMonster(
						playerID,
						monster.getMonsterId());

				genderList.add(gender);

				historyDAO.insert(
						playerID,
						2,
						monster.getMonsterId());
			}
		}

		HttpSession session = request.getSession();

		session.setAttribute(
				"monsterList",
				resultList);

		session.setAttribute(
				"genderList",
				genderList);

		session.setAttribute(
				"gachaMode",
				"ten");

		session.removeAttribute(
				"newPlayer");

		response.sendRedirect(
				"gacha/gachaLoading.jsp");
	}

}
