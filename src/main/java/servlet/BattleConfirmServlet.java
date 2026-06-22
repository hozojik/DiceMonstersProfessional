package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.battle.BattleService;
import model.battle.BattleSession;

@WebServlet("/BattleConfirmServlet")
public class BattleConfirmServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();

		String monsterBoxIdStr = request.getParameter("monsterBoxId");

		if (monsterBoxIdStr == null || monsterBoxIdStr.isBlank()) {
			session.setAttribute(
					"errorMessage",
					"モンスターが選択されていません。");
			response.sendRedirect("BattleTopServlet");
			return;
		}

		int monsterBoxId;

		try {
			monsterBoxId = Integer.parseInt(monsterBoxIdStr);
		} catch (NumberFormatException e) {
			session.setAttribute(
					"errorMessage",
					"モンスター情報が不正です。");
			response.sendRedirect("BattleTopServlet");
			return;
		}

		BattleService battleService = new BattleService();

		BattleSession battleSession =
				battleService.startBattle(monsterBoxId);

		if (battleSession == null
				|| battleSession.isFinished()
				|| battleSession.getPlayerMonster() == null
				|| battleSession.getEnemyMonster() == null) {

			String message = "バトルを開始できませんでした。";

			if (battleSession != null
					&& battleSession.getBattleLog() != null
					&& !battleSession.getBattleLog().isEmpty()) {

				message = battleSession.getBattleLog().get(0);
			}

			session.setAttribute("errorMessage", message);
			session.removeAttribute("battleSession");

			response.sendRedirect("BattleTopServlet");
			return;
		}

		session.setAttribute("battleSession", battleSession);

		response.sendRedirect("BattleConfirmServlet");
	}

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		BattleSession battleSession =
				(BattleSession) session.getAttribute("battleSession");

		if (battleSession == null
				|| battleSession.getPlayerMonster() == null
				|| battleSession.getEnemyMonster() == null) {

			session.removeAttribute("battleSession");
			response.sendRedirect("BattleTopServlet");
			return;
		}

		request.getRequestDispatcher("/WEB-INF/battleConfirm.jsp")
				.forward(request, response);
	}
}