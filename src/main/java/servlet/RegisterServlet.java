package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.ItemBoxDAO;
import dao.PlayerDAO;
import dao.RegisterDAO;
import model.Player;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final int INITIAL_EQUIPMENT_GACHA_TICKET_ITEM_ID = 3;
	private static final int INITIAL_EQUIPMENT_GACHA_TICKET_QUANTITY = 10;

	private static final String CHARACTER_ENCODING = "UTF-8";

	private static final String PLAYER_NAME_PARAMETER = "playerName";
	private static final String PASSWORD_PARAMETER = "password";
	private static final String CONFIRM_PASSWORD_PARAMETER = "confirmPassword";

	private static final String ERROR_ATTRIBUTE = "error";

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";
	private static final String PLAYER_ID_SESSION_KEY = "playerId";
	private static final String NEW_PLAYER_SESSION_KEY = "newPlayer";

	private static final String REGISTER_JSP_PATH = "/register.jsp";
	private static final String TOP_SERVLET_PATH = "TopServlet";

	private static final String REQUIRED_INPUT_ERROR = "全ての項目を入力してください";
	private static final String PASSWORD_MISMATCH_ERROR = "パスワードが一致しません";
	private static final String PLAYER_NAME_ALREADY_USED_ERROR = "そのユーザー名は既に使用されています";
	private static final String REGISTRATION_FAILED_ERROR = "ユーザー登録に失敗しました";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		forwardToRegisterPage(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(CHARACTER_ENCODING);

		String playerName = request.getParameter(PLAYER_NAME_PARAMETER);
		String password = request.getParameter(PASSWORD_PARAMETER);
		String confirmPassword = request.getParameter(CONFIRM_PASSWORD_PARAMETER);

		if (hasMissingInput(playerName, password, confirmPassword)) {
			forwardToRegisterPageWithError(
					request,
					response,
					REQUIRED_INPUT_ERROR);
			return;
		}

		if (!password.equals(confirmPassword)) {
			forwardToRegisterPageWithError(
					request,
					response,
					PASSWORD_MISMATCH_ERROR);
			return;
		}

		RegisterDAO registerDao = new RegisterDAO();

		if (registerDao.existsUserName(playerName)) {
			forwardToRegisterPageWithError(
					request,
					response,
					PLAYER_NAME_ALREADY_USED_ERROR);
			return;
		}

		Player registrationPlayer = new Player(playerName, password);
		int registeredPlayerId = registerDao.create(registrationPlayer);

		if (registeredPlayerId <= 0) {
			forwardToRegisterPageWithError(
					request,
					response,
					REGISTRATION_FAILED_ERROR);
			return;
		}

		grantInitialEquipmentGachaTickets(registeredPlayerId);

		PlayerDAO playerDao = new PlayerDAO();
		Player registeredPlayer = playerDao.findById(registeredPlayerId);

		createAuthenticatedSession(
				request,
				registeredPlayer,
				registeredPlayerId);

		response.sendRedirect(TOP_SERVLET_PATH);
	}

	private boolean hasMissingInput(
			String playerName,
			String password,
			String confirmPassword) {

		return playerName == null
				|| playerName.isEmpty()
				|| password == null
				|| password.isEmpty()
				|| confirmPassword == null
				|| confirmPassword.isEmpty();
	}

	private void grantInitialEquipmentGachaTickets(int playerId) {

		ItemBoxDAO itemBoxDao = new ItemBoxDAO();

		itemBoxDao.addItem(
				playerId,
				INITIAL_EQUIPMENT_GACHA_TICKET_ITEM_ID,
				INITIAL_EQUIPMENT_GACHA_TICKET_QUANTITY);
	}

	private void createAuthenticatedSession(
			HttpServletRequest request,
			Player registeredPlayer,
			int registeredPlayerId) {

		HttpSession currentSession = request.getSession(false);

		if (currentSession != null) {
			currentSession.invalidate();
		}

		HttpSession authenticatedSession = request.getSession(true);

		authenticatedSession.setAttribute(
				LOGIN_PLAYER_SESSION_KEY,
				registeredPlayer);

		authenticatedSession.setAttribute(
				PLAYER_ID_SESSION_KEY,
				registeredPlayerId);

		authenticatedSession.setAttribute(
				NEW_PLAYER_SESSION_KEY,
				true);
	}

	private void forwardToRegisterPageWithError(
			HttpServletRequest request,
			HttpServletResponse response,
			String errorMessage)
			throws ServletException, IOException {

		request.setAttribute(ERROR_ATTRIBUTE, errorMessage);
		forwardToRegisterPage(request, response);
	}

	private void forwardToRegisterPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(REGISTER_JSP_PATH);

		dispatcher.forward(request, response);
	}
}
