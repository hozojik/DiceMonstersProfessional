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

@WebServlet("/BattleConfirmPvPServlet")
public class BattleConfirmPvPServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		int myMonsterBoxId = Integer.parseInt(
				request.getParameter(
						"myMonsterBoxId"));

		int enemyMonsterBoxId = Integer.parseInt(
				request.getParameter(
						"enemyMonsterBoxId"));

		BattleService battleService = new BattleService();

		BattleSession battleSession = battleService.startBattlePvP(
				myMonsterBoxId,
				enemyMonsterBoxId);

		HttpSession session = request.getSession();

		session.setAttribute(
				"battleSession",
				battleSession);

		request.getRequestDispatcher(
				"/WEB-INF/battleConfirm.jsp")
				.forward(
						request,
						response);
	}
}