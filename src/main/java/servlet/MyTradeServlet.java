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

import dao.MonsterTradeDAO;
import model.MonsterTrade;
import model.Player;
import util.TradeSecurityUtil;

@WebServlet("/MyTradeServlet")
public class MyTradeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";
	private static final String MY_TRADE_LIST_ATTRIBUTE = "myTradeList";
	private static final String LOGIN_SERVLET_PATH = "LoginServlet";
	private static final String MY_TRADE_JSP_PATH = "trade/myTrade.jsp";

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		Player loginPlayer = (Player) session.getAttribute(LOGIN_PLAYER_SESSION_KEY);
		if (loginPlayer == null) {
			response.sendRedirect(LOGIN_SERVLET_PATH);
			return;
		}
		MonsterTradeDAO monsterTradeDao = new MonsterTradeDAO();
		List<MonsterTrade> myTradeList = monsterTradeDao.findMyTrade(loginPlayer.getPlayerId());
		request.setAttribute(MY_TRADE_LIST_ATTRIBUTE, myTradeList);
		TradeSecurityUtil.exposeToken(request, session);
		RequestDispatcher dispatcher = request.getRequestDispatcher(MY_TRADE_JSP_PATH);
		dispatcher.forward(request, response);
	}
}