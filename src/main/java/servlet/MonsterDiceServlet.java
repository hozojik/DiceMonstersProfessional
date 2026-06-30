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

import dao.Monster_actDAO;
import dao.MonsterboxDAO;
import model.Act;
import model.KozinMonster;
import model.Player;

@WebServlet("/MonsterDiceServlet")
public class MonsterDiceServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String SESSION_LOGIN_PLAYER = "loginPlayer";

	private static final String PARAMETER_MONSTER_BOX_ID = "monsterBoxId";

	private static final String ATTRIBUTE_MONSTER = "monster";
	private static final String ATTRIBUTE_ACT_LIST = "actList";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";
	private static final String MONSTER_LIST_SERVLET_PATH = "/MonsterListServlet";
	private static final String MONSTER_DICE_PAGE_PATH = "/WEB-INF/monsterDice.jsp";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Player loginPlayer = getLoginPlayer(request);

		if (loginPlayer == null) {
			redirectTo(request, response, LOGIN_SERVLET_PATH);
			return;
		}

		String monsterBoxIdParameter = request.getParameter(
				PARAMETER_MONSTER_BOX_ID);

		if (isMonsterBoxIdMissing(monsterBoxIdParameter)) {
			redirectTo(request, response, MONSTER_LIST_SERVLET_PATH);
			return;
		}

		int monsterBoxId = Integer.parseInt(monsterBoxIdParameter);

		KozinMonster monster = findOwnedBattleMonster(
				monsterBoxId,
				loginPlayer.getPlayerId());

		if (monster == null) {
			redirectTo(request, response, MONSTER_LIST_SERVLET_PATH);
			return;
		}

		List<Act> actList = findDiceActList(monsterBoxId);

		setMonsterDiceAttributes(
				request,
				monster,
				actList);

		forwardToMonsterDicePage(request, response);
	}

	private Player getLoginPlayer(HttpServletRequest request) {

		HttpSession session = request.getSession();

		return (Player) session.getAttribute(
				SESSION_LOGIN_PLAYER);
	}

	private boolean isMonsterBoxIdMissing(
			String monsterBoxIdParameter) {

		return monsterBoxIdParameter == null
				|| monsterBoxIdParameter.isEmpty();
	}

	private KozinMonster findOwnedBattleMonster(
			int monsterBoxId,
			int playerId) {

		MonsterboxDAO monsterBoxDAO = new MonsterboxDAO();

		return monsterBoxDAO.findBattleMonster(
				monsterBoxId,
				playerId);
	}

	private List<Act> findDiceActList(int monsterBoxId) {

		Monster_actDAO monsterActDAO = new Monster_actDAO();

		return monsterActDAO.findActsForDiceView(
				monsterBoxId);
	}

	private void setMonsterDiceAttributes(
			HttpServletRequest request,
			KozinMonster monster,
			List<Act> actList) {

		request.setAttribute(
				ATTRIBUTE_MONSTER,
				monster);

		request.setAttribute(
				ATTRIBUTE_ACT_LIST,
				actList);
	}

	private void redirectTo(
			HttpServletRequest request,
			HttpServletResponse response,
			String destinationPath)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ destinationPath);
	}

	private void forwardToMonsterDicePage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				MONSTER_DICE_PAGE_PATH);

		dispatcher.forward(request, response);
	}
}