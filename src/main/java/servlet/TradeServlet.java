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

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		Player loginPlayer = (Player) session.getAttribute(
				"loginPlayer");

		if (loginPlayer == null) {

			response.sendRedirect(
					"LoginServlet");

			return;
		}

		String error = (String) session.getAttribute(
				"error");

		if (error != null) {

			System.out.println(
					"TradeServlet Error : "
							+ error);
		}

		ItemTradeDAO itemTradeDAO = new ItemTradeDAO();

		List<ItemTrade> itemTradeList = itemTradeDAO.findAll(
				loginPlayer.getPlayerId());

		request.setAttribute(
				"itemTradeList",
				itemTradeList);

		MonsterTradeDAO monsterTradeDAO = new MonsterTradeDAO();

		List<MonsterTrade> monsterTradeList = monsterTradeDAO.findAll(
				loginPlayer.getPlayerId());

		request.setAttribute(
				"monsterTradeList",
				monsterTradeList);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"trade/tradeTop.jsp");

		dispatcher.forward(
				request,
				response);
	}
}