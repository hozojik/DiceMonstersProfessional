package servlet;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MixTreeDAO;
import dao.MonsterBookDAO;
import model.MixTreeView;
import model.Player;

@WebServlet("/MonsterMixTreeServlet")
public class MonsterMixTreeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(
				false);

		if (session == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");

			return;
		}

		Player loginPlayer = (Player) session.getAttribute(
				"loginPlayer");

		if (loginPlayer == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/LoginServlet");

			return;
		}

		int monsterId = parsePositiveInteger(
				request.getParameter(
						"monsterId"),
				0);

		int route = parsePositiveInteger(
				request.getParameter(
						"route"),
				1);

		if (monsterId <= 0) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterBookServlet");

			return;
		}

		MonsterBookDAO bookDao = new MonsterBookDAO();

		List<Integer> discoveredIdList = bookDao.findDiscoveredMonsterIds(
				loginPlayer.getPlayerId());

		Set<Integer> discoveredIds = new HashSet<>(
				discoveredIdList);

		MixTreeDAO treeDao = new MixTreeDAO();

		MixTreeView treeView = treeDao.buildTree(
				monsterId,
				discoveredIds,
				route);

		if (treeView == null) {

			response.sendRedirect(
					request.getContextPath()
							+ "/MonsterBookServlet");

			return;
		}

		request.setAttribute(
				"treeView",
				treeView);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/monsterMixTree.jsp");

		dispatcher.forward(
				request,
				response);
	}

	private int parsePositiveInteger(
			String value,
			int defaultValue) {

		if (value == null
				|| value.isBlank()) {

			return defaultValue;
		}

		try {
			int number = Integer.parseInt(
					value);

			return number > 0
					? number
					: defaultValue;

		} catch (NumberFormatException e) {
			return defaultValue;
		}
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(
				request,
				response);
	}
}
