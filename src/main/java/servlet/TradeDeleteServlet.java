package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterTradeDAO;
import dao.MonsterTradeDAO.TradeDeleteResult;
import model.Player;
import util.TradeSecurityUtil;

@WebServlet("/TradeDeleteServlet")
public class TradeDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String LOGIN_PLAYER_SESSION_KEY = "loginPlayer";
	private static final String MESSAGE_SESSION_KEY = "message";
	private static final String MONSTER_TRADE_ID_PARAMETER = "monsterTradeId";
	private static final String LOGIN_SERVLET_PATH = "LoginServlet";
	private static final String MY_TRADE_SERVLET_PATH = "MyTradeServlet";

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		Player loginPlayer = (Player) session.getAttribute(LOGIN_PLAYER_SESSION_KEY);
		if (loginPlayer == null) {
			response.sendRedirect(LOGIN_SERVLET_PATH);
			return;
		}
		if (!TradeSecurityUtil.isValidToken(request, session)) {
			session.setAttribute(MESSAGE_SESSION_KEY, "不正な操作です");
			response.sendRedirect(MY_TRADE_SERVLET_PATH);
			return;
		}
		try {
			int monsterTradeId = Integer.parseInt(request.getParameter(MONSTER_TRADE_ID_PARAMETER));
			MonsterTradeDAO monsterTradeDao = new MonsterTradeDAO();
			TradeDeleteResult result = monsterTradeDao.deleteTradeSecure(monsterTradeId, loginPlayer.getPlayerId());
			switch (result) {
			case SUCCESS:
				session.setAttribute(MESSAGE_SESSION_KEY, "出品を取り下げました");
				break;
			case TRADE_NOT_FOUND:
				session.setAttribute(MESSAGE_SESSION_KEY, "出品情報が存在しません");
				break;
			case NOT_OWNER:
				session.setAttribute(MESSAGE_SESSION_KEY, "不正な操作です");
				break;
			default:
				session.setAttribute(MESSAGE_SESSION_KEY, "システムエラーが発生しました");
				break;
			}
		} catch (NumberFormatException e) {
			session.setAttribute(MESSAGE_SESSION_KEY, "不正な操作が行われました");
		} catch (Exception e) {
			e.printStackTrace();
			session.setAttribute(MESSAGE_SESSION_KEY, "システムエラーが発生しました");
		}
		response.sendRedirect(MY_TRADE_SERVLET_PATH);
	}
}