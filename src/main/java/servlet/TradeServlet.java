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

import dao.ItemTradeDAO;
import dao.MonsterTradeDAO;
import model.ItemTrade;
import model.MonsterTrade;
import model.Player;

@WebServlet("/TradeServlet")
public class TradeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";
	private static final String ERROR_SESSION_KEY = "error";

	private static final String ERROR_ATTRIBUTE = "error";
	private static final String ITEM_TRADE_LIST_ATTRIBUTE = "itemTradeList";
	private static final String MONSTER_TRADE_LIST_ATTRIBUTE = "monsterTradeList";

	private static final String LOGIN_SERVLET_PATH = "LoginServlet";
	private static final String TRADE_TOP_JSP_PATH = "trade/tradeTop.jsp";

	private static final String ERROR_LOG_PREFIX = "TradeServlet Error : ";

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Player loginPlayer = getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(response);
			return;
		}

		int playerId = loginPlayer.getPlayerId();

		setItemTradeListAttribute(
				request,
				playerId);

		setMonsterTradeListAttribute(
				request,
				playerId);

		moveFlashErrorToRequest(
				request,
				session);

		forwardToTradeTop(
				request,
				response);
	}

	private Player getLoginPlayer(HttpSession session) {
		return (Player) session.getAttribute(
				LOGIN_PLAYER_SESSION_KEY);
	}

	private void setItemTradeListAttribute(
			HttpServletRequest request,
			int playerId) {

		ItemTradeDAO itemTradeDAO = new ItemTradeDAO();

		List<ItemTrade> itemTradeList = itemTradeDAO.findAll(
				playerId);

		request.setAttribute(
				ITEM_TRADE_LIST_ATTRIBUTE,
				itemTradeList);
	}

	private void setMonsterTradeListAttribute(
			HttpServletRequest request,
			int playerId) {

		MonsterTradeDAO monsterTradeDAO = new MonsterTradeDAO();

		List<MonsterTrade> monsterTradeList = monsterTradeDAO.findAll(
				playerId);

		request.setAttribute(
				MONSTER_TRADE_LIST_ATTRIBUTE,
				monsterTradeList);
	}

	private void moveFlashErrorToRequest(
			HttpServletRequest request,
			HttpSession session) {

		String errorMessage = (String) session.getAttribute(
				ERROR_SESSION_KEY);

		if (errorMessage == null) {
			return;
		}

		System.out.println(
				ERROR_LOG_PREFIX
						+ errorMessage);

		request.setAttribute(
				ERROR_ATTRIBUTE,
				errorMessage);

		session.removeAttribute(
				ERROR_SESSION_KEY);
	}

	private void redirectToLogin(
			HttpServletResponse response)
			throws IOException {

		response.sendRedirect(
				LOGIN_SERVLET_PATH);
	}

	private void forwardToTradeTop(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				TRADE_TOP_JSP_PATH);

		dispatcher.forward(
				request,
				response);
	}
}
