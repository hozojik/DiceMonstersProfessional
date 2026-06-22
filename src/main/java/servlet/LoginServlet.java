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

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/login.jsp");

		dispatcher.forward(
				request,
				response);
	}

	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(
				"UTF-8");

		String playerName = request.getParameter(
				"playerName");

		String password = request.getParameter(
				"password");

		if (playerName == null
				|| playerName.isEmpty()
				|| password == null
				|| password.isEmpty()) {

			request.setAttribute(
					"error",
					"ユーザー名とパスワードを入力してください");

			RequestDispatcher dispatcher = request.getRequestDispatcher(
					"/login.jsp");

			dispatcher.forward(
					request,
					response);

			return;
		}

		LoginDAO dao = new LoginDAO();

		Player player = dao.login(
				playerName,
				password);

		if (player == null) {

			request.setAttribute(
					"error",
					"ユーザー名またはパスワードが正しくありません");

			RequestDispatcher dispatcher = request.getRequestDispatcher(
					"/login.jsp");

			dispatcher.forward(
					request,
					response);

			return;
		}

		HttpSession oldSession = request.getSession(
				false);

		if (oldSession != null) {

			oldSession.invalidate();
		}

		HttpSession session = request.getSession(
				true);

		session.setAttribute(
				"loginPlayer",
				player);

		session.setAttribute(
				"playerId",
				player.getPlayerId());

		response.sendRedirect(
				"TopServlet");
	}
}