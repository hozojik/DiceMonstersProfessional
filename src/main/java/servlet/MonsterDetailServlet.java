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

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";

	private static final String MONSTER_BOX_ID_PARAMETER = "monsterBoxId";

	private static final String SOURCE_PARAMETER = "source";

	private static final String MONSTER_LIST_SERVLET_PATH = "/MonsterListServlet";

	private static final String MONSTER_DETAIL_JSP_PATH = "/WEB-INF/monsterDetail.jsp";

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		Player loginPlayer = getLoginPlayer(
				request);

		Integer monsterBoxId = getMonsterBoxId(
				request);

		if (monsterBoxId == null) {

			redirectToMonsterList(
					request,
					response);

			return;
		}

		KozinMonster monster = findOwnedMonster(
				monsterBoxId,
				loginPlayer.getPlayerId());

		if (monster == null) {

			redirectToMonsterList(
					request,
					response);

			return;
		}

		setViewAttributes(
				request,
				monster);

		forwardToMonsterDetailPage(
				request,
				response);
	}

	private Player getLoginPlayer(
			HttpServletRequest request) {

		HttpSession session = request.getSession(
				false);

		return (Player) session.getAttribute(
				LOGIN_PLAYER_SESSION_KEY);
	}

	private Integer getMonsterBoxId(
			HttpServletRequest request) {

		String monsterBoxIdParameter = request.getParameter(
				MONSTER_BOX_ID_PARAMETER);

		if (monsterBoxIdParameter == null
				|| monsterBoxIdParameter.isEmpty()) {

			return null;
		}

		try {

			return Integer.parseInt(
					monsterBoxIdParameter);

		} catch (NumberFormatException e) {

			return null;
		}
	}

	private KozinMonster findOwnedMonster(
			int monsterBoxId,
			int playerId) {

		MonsterboxDAO monsterboxDao = new MonsterboxDAO();

		return monsterboxDao.findTrainingMonster(
				monsterBoxId,
				playerId);
	}

	private void setViewAttributes(
			HttpServletRequest request,
			KozinMonster monster) {

		String source = request.getParameter(
				SOURCE_PARAMETER);

		request.setAttribute(
				"source",
				source);

		request.setAttribute(
				"monster",
				monster);
	}

	private void redirectToMonsterList(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ MONSTER_LIST_SERVLET_PATH);
	}

	private void forwardToMonsterDetailPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				MONSTER_DETAIL_JSP_PATH);

		dispatcher.forward(
				request,
				response);
	}
}