package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Player;
import model.battle.BattleSession;

@WebServlet("/BattleConfirmBackServlet")
public class BattleConfirmBackServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session =
				request.getSession(false);

		if (session == null) {
			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");
			return;
		}

		Player loginPlayer =
				(Player) session.getAttribute("loginPlayer");

		if (loginPlayer == null) {
			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");
			return;
		}

		BattleSession battleSession =
				(BattleSession) session.getAttribute("battleSession");

		if (battleSession == null
				|| battleSession.getPlayerMonster() == null
				|| battleSession.getEnemyMonster() == null) {

			session.removeAttribute("battleSession");

			response.sendRedirect(
					request.getContextPath()
							+ "/BattleTopServlet");
			return;
		}

		if (battleSession.isFinished()) {
			response.sendRedirect(
					request.getContextPath()
							+ "/BattleResultServlet");
			return;
		}

		request.getRequestDispatcher(
				"/WEB-INF/battleConfirm.jsp")
				.forward(
						request,
						response);
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}