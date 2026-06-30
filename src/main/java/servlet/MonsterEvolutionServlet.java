package servlet;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.MonsterEvolutionDAO;
import dao.MonsterEvolutionDAO.EvolutionRequirement;
import dao.MonsterEvolutionDAO.EvolutionResult;
import dao.MonsterboxDAO;
import model.KozinMonster;

@WebServlet("/MonsterEvolutionServlet")
public class MonsterEvolutionServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final int EVOLUTION_STONE_ITEM_ID = 1;
	private static final int FIRST_NON_EVOLVABLE_RANK = 4;

	private static final String PLAYER_ID_SESSION_KEY = "playerId";
	private static final String ERROR_MESSAGE_SESSION_KEY = "errorMsg";
	private static final String CSRF_TOKEN_SESSION_KEY = "monsterEvolutionCsrfToken";

	private static final String MONSTER_BOX_ID_PARAMETER = "monsterBoxId";
	private static final String CSRF_TOKEN_PARAMETER = "csrfToken";

	private static final String MONSTER_ATTRIBUTE = "monster";
	private static final String EVOLUTION_STONE_COUNT_ATTRIBUTE = "evolutionStoneCount";
	private static final String REQUIRED_ITEM_COUNT_ATTRIBUTE = "requiredItemCount";
	private static final String NEXT_RANK_ATTRIBUTE = "nextRank";
	private static final String CSRF_TOKEN_ATTRIBUTE = "csrfToken";

	private static final String LOGIN_JSP_PATH = "/login.jsp";
	private static final String MONSTER_LIST_SERVLET_PATH = "/MonsterListServlet";
	private static final String MONSTER_DETAIL_SERVLET_PATH = "/MonsterDetailServlet";
	private static final String MONSTER_EVOLUTION_SERVLET_PATH = "/MonsterEvolutionServlet";
	private static final String EVOLUTION_CONFIRM_JSP_PATH = "/WEB-INF/evolutionConfirm.jsp";

	private static final String INVALID_REQUEST_ERROR = "不正なリクエストです";
	private static final String LEVEL_SHORTAGE_ERROR = "レベルが不足しています";
	private static final String STONE_SHORTAGE_ERROR = "進化石が不足しています";
	private static final String EVOLUTION_DESTINATION_NOT_FOUND_ERROR = "進化先が存在しません";
	private static final String EVOLUTION_FAILED_ERROR = "進化に失敗しました";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Integer playerId = getPlayerId(session);

		if (playerId == null) {
			redirect(request, response, LOGIN_JSP_PATH);
			return;
		}

		Integer monsterBoxId = getOptionalIntParameter(request, MONSTER_BOX_ID_PARAMETER);

		if (monsterBoxId == null) {
			redirect(request, response, MONSTER_LIST_SERVLET_PATH);
			return;
		}

		MonsterboxDAO monsterBoxDao = new MonsterboxDAO();
		KozinMonster evolutionTargetMonster = monsterBoxDao.findTrainingMonster(monsterBoxId, playerId);

		if (evolutionTargetMonster == null) {
			redirect(request, response, MONSTER_LIST_SERVLET_PATH);
			return;
		}

		if (evolutionTargetMonster.getRank() >= FIRST_NON_EVOLVABLE_RANK) {
			redirectToMonsterDetail(request, response, monsterBoxId);
			return;
		}

		EvolutionRequirement requirement = MonsterEvolutionDAO.getRequirement(evolutionTargetMonster.getRank());

		if (requirement == null) {
			redirectToMonsterDetail(request, response, monsterBoxId);
			return;
		}

		ItemBoxDAO itemBoxDao = new ItemBoxDAO();
		int evolutionStoneCount = itemBoxDao.getQuantity(playerId, EVOLUTION_STONE_ITEM_ID);

		moveErrorMessageToRequest(request, session);

		setEvolutionPageAttributes(
				request,
				evolutionTargetMonster,
				evolutionStoneCount,
				requirement.getRequiredItemCount());

		createCsrfToken(request, session);
		forwardToEvolutionConfirmPage(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Integer playerId = getPlayerId(session);

		if (playerId == null) {
			redirect(request, response, LOGIN_JSP_PATH);
			return;
		}

		Integer monsterBoxId = getOptionalIntParameter(request, MONSTER_BOX_ID_PARAMETER);

		if (monsterBoxId == null) {
			redirect(request, response, MONSTER_LIST_SERVLET_PATH);
			return;
		}

		if (!isValidCsrfToken(request, session)) {
			redirectToEvolutionPageWithError(
					request,
					response,
					session,
					monsterBoxId,
					INVALID_REQUEST_ERROR);
			return;
		}

		MonsterEvolutionDAO evolutionDao = new MonsterEvolutionDAO();
		EvolutionResult result = evolutionDao.evolve(playerId, monsterBoxId);

		handleEvolutionResult(
				request,
				response,
				session,
				monsterBoxId,
				result);
	}

	private void handleEvolutionResult(
			HttpServletRequest request,
			HttpServletResponse response,
			HttpSession session,
			int monsterBoxId,
			EvolutionResult result)
			throws IOException {

		switch (result) {
		case SUCCESS:
			redirectToEvolvedMonsterDetail(request, response, monsterBoxId);
			break;

		case MONSTER_NOT_FOUND:
		case NOT_EVOLVABLE:
			redirect(request, response, MONSTER_LIST_SERVLET_PATH);
			break;

		case LEVEL_SHORTAGE:
			redirectToEvolutionPageWithError(
					request,
					response,
					session,
					monsterBoxId,
					LEVEL_SHORTAGE_ERROR);
			break;

		case STONE_SHORTAGE:
			redirectToEvolutionPageWithError(
					request,
					response,
					session,
					monsterBoxId,
					STONE_SHORTAGE_ERROR);
			break;

		case EVOLUTION_DESTINATION_NOT_FOUND:
			redirectToEvolutionPageWithError(
					request,
					response,
					session,
					monsterBoxId,
					EVOLUTION_DESTINATION_NOT_FOUND_ERROR);
			break;

		default:
			redirectToEvolutionPageWithError(
					request,
					response,
					session,
					monsterBoxId,
					EVOLUTION_FAILED_ERROR);
			break;
		}
	}

	private Integer getPlayerId(HttpSession session) {

		if (session == null) {
			return null;
		}

		return (Integer) session.getAttribute(PLAYER_ID_SESSION_KEY);
	}

	private Integer getOptionalIntParameter(
			HttpServletRequest request,
			String parameterName) {

		String parameterValue = request.getParameter(parameterName);

		if (parameterValue == null || parameterValue.isEmpty()) {
			return null;
		}

		try {
			return Integer.parseInt(parameterValue);

		} catch (NumberFormatException e) {
			return null;
		}
	}

	private void createCsrfToken(
			HttpServletRequest request,
			HttpSession session) {

		String csrfToken = UUID.randomUUID().toString();

		session.setAttribute(CSRF_TOKEN_SESSION_KEY, csrfToken);
		request.setAttribute(CSRF_TOKEN_ATTRIBUTE, csrfToken);
	}

	private boolean isValidCsrfToken(
			HttpServletRequest request,
			HttpSession session) {

		String sessionToken = (String) session.getAttribute(CSRF_TOKEN_SESSION_KEY);

		String requestToken = request.getParameter(CSRF_TOKEN_PARAMETER);

		if (sessionToken == null
				|| requestToken == null
				|| !sessionToken.equals(requestToken)) {

			return false;
		}

		session.removeAttribute(CSRF_TOKEN_SESSION_KEY);
		return true;
	}

	private void moveErrorMessageToRequest(
			HttpServletRequest request,
			HttpSession session) {

		String errorMessage = (String) session.getAttribute(ERROR_MESSAGE_SESSION_KEY);

		if (errorMessage == null) {
			return;
		}

		request.setAttribute(ERROR_MESSAGE_SESSION_KEY, errorMessage);
		session.removeAttribute(ERROR_MESSAGE_SESSION_KEY);
	}

	private void setEvolutionPageAttributes(
			HttpServletRequest request,
			KozinMonster evolutionTargetMonster,
			int evolutionStoneCount,
			int requiredItemCount) {

		request.setAttribute(
				MONSTER_ATTRIBUTE,
				evolutionTargetMonster);

		request.setAttribute(
				EVOLUTION_STONE_COUNT_ATTRIBUTE,
				evolutionStoneCount);

		request.setAttribute(
				REQUIRED_ITEM_COUNT_ATTRIBUTE,
				requiredItemCount);

		request.setAttribute(
				NEXT_RANK_ATTRIBUTE,
				evolutionTargetMonster.getRank() + 1);
	}

	private void redirectToEvolutionPageWithError(
			HttpServletRequest request,
			HttpServletResponse response,
			HttpSession session,
			int monsterBoxId,
			String errorMessage)
			throws IOException {

		session.setAttribute(ERROR_MESSAGE_SESSION_KEY, errorMessage);
		redirectToEvolutionPage(request, response, monsterBoxId);
	}

	private void redirectToEvolutionPage(
			HttpServletRequest request,
			HttpServletResponse response,
			int monsterBoxId)
			throws IOException {

		String destinationPath = MONSTER_EVOLUTION_SERVLET_PATH
				+ "?"
				+ MONSTER_BOX_ID_PARAMETER
				+ "="
				+ monsterBoxId;

		redirect(request, response, destinationPath);
	}

	private void redirectToMonsterDetail(
			HttpServletRequest request,
			HttpServletResponse response,
			int monsterBoxId)
			throws IOException {

		String destinationPath = MONSTER_DETAIL_SERVLET_PATH
				+ "?"
				+ MONSTER_BOX_ID_PARAMETER
				+ "="
				+ monsterBoxId;

		redirect(request, response, destinationPath);
	}

	private void redirectToEvolvedMonsterDetail(
			HttpServletRequest request,
			HttpServletResponse response,
			int monsterBoxId)
			throws IOException {

		String destinationPath = MONSTER_DETAIL_SERVLET_PATH
				+ "?"
				+ MONSTER_BOX_ID_PARAMETER
				+ "="
				+ monsterBoxId
				+ "&source=evolution";

		redirect(request, response, destinationPath);
	}

	private void redirect(
			HttpServletRequest request,
			HttpServletResponse response,
			String destinationPath)
			throws IOException {

		response.sendRedirect(
				request.getContextPath() + destinationPath);
	}

	private void forwardToEvolutionConfirmPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(EVOLUTION_CONFIRM_JSP_PATH);

		dispatcher.forward(request, response);
	}
}
