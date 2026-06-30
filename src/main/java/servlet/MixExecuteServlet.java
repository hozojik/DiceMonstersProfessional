package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterBookDAO;
import dao.Monster_actDAO;
import dao.MonsterboxDAO;
import model.Player;

@WebServlet("/MixExecuteServlet")
public class MixExecuteServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";

	private static final String FIRST_MONSTER_BOX_ID_PARAMETER = "monsterBoxId1";

	private static final String SECOND_MONSTER_BOX_ID_PARAMETER = "monsterBoxId2";

	private static final String RESULT_MONSTER_ID_PARAMETER = "resultMonsterId";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";

	private static final String MONSTER_DETAIL_SERVLET_PATH = "/MonsterDetailServlet";

	private static final String MONSTER_BOX_ID_QUERY_PARAMETER = "monsterBoxId";

	private static final String SOURCE_QUERY_PARAMETER = "source";

	private static final String MIX_SOURCE_VALUE = "mix";

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(
				false);

		Player loginPlayer = getLoginPlayer(
				session);

		if (loginPlayer == null) {

			redirectToLogin(
					request,
					response);

			return;
		}

		int firstMaterialMonsterBoxId = getRequiredIntParameter(
				request,
				FIRST_MONSTER_BOX_ID_PARAMETER);

		int secondMaterialMonsterBoxId = getRequiredIntParameter(
				request,
				SECOND_MONSTER_BOX_ID_PARAMETER);

		int resultMonsterId = getRequiredIntParameter(
				request,
				RESULT_MONSTER_ID_PARAMETER);

		int playerId = loginPlayer.getPlayerId();

		MonsterboxDAO monsterBoxDao = new MonsterboxDAO();

		Monster_actDAO monsterActDao = new Monster_actDAO();

		MonsterBookDAO monsterBookDao = new MonsterBookDAO();

		int newMonsterBoxId = executeMix(
				monsterBoxDao,
				monsterActDao,
				monsterBookDao,
				playerId,
				firstMaterialMonsterBoxId,
				secondMaterialMonsterBoxId,
				resultMonsterId);

		redirectToNewMonsterDetail(
				request,
				response,
				newMonsterBoxId);
	}

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doPost(
				request,
				response);
	}

	private Player getLoginPlayer(
			HttpSession session) {

		if (session == null) {
			return null;
		}

		return (Player) session.getAttribute(
				LOGIN_PLAYER_SESSION_KEY);
	}

	private int getRequiredIntParameter(
			HttpServletRequest request,
			String parameterName) {

		String parameterValue = request.getParameter(
				parameterName);

		return Integer.parseInt(
				parameterValue);
	}

	private int executeMix(
			MonsterboxDAO monsterBoxDao,
			Monster_actDAO monsterActDao,
			MonsterBookDAO monsterBookDao,
			int playerId,
			int firstMaterialMonsterBoxId,
			int secondMaterialMonsterBoxId,
			int resultMonsterId) {

		addResultMonster(
				monsterBoxDao,
				monsterBookDao,
				playerId,
				resultMonsterId);

		deleteMaterialMonsterActions(
				monsterActDao,
				firstMaterialMonsterBoxId,
				secondMaterialMonsterBoxId);

		deleteMaterialMonsters(
				monsterBoxDao,
				playerId,
				firstMaterialMonsterBoxId,
				secondMaterialMonsterBoxId);

		return monsterBoxDao.getLatestMonsterBoxId(
				playerId,
				resultMonsterId);
	}

	private void addResultMonster(
			MonsterboxDAO monsterBoxDao,
			MonsterBookDAO monsterBookDao,
			int playerId,
			int resultMonsterId) {

		monsterBoxDao.addMonster(
				playerId,
				resultMonsterId);

		monsterBookDao.registerMonster(
				playerId,
				resultMonsterId);
	}

	private void deleteMaterialMonsterActions(
			Monster_actDAO monsterActDao,
			int firstMaterialMonsterBoxId,
			int secondMaterialMonsterBoxId) {

		monsterActDao.deleteByMonsterBoxId(
				firstMaterialMonsterBoxId);

		monsterActDao.deleteByMonsterBoxId(
				secondMaterialMonsterBoxId);
	}

	private void deleteMaterialMonsters(
			MonsterboxDAO monsterBoxDao,
			int playerId,
			int firstMaterialMonsterBoxId,
			int secondMaterialMonsterBoxId) {

		monsterBoxDao.deleteMonster(
				firstMaterialMonsterBoxId,
				playerId);

		monsterBoxDao.deleteMonster(
				secondMaterialMonsterBoxId,
				playerId);
	}

	private void redirectToLogin(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ LOGIN_SERVLET_PATH);
	}

	private void redirectToNewMonsterDetail(
			HttpServletRequest request,
			HttpServletResponse response,
			int newMonsterBoxId)
			throws IOException {

		String redirectUrl = request.getContextPath()
				+ MONSTER_DETAIL_SERVLET_PATH
				+ "?"
				+ MONSTER_BOX_ID_QUERY_PARAMETER
				+ "="
				+ newMonsterBoxId
				+ "&"
				+ SOURCE_QUERY_PARAMETER
				+ "="
				+ MIX_SOURCE_VALUE;

		response.sendRedirect(
				redirectUrl);
	}
}
