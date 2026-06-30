package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MixMonsterDAO;
import dao.MonsterBookDAO;
import dao.Monster_actDAO;
import dao.MonsterboxDAO;
import model.KozinMonster;
import model.Player;

@WebServlet("/MixExecuteServlet")
public class MixExecuteServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final int MINIMUM_MIX_LEVEL = 10;

	private static final int MIX_NOT_FOUND = -1;

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";

	private static final String ERROR_MESSAGE_SESSION_KEY = "errorMessage";

	private static final String FIRST_MONSTER_BOX_ID_PARAMETER = "monsterBoxId1";

	private static final String SECOND_MONSTER_BOX_ID_PARAMETER = "monsterBoxId2";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";

	private static final String MIX_MONSTER_SERVLET_PATH = "/MixMonsterServlet";

	private static final String MONSTER_DETAIL_SERVLET_PATH = "/MonsterDetailServlet";

	private static final String MONSTER_BOX_ID_QUERY_PARAMETER = "monsterBoxId";

	private static final String SOURCE_QUERY_PARAMETER = "source";

	private static final String MIX_SOURCE_VALUE = "mix";

	private static final String SAME_MONSTER_ERROR = "同じモンスターは選択できません";

	private static final String MONSTER_NOT_FOUND_ERROR = "選択したモンスターを確認できません";

	private static final String LEVEL_ERROR = "レベル10以上のモンスターが必要です";

	private static final String RANK_ERROR = "同じランク同士でのみ配合できます";

	private static final String GENDER_ERROR = "異性同士でのみ配合できます";

	private static final String MIX_NOT_FOUND_ERROR = "この組み合わせでは配合できません";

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

		if (firstMaterialMonsterBoxId == secondMaterialMonsterBoxId) {

			redirectToMixMonsterPageWithError(
					request,
					response,
					session,
					SAME_MONSTER_ERROR);

			return;
		}

		int playerId = loginPlayer.getPlayerId();

		MonsterboxDAO monsterBoxDao = new MonsterboxDAO();

		KozinMonster firstMaterialMonster = findOwnedMonster(
				monsterBoxDao,
				firstMaterialMonsterBoxId,
				playerId);

		KozinMonster secondMaterialMonster = findOwnedMonster(
				monsterBoxDao,
				secondMaterialMonsterBoxId,
				playerId);

		String validationErrorMessage = validateMaterialMonsters(
				firstMaterialMonster,
				secondMaterialMonster);

		if (validationErrorMessage != null) {

			redirectToMixMonsterPageWithError(
					request,
					response,
					session,
					validationErrorMessage);

			return;
		}

		MixMonsterDAO mixMonsterDao = new MixMonsterDAO();

		int resultMonsterId = findResultMonsterId(
				mixMonsterDao,
				firstMaterialMonster,
				secondMaterialMonster);

		if (resultMonsterId == MIX_NOT_FOUND) {

			redirectToMixMonsterPageWithError(
					request,
					response,
					session,
					MIX_NOT_FOUND_ERROR);

			return;
		}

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
			throws IOException {

		response.setHeader(
				"Allow",
				"POST");

		response.sendError(
				HttpServletResponse.SC_METHOD_NOT_ALLOWED);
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

	private KozinMonster findOwnedMonster(
			MonsterboxDAO monsterBoxDao,
			int monsterBoxId,
			int playerId) {

		return monsterBoxDao.findTrainingMonster(
				monsterBoxId,
				playerId);
	}

	private String validateMaterialMonsters(
			KozinMonster firstMaterialMonster,
			KozinMonster secondMaterialMonster) {

		if (firstMaterialMonster == null
				|| secondMaterialMonster == null) {

			return MONSTER_NOT_FOUND_ERROR;
		}

		if (isBelowMinimumMixLevel(
				firstMaterialMonster,
				secondMaterialMonster)) {

			return LEVEL_ERROR;
		}

		if (hasDifferentRank(
				firstMaterialMonster,
				secondMaterialMonster)) {

			return RANK_ERROR;
		}

		if (hasSameGender(
				firstMaterialMonster,
				secondMaterialMonster)) {

			return GENDER_ERROR;
		}

		return null;
	}

	private boolean isBelowMinimumMixLevel(
			KozinMonster firstMaterialMonster,
			KozinMonster secondMaterialMonster) {

		return firstMaterialMonster.getLevel() < MINIMUM_MIX_LEVEL
				|| secondMaterialMonster.getLevel() < MINIMUM_MIX_LEVEL;
	}

	private boolean hasDifferentRank(
			KozinMonster firstMaterialMonster,
			KozinMonster secondMaterialMonster) {

		return firstMaterialMonster.getRank() != secondMaterialMonster.getRank();
	}

	private boolean hasSameGender(
			KozinMonster firstMaterialMonster,
			KozinMonster secondMaterialMonster) {

		return firstMaterialMonster.getGender() == secondMaterialMonster.getGender();
	}

	private int findResultMonsterId(
			MixMonsterDAO mixMonsterDao,
			KozinMonster firstMaterialMonster,
			KozinMonster secondMaterialMonster) {

		return mixMonsterDao.findResultMonsterId(
				firstMaterialMonster.getMonsterId(),
				secondMaterialMonster.getMonsterId());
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
				playerId,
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
			int playerId,
			int firstMaterialMonsterBoxId,
			int secondMaterialMonsterBoxId) {

		monsterActDao.deleteByMonsterBoxId(
				firstMaterialMonsterBoxId,
				playerId);

		monsterActDao.deleteByMonsterBoxId(
				secondMaterialMonsterBoxId,
				playerId);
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

	private void redirectToMixMonsterPageWithError(
			HttpServletRequest request,
			HttpServletResponse response,
			HttpSession session,
			String errorMessage)
			throws IOException {

		session.setAttribute(
				ERROR_MESSAGE_SESSION_KEY,
				errorMessage);

		redirect(
				request,
				response,
				MIX_MONSTER_SERVLET_PATH);
	}

	private void redirectToLogin(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		redirect(
				request,
				response,
				LOGIN_SERVLET_PATH);
	}

	private void redirect(
			HttpServletRequest request,
			HttpServletResponse response,
			String destinationPath)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ destinationPath);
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
