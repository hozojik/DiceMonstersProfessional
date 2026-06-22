package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterboxDAO;
import model.KozinMonster;
import model.Player;

@WebServlet("/MonsterDetailServlet")
public class MonsterDetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if (session == null) {
			response.sendRedirect(
					request.getContextPath() + "/LoginServlet");
			return;
		}

		Player loginPlayer = (Player) session.getAttribute("loginPlayer");

		if (loginPlayer == null) {
			response.sendRedirect(
					request.getContextPath() + "/LoginServlet");
			return;
		}

		String monsterBoxIdParam = request.getParameter("monsterBoxId");

		if (monsterBoxIdParam == null
				|| monsterBoxIdParam.isEmpty()) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterListServlet");
			return;
		}

		int monsterBoxId;

		try {
			monsterBoxId = Integer.parseInt(monsterBoxIdParam);
		} catch (NumberFormatException e) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterListServlet");
			return;
		}

		MonsterboxDAO dao = new MonsterboxDAO();

		KozinMonster monster = dao.findTrainingMonster(
				monsterBoxId,
				loginPlayer.getPlayerId());

		if (monster == null) {

		    response.sendRedirect(
		            request.getContextPath()
		                    + "/MonsterListServlet");
		    return;
		}

		String source =
		        request.getParameter(
		                "source");

		request.setAttribute(
		        "source",
		        source);

		request.setAttribute(
		        "monster",
		        monster);

		RequestDispatcher dispatcher =
		        request.getRequestDispatcher(
		                "/WEB-INF/monsterDetail.jsp");

		dispatcher.forward(
				request,
				response);
	}
}