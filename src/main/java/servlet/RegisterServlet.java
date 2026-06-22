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

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/register.jsp");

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

		String confirmPassword = request.getParameter(
				"confirmPassword");

		if (playerName == null
				|| playerName.isEmpty()
				|| password == null
				|| password.isEmpty()
				|| confirmPassword == null
				|| confirmPassword.isEmpty()) {

			request.setAttribute(
					"error",
					"全ての項目を入力してください");

			RequestDispatcher dispatcher = request.getRequestDispatcher(
					"/register.jsp");

			dispatcher.forward(
					request,
					response);

			return;
		}

		if (!password.equals(
				confirmPassword)) {

			request.setAttribute(
					"error",
					"パスワードが一致しません");

			RequestDispatcher dispatcher = request.getRequestDispatcher(
					"/register.jsp");

			dispatcher.forward(
					request,
					response);

			return;
		}

		RegisterDAO dao = new RegisterDAO();

		if (dao.existsUserName(
				playerName)) {

			request.setAttribute(
					"error",
					"そのユーザー名は既に使用されています");

			RequestDispatcher dispatcher = request.getRequestDispatcher(
					"/register.jsp");

			dispatcher.forward(
					request,
					response);

			return;
		}

		Player player = new Player(
				playerName,
				password);

		int playerId = dao.create(
				player);

		if (playerId > 0) {

			ItemBoxDAO itemBoxDao = new ItemBoxDAO();

			itemBoxDao.addItem(
					playerId,
					5,
					10);

			PlayerDAO playerDao = new PlayerDAO();

			Player loginPlayer = playerDao.findById(
					playerId);

			HttpSession session = request.getSession();

			session.setAttribute(
					"loginPlayer",
					loginPlayer);

			session.setAttribute(
					"playerId",
					playerId);

			session.setAttribute(
					"newPlayer",
					true);

			response.sendRedirect(
					"TopServlet");

		} else {

			request.setAttribute(
					"error",
					"ユーザー登録に失敗しました");

			RequestDispatcher dispatcher = request.getRequestDispatcher(
					"/register.jsp");

			dispatcher.forward(
					request,
					response);
		}
	}
}