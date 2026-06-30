package servlet;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.MonsterTrainingDAO;
import dao.MonsterTrainingDAO.TrainingResult;
import dao.MonsterTrainingDAO.TrainingStatus;
import dao.MonsterboxDAO;
import model.ItemBox;
import model.KozinMonster;
import model.Player;

@WebServlet("/MonsterTrainingServlet")
public class MonsterTrainingServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final int TAP_TRAINING_ITEM_ID = 0;
	private static final int DEFAULT_ITEM_QUANTITY = 1;
	private static final int CSRF_TOKEN_BYTE_LENGTH = 32;

	private static final String CHARACTER_ENCODING = "UTF-8";

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";
	private static final String SUCCESS_MESSAGE_SESSION_KEY = "successMsg";
	private static final String ERROR_MESSAGE_SESSION_KEY = "errorMsg";
	private static final String CSRF_TOKEN_SESSION_KEY = "trainingCsrfToken";

	private static final String MONSTER_ATTRIBUTE = "monster";
	private static final String ITEM_LIST_ATTRIBUTE = "itemList";
	private static final String CSRF_TOKEN_ATTRIBUTE = "trainingCsrfToken";

	private static final String MONSTER_BOX_ID_PARAMETER = "monsterBoxId";
	private static final String ITEM_ID_PARAMETER = "itemId";
	private static final String QUANTITY_PARAMETER = "quantity";
	private static final String CSRF_TOKEN_PARAMETER = "trainingCsrfToken";

	private static final String LOGIN_SERVLET_PATH = "/LoginServlet";
	private static final String MONSTER_LIST_SERVLET_PATH = "/MonsterListServlet";
	private static final String MONSTER_TRAINING_SERVLET_PATH = "/MonsterTrainingServlet";
	private static final String MONSTER_TRAINING_JSP_PATH = "/WEB-INF/monsterTraining.jsp";

	private static final String INVALID_INPUT_ERROR = "入力値が正しくありません。";
	private static final String INVALID_OPERATION_ERROR = "不正な操作です。";
	private static final String MONSTER_NOT_FOUND_ERROR = "対象のモンスターが見つかりませんでした。";
	private static final String MAX_LEVEL_ERROR = "このモンスターは既に最大レベルに達しています。";
	private static final String ITEM_USE_ERROR = "アイテムが足りないか、使用できませんでした。";
	private static final String TRAINING_FAILED_ERROR = "育成処理に失敗しました。";

	private static final SecureRandom SECURE_RANDOM = new SecureRandom();

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(request, response);
			return;
		}

		Integer monsterBoxId = getOptionalIntParameter(
				request,
				MONSTER_BOX_ID_PARAMETER);

		if (monsterBoxId == null) {
			redirectToMonsterList(request, response);
			return;
		}

		int playerId = loginPlayer.getPlayerId();

		MonsterboxDAO monsterBoxDao = new MonsterboxDAO();
		KozinMonster trainingMonster = monsterBoxDao.findTrainingMonster(
				monsterBoxId,
				playerId);

		if (trainingMonster == null) {
			redirectToMonsterList(request, response);
			return;
		}

		ItemBoxDAO itemBoxDao = new ItemBoxDAO();
		List<ItemBox> trainingItemList = itemBoxDao.findTrainingItems(
				playerId);

		setTrainingPageAttributes(
				request,
				trainingMonster,
				trainingItemList);

		moveSessionMessageToRequest(
				request,
				session,
				SUCCESS_MESSAGE_SESSION_KEY);

		moveSessionMessageToRequest(
				request,
				session,
				ERROR_MESSAGE_SESSION_KEY);

		exposeCsrfToken(request, session);
		forwardToTrainingPage(request, response);
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(CHARACTER_ENCODING);

		HttpSession session = request.getSession(false);
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(request, response);
			return;
		}

		Integer monsterBoxId = getOptionalIntParameter(
				request,
				MONSTER_BOX_ID_PARAMETER);

		if (monsterBoxId == null) {
			setSessionErrorMessage(session, INVALID_INPUT_ERROR);
			redirectToMonsterList(request, response);
			return;
		}

		if (!consumeValidCsrfToken(request, session)) {
			setSessionErrorMessage(session, INVALID_OPERATION_ERROR);
			redirectToTrainingPage(
					request,
					response,
					monsterBoxId);
			return;
		}

		int itemId;
		int quantity;

		try {
			itemId = getRequiredIntParameter(
					request,
					ITEM_ID_PARAMETER);

			quantity = getTrainingQuantity(
					request,
					itemId);

		} catch (NumberFormatException e) {
			setSessionErrorMessage(session, INVALID_INPUT_ERROR);

			redirectToTrainingPage(
					request,
					response,
					monsterBoxId);
			return;
		}

		MonsterTrainingDAO trainingDao = new MonsterTrainingDAO();

		TrainingResult trainingResult = trainingDao.train(
				loginPlayer.getPlayerId(),
				monsterBoxId,
				itemId,
				quantity);

		handleTrainingResult(
				session,
				trainingResult);

		if (trainingResult.getStatus() == TrainingStatus.MONSTER_NOT_FOUND) {

			redirectToMonsterList(request, response);
			return;
		}

		redirectToTrainingPage(
				request,
				response,
				monsterBoxId);
	}

	private Player getLoginPlayer(HttpSession session) {
		if (session == null) {
			return null;
		}

		return (Player) session.getAttribute(
				LOGIN_PLAYER_SESSION_KEY);
	}

	private Integer getOptionalIntParameter(
			HttpServletRequest request,
			String parameterName) {

		String parameterValue = request.getParameter(
				parameterName);

		if (parameterValue == null
				|| parameterValue.isEmpty()) {

			return null;
		}

		try {
			return Integer.parseInt(parameterValue);

		} catch (NumberFormatException e) {
			return null;
		}
	}

	private int getRequiredIntParameter(
			HttpServletRequest request,
			String parameterName) {

		return Integer.parseInt(
				request.getParameter(parameterName));
	}

	private int getTrainingQuantity(
			HttpServletRequest request,
			int itemId) {

		if (itemId == TAP_TRAINING_ITEM_ID) {
			return DEFAULT_ITEM_QUANTITY;
		}

		String quantityValue = request.getParameter(
				QUANTITY_PARAMETER);

		if (quantityValue == null
				|| quantityValue.isEmpty()) {

			return DEFAULT_ITEM_QUANTITY;
		}

		int quantity = Integer.parseInt(quantityValue);

		if (quantity < DEFAULT_ITEM_QUANTITY) {
			throw new NumberFormatException(
					"quantity must be at least 1");
		}

		return quantity;
	}

	private void handleTrainingResult(
			HttpSession session,
			TrainingResult trainingResult) {

		switch (trainingResult.getStatus()) {
		case SUCCESS:
			setSessionSuccessMessage(
					session,
					createSuccessMessage(trainingResult));
			break;

		case MONSTER_NOT_FOUND:
			setSessionErrorMessage(
					session,
					MONSTER_NOT_FOUND_ERROR);
			break;

		case MAX_LEVEL:
			setSessionErrorMessage(
					session,
					MAX_LEVEL_ERROR);
			break;

		case ITEM_NOT_AVAILABLE:
			setSessionErrorMessage(
					session,
					ITEM_USE_ERROR);
			break;

		case INVALID_INPUT:
			setSessionErrorMessage(
					session,
					INVALID_INPUT_ERROR);
			break;

		case UPDATE_FAILED:
		case SYSTEM_ERROR:
		default:
			setSessionErrorMessage(
					session,
					TRAINING_FAILED_ERROR);
			break;
		}
	}

	private String createSuccessMessage(
			TrainingResult trainingResult) {

		StringBuilder message = new StringBuilder();

		if (trainingResult.getItemId() == TAP_TRAINING_ITEM_ID) {

			message.append("タップ育成で経験値を ")
					.append(trainingResult.getTotalGainedExp())
					.append(" 獲得しました！");

		} else {
			message.append("アイテムを ")
					.append(trainingResult.getQuantity())
					.append(" 個使用して、経験値を ")
					.append(trainingResult.getTotalGainedExp())
					.append(" 獲得しました！");
		}

		if (trainingResult.isLevelUp()) {
			message.append(" Lv")
					.append(trainingResult.getBeforeLevel())
					.append(" → Lv")
					.append(trainingResult.getAfterLevel())
					.append(" にレベルアップしました！");
		}

		return message.toString();
	}

	private void setTrainingPageAttributes(
			HttpServletRequest request,
			KozinMonster trainingMonster,
			List<ItemBox> trainingItemList) {

		request.setAttribute(
				MONSTER_ATTRIBUTE,
				trainingMonster);

		request.setAttribute(
				ITEM_LIST_ATTRIBUTE,
				trainingItemList);
	}

	private void exposeCsrfToken(
			HttpServletRequest request,
			HttpSession session) {

		String csrfToken = (String) session.getAttribute(
				CSRF_TOKEN_SESSION_KEY);

		if (csrfToken == null) {
			byte[] randomBytes = new byte[CSRF_TOKEN_BYTE_LENGTH];

			SECURE_RANDOM.nextBytes(randomBytes);

			csrfToken = Base64.getUrlEncoder()
					.withoutPadding()
					.encodeToString(randomBytes);

			session.setAttribute(
					CSRF_TOKEN_SESSION_KEY,
					csrfToken);
		}

		request.setAttribute(
				CSRF_TOKEN_ATTRIBUTE,
				csrfToken);
	}

	private boolean consumeValidCsrfToken(
			HttpServletRequest request,
			HttpSession session) {

		String requestToken = request.getParameter(
				CSRF_TOKEN_PARAMETER);

		if (requestToken == null) {
			return false;
		}

		synchronized (session) {
			String sessionToken = (String) session.getAttribute(
					CSRF_TOKEN_SESSION_KEY);

			if (sessionToken == null) {
				return false;
			}

			boolean validToken = MessageDigest.isEqual(
					sessionToken.getBytes(StandardCharsets.UTF_8),
					requestToken.getBytes(StandardCharsets.UTF_8));

			if (validToken) {
				session.removeAttribute(
						CSRF_TOKEN_SESSION_KEY);
			}

			return validToken;
		}
	}

	private void moveSessionMessageToRequest(
			HttpServletRequest request,
			HttpSession session,
			String messageAttributeName) {

		String message = (String) session.getAttribute(
				messageAttributeName);

		if (message == null) {
			return;
		}

		request.setAttribute(
				messageAttributeName,
				message);

		session.removeAttribute(
				messageAttributeName);
	}

	private void setSessionSuccessMessage(
			HttpSession session,
			String successMessage) {

		session.removeAttribute(
				ERROR_MESSAGE_SESSION_KEY);

		session.setAttribute(
				SUCCESS_MESSAGE_SESSION_KEY,
				successMessage);
	}

	private void setSessionErrorMessage(
			HttpSession session,
			String errorMessage) {

		session.removeAttribute(
				SUCCESS_MESSAGE_SESSION_KEY);

		session.setAttribute(
				ERROR_MESSAGE_SESSION_KEY,
				errorMessage);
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

	private void redirectToMonsterList(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		redirect(
				request,
				response,
				MONSTER_LIST_SERVLET_PATH);
	}

	private void redirectToTrainingPage(
			HttpServletRequest request,
			HttpServletResponse response,
			int monsterBoxId)
			throws IOException {

		String destinationPath = MONSTER_TRAINING_SERVLET_PATH
				+ "?"
				+ MONSTER_BOX_ID_PARAMETER
				+ "="
				+ monsterBoxId;

		redirect(
				request,
				response,
				destinationPath);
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

	private void forwardToTrainingPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				MONSTER_TRAINING_JSP_PATH);

		dispatcher.forward(request, response);
	}
}
