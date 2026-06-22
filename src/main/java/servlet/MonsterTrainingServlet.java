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

import dao.ItemBoxDAO;
import dao.MonsterboxDAO;
import model.ItemBox;
import model.KozinMonster;
import model.MonsterLevelResult;
import model.MonsterLevelUtil;
import model.Player;

@WebServlet("/MonsterTrainingServlet")
public class MonsterTrainingServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null) {
			response.sendRedirect(request.getContextPath() + "/LoginServlet");
			return;
		}

		Player loginPlayer = (Player) session.getAttribute("loginPlayer");

		if (loginPlayer == null) {
			response.sendRedirect(request.getContextPath() + "/LoginServlet");
			return;
		}

		int playerId = loginPlayer.getPlayerId();

		String monsterBoxIdParam = request.getParameter("monsterBoxId");

		if (monsterBoxIdParam == null || monsterBoxIdParam.isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/MonsterListServlet");
			return;
		}

		int monsterBoxId;

		try {
			monsterBoxId = Integer.parseInt(monsterBoxIdParam);
		} catch (NumberFormatException e) {
			response.sendRedirect(request.getContextPath() + "/MonsterListServlet");
			return;
		}

		MonsterboxDAO monsterDao = new MonsterboxDAO();
		KozinMonster monster = monsterDao.findTrainingMonster(monsterBoxId, playerId);

		if (monster == null) {
			response.sendRedirect(request.getContextPath() + "/MonsterListServlet");
			return;
		}

		ItemBoxDAO itemDao = new ItemBoxDAO();
		List<ItemBox> itemList = itemDao.findTrainingItems(playerId);

		request.setAttribute("monster", monster);
		request.setAttribute("itemList", itemList);

		String successMsg = (String) session.getAttribute("successMsg");
		String errorMsg = (String) session.getAttribute("errorMsg");

		if (successMsg != null) {
			request.setAttribute("successMsg", successMsg);
			session.removeAttribute("successMsg");
		}

		if (errorMsg != null) {
			request.setAttribute("errorMsg", errorMsg);
			session.removeAttribute("errorMsg");
		}

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/monsterTraining.jsp");

		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession(false);

		if (session == null) {
			response.sendRedirect(request.getContextPath() + "/LoginServlet");
			return;
		}

		Player loginPlayer = (Player) session.getAttribute("loginPlayer");

		if (loginPlayer == null) {
			response.sendRedirect(request.getContextPath() + "/LoginServlet");
			return;
		}

		int playerId = loginPlayer.getPlayerId();

		int monsterBoxId;
		int itemId;
		int singleItemExp;
		int quantity;

		try {
			monsterBoxId = Integer.parseInt(request.getParameter("monsterBoxId"));
			itemId = Integer.parseInt(request.getParameter("itemId"));
			singleItemExp = Integer.parseInt(request.getParameter("itemExp"));

			String quantityParam = request.getParameter("quantity");

			if (quantityParam == null || quantityParam.isEmpty()) {
				quantity = 1;
			} else {
				quantity = Integer.parseInt(quantityParam);
			}
		} catch (NumberFormatException e) {
			session.setAttribute("errorMsg", "入力値が正しくありません。");
			response.sendRedirect(request.getContextPath() + "/MonsterListServlet");
			return;
		}

		if (quantity < 1) {
			quantity = 1;
		}

		MonsterboxDAO monsterDao = new MonsterboxDAO();
		KozinMonster monster = monsterDao.findTrainingMonster(monsterBoxId, playerId);

		if (monster == null) {
			session.setAttribute("errorMsg", "対象のモンスターが見つかりませんでした。");
			response.sendRedirect(request.getContextPath() + "/MonsterListServlet");
			return;
		}

		if (monster.getLevel() >= MonsterLevelUtil.MAX_LEVEL) {
			session.setAttribute("errorMsg", "このモンスターは既に最大レベルに達しています。");
			response.sendRedirect(request.getContextPath()
					+ "/MonsterTrainingServlet?monsterBoxId=" + monsterBoxId);
			return;
		}

		ItemBoxDAO itemDao = new ItemBoxDAO();

		boolean isProceed;

		if (itemId == 0) {
			isProceed = true;
		} else {
			isProceed = itemDao.useItem(playerId, itemId, quantity);
		}

		if (isProceed) {
			int totalGainedExp = singleItemExp * quantity;

			MonsterLevelResult result = MonsterLevelUtil.addExp(
					monster.getRank(),
					monster.getLevel(),
					monster.getExp(),
					totalGainedExp);

			monsterDao.updateMonster(
					monsterBoxId,
					result.getExp(),
					result.getLevel(),
					result.getMaxExp(),
					MonsterLevelUtil.MAX_LEVEL);

			String actionText;

			if (itemId == 0) {
				actionText = "タップ育成で経験値を " + totalGainedExp + " 獲得しました！";
			} else {
				actionText = "アイテムを " + quantity + " 個使用して、経験値を "
						+ totalGainedExp + " 獲得しました！";
			}

			if (result.isLevelUp()) {
				actionText += " Lv" + result.getBeforeLevel() + " → Lv"
						+ result.getLevel() + " にレベルアップしました！";
			}

			session.setAttribute("successMsg", actionText);
		} else {
			session.setAttribute("errorMsg", "アイテムが足りないか、使用できませんでした。");
		}

		response.sendRedirect(request.getContextPath()
				+ "/MonsterTrainingServlet?monsterBoxId=" + monsterBoxId);
	}
}