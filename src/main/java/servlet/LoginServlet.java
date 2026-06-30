package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.LoginDAO;
import model.Player;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String CHARACTER_ENCODING = "UTF-8";

	private static final String PARAMETER_PLAYER_NAME = "playerName";
	private static final String PARAMETER_PASSWORD = "password";

	private static final String ATTRIBUTE_ERROR = "error";

	private static final String SESSION_LOGIN_PLAYER = "loginPlayer";
	private static final String SESSION_PLAYER_ID = "playerId";

	private static final String LOGIN_JSP_PATH = "/login.jsp";
	private static final String TOP_SERVLET_PATH = "TopServlet";

	private static final String REQUIRED_INPUT_ERROR = "ユーザー名とパスワードを入力してください";

	private static final String AUTHENTICATION_ERROR = "ユーザー名またはパスワードが正しくありません";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		forwardToLoginPage(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(CHARACTER_ENCODING);

		String playerName = request.getParameter(PARAMETER_PLAYER_NAME);
		String password = request.getParameter(PARAMETER_PASSWORD);

		if (isCredentialMissing(playerName, password)) {
			forwardToLoginPageWithError(
					request,
					response,
					REQUIRED_INPUT_ERROR);
			return;
		}

		LoginDAO loginDAO = new LoginDAO();

		Player authenticatedPlayer = loginDAO.login(
				playerName,
				password);

		if (authenticatedPlayer == null) {
			forwardToLoginPageWithError(
					request,
					response,
					AUTHENTICATION_ERROR);
			return;
		}

		createAuthenticatedSession(
				request,
				authenticatedPlayer);

		response.sendRedirect(TOP_SERVLET_PATH);
	}

	private boolean isCredentialMissing(
			String playerName,
			String password) {

		return playerName == null
				|| playerName.isEmpty()
				|| password == null
				|| password.isEmpty();
	}

	private void createAuthenticatedSession(
			HttpServletRequest request,
			Player authenticatedPlayer) {

		HttpSession currentSession = request.getSession(false);

		if (currentSession != null) {
			currentSession.invalidate();
		}

		HttpSession authenticatedSession = request.getSession(true);

		authenticatedSession.setAttribute(
				SESSION_LOGIN_PLAYER,
				authenticatedPlayer);

		authenticatedSession.setAttribute(
				SESSION_PLAYER_ID,
				authenticatedPlayer.getPlayerId());
	}

	private void forwardToLoginPageWithError(
			HttpServletRequest request,
			HttpServletResponse response,
			String errorMessage)
			throws ServletException, IOException {

		request.setAttribute(
				ATTRIBUTE_ERROR,
				errorMessage);

		forwardToLoginPage(request, response);
	}

	private void forwardToLoginPage(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				LOGIN_JSP_PATH);

		dispatcher.forward(request, response);
	}
}