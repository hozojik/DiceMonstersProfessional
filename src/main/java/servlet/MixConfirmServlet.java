package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MixMonsterDAO;
import dao.MonsterboxDAO;
import model.KozinMonster;
import model.Player;

@WebServlet("/MixConfirmServlet")
public class MixConfirmServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final int MINIMUM_MIX_LEVEL = 10;

	private static final int MIX_NOT_FOUND = -1;

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";

	private static final String ERROR_MESSAGE_SESSION_KEY = "errorMessage";

	private static final String FIRST_MONSTER_PARAMETER = "monster1";

	private static final String SECOND_MONSTER_PARAMETER = "monster2";

	private static final String FIRST_MONSTER_ATTRIBUTE = "monster1";

	private static final String SECOND_MONSTER_ATTRIBUTE = "monster2";

	private static final String RESULT_MONSTER_ID_ATTRIBUTE = "resultMonsterId";

	private static final String RESULT_MONSTER_ATTRIBUTE = "resultMonster";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";

	private static final String MIX_MONSTER_SERVLET_PATH = "/MixMonsterServlet";

	private static final String MIX_CONFIRM_JSP_PATH = "/WEB-INF/mixConfirm.jsp";

	private static final String SAME_MONSTER_ERROR = "同じモンスターは選択できません";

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

		int firstMonsterBoxId = getRequiredIntParameter(
				request,
				FIRST_MONSTER_PARAMETER);

		int secondMonsterBoxId = getRequiredIntParameter(
				request,
				SECOND_MONSTER_PARAMETER);

		MonsterboxDAO monsterBoxDao = new MonsterboxDAO();

		if (firstMonsterBoxId == secondMonsterBoxId) {

			redirectToMixMonsterPageWithError(
					request,
					response,
					session,
					SAME_MONSTER_ERROR);

			return;
		}

		int playerId = loginPlayer.getPlayerId();

		KozinMonster firstMonster = findOwnedMonster(
				monsterBoxDao,
				firstMonsterBoxId,
				playerId);

		KozinMonster secondMonster = findOwnedMonster(
				monsterBoxDao,
				secondMonsterBoxId,
				playerId);

		if (firstMonster == null
				|| secondMonster == null) {

			redirectToMixMonsterPage(
					request,
					response);

			return;
		}

		String validationError = validateMixConditions(
				firstMonster,
				secondMonster);

		if (validationError != null) {

			redirectToMixMonsterPageWithError(
					request,
					response,
					session,
					validationError);

			return;
		}

		MixMonsterDAO mixMonsterDao = new MixMonsterDAO();

		int resultMonsterId = findResultMonsterId(
				mixMonsterDao,
				firstMonster,
				secondMonster);

		if (resultMonsterId == MIX_NOT_FOUND) {

			redirectToMixMonsterPageWithError(
					request,
					response,
					session,
					MIX_NOT_FOUND_ERROR);

			return;
		}

		KozinMonster resultMonster = findResultMonster(
				mixMonsterDao,
				firstMonster,
				secondMonster);

		setViewAttributes(
				request,
				firstMonster,
				secondMonster,
				resultMonsterId,
				resultMonster);

		forwardToMixConfirmPage(
				request,
				response);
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

	private KozinMonster findOwnedMonster(
			MonsterboxDAO monsterBoxDao,
			int monsterBoxId,
			int playerId) {

		return monsterBoxDao.findTrainingMonster(
				monsterBoxId,
				playerId);
	}

	private String validateMixConditions(
			KozinMonster firstMonster,
			KozinMonster secondMonster) {

		if (isBelowMinimumLevel(
				firstMonster,
				secondMonster)) {

			return LEVEL_ERROR;
		}

		if (hasDifferentRank(
				firstMonster,
				secondMonster)) {

			return RANK_ERROR;
		}

		if (hasSameGender(
				firstMonster,
				secondMonster)) {

			return GENDER_ERROR;
		}

		return null;
	}

	private boolean isBelowMinimumLevel(
			KozinMonster firstMonster,
			KozinMonster secondMonster) {

		return firstMonster.getLevel() < MINIMUM_MIX_LEVEL
				|| secondMonster.getLevel() < MINIMUM_MIX_LEVEL;
	}

	private boolean hasDifferentRank(
			KozinMonster firstMonster,
			KozinMonster secondMonster) {

		return firstMonster.getRank() != secondMonster.getRank();
	}

	private boolean hasSameGender(
			KozinMonster firstMonster,
			KozinMonster secondMonster) {

		return firstMonster.getGender() == secondMonster.getGender();
	}

	private int findResultMonsterId(
			MixMonsterDAO mixMonsterDao,
			KozinMonster firstMonster,
			KozinMonster secondMonster) {

		return mixMonsterDao.findResultMonsterId(
				firstMonster.getMonsterId(),
				secondMonster.getMonsterId());
	}

	private KozinMonster findResultMonster(
			MixMonsterDAO mixMonsterDao,
			KozinMonster firstMonster,
			KozinMonster secondMonster) {

		return mixMonsterDao.findResultMonster(
				firstMonster.getMonsterId(),
				secondMonster.getMonsterId());
	}

	private void setViewAttributes(
			HttpServletRequest request,
			KozinMonster firstMonster,
			KozinMonster secondMonster,
			int resultMonsterId,
			KozinMonster resultMonster) {

		request.setAttribute(
				FIRST_MONSTER_ATTRIBUTE,
				firstMonster);

		request.setAttribute(
				SECOND_MONSTER_ATTRIBUTE,
				secondMonster);

		request.setAttribute(
				RESULT_MONSTER_ID_ATTRIBUTE,
				resultMonsterId);

		request.setAttribute(
				RESULT_MONSTER_ATTRIBUTE,
				resultMonster);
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

		redirectToMixMonsterPage(
				request,
				response);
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

	private void redirectToMixMonsterPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		redirect(
				request,
				response,
				MIX_MONSTER_SERVLET_PATH);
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

	private void forwardToMixConfirmPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				MIX_CONFIRM_JSP_PATH);

		dispatcher.forward(
				request,
				response);
	}
}
