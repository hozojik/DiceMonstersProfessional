package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterboxDAO;
import model.KozinMonster;
import model.Player;

@WebServlet("/BattleTopPvPServlet")
public class BattleTopPvPServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();

		Player player = (Player) session.getAttribute(
				"loginPlayer");

		if (player == null) {

			response.sendRedirect(
					"LoginServlet");

			return;
		}

		String enemyPlayerIdStr = request.getParameter(
				"enemyPlayerId");

		String enemyMonsterBoxIdStr = request.getParameter(
				"enemyMonsterBoxId");

		if (enemyPlayerIdStr == null
				|| enemyPlayerIdStr.isEmpty()) {

			response.sendRedirect(
					"BattlePlayerServlet");

			return;
		}

		int playerId = player.getPlayerId();

		int enemyPlayerId = Integer.parseInt(
				enemyPlayerIdStr);

		int enemyMonsterBoxId = 0;

		if (enemyMonsterBoxIdStr != null
				&& !enemyMonsterBoxIdStr.isEmpty()) {

			enemyMonsterBoxId = Integer.parseInt(
					enemyMonsterBoxIdStr);
		}

		String sort = request.getParameter(
				"sort");

		String elementStr = request.getParameter(
				"element");

		String rankStr = request.getParameter(
				"rank");

		String pageStr = request.getParameter(
				"page");

		Integer element = null;

		Integer rank = null;

		if (elementStr != null
				&& !elementStr.isEmpty()) {

			element = Integer.parseInt(
					elementStr);
		}

		if (rankStr != null
				&& !rankStr.isEmpty()) {

			rank = Integer.parseInt(
					rankStr);
		}

		if (sort == null
				|| sort.isEmpty()) {

			sort = "levelDesc";
		}

		int page = 1;

		int limit = 10;

		if (pageStr != null
				&& !pageStr.isEmpty()) {

			page = Integer.parseInt(
					pageStr);
		}

		MonsterboxDAO dao = new MonsterboxDAO();

		int totalCount = dao.countByPlayerId(
				playerId,
				element,
				rank);

		int totalPage = (int) Math.ceil(
				(double) totalCount
						/ limit);

		List<KozinMonster> monsterList = dao.findByPlayerIdPaging(
				playerId,
				sort,
				element,
				rank,
				page,
				limit);

		request.setAttribute(
				"monsterList",
				monsterList);

		request.setAttribute(
				"sort",
				sort);

		request.setAttribute(
				"element",
				element);

		request.setAttribute(
				"rank",
				rank);

		request.setAttribute(
				"currentPage",
				page);

		request.setAttribute(
				"totalPage",
				totalPage);

		request.setAttribute(
				"totalCount",
				totalCount);

		request.setAttribute(
				"enemyPlayerId",
				enemyPlayerId);

		request.setAttribute(
				"enemyMonsterBoxId",
				enemyMonsterBoxId);

		request.getRequestDispatcher(
				"/WEB-INF/battleTopPvP.jsp")
				.forward(
						request,
						response);
	}

	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(
				request,
				response);
	}
}