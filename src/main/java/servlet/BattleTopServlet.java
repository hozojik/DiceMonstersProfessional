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

@WebServlet("/BattleTopServlet")
public class BattleTopServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession();

		// BattleSessionがあったらリセット
		session.removeAttribute("battleSession");

		Player player =
				(Player) session.getAttribute("loginPlayer");

		if (player == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		String errorMessage =
				(String) session.getAttribute("errorMessage");

		if (errorMessage != null) {
			request.setAttribute("errorMessage", errorMessage);
			session.removeAttribute("errorMessage");
		}

		int playerId = player.getPlayerId();

		String sort = request.getParameter("sort");
		String elementStr = request.getParameter("element");
		String rankStr = request.getParameter("rank");
		String pageStr = request.getParameter("page");

		// 追加：検索キーワード
		String keyword = request.getParameter("keyword");

		Integer element = null;
		Integer rank = null;

		if (elementStr != null && !elementStr.isEmpty()) {
			element = Integer.parseInt(elementStr);
		}

		if (rankStr != null && !rankStr.isEmpty()) {
			rank = Integer.parseInt(rankStr);
		}

		if (sort == null || sort.isEmpty()) {
			sort = "levelDesc";
		}

		// ページ番号
		int page = 1;
		int limit = 12;

		if (pageStr != null && !pageStr.isEmpty()) {
			page = Integer.parseInt(pageStr);
		}

		MonsterboxDAO dao = new MonsterboxDAO();

		// 総件数取得
		int totalCount =
				dao.countByPlayerId(
						playerId,
						element,
						rank,
						keyword);

		// 総ページ数
		int totalPage =
				(int) Math.ceil((double) totalCount / limit);

		// 検索結果が0件でもページが0にならないようにする
		if (totalPage == 0) {
			totalPage = 1;
		}

		// pageが範囲外にならないようにする
		if (page < 1) {
			page = 1;
		}

		if (page > totalPage) {
			page = totalPage;
		}

		// ページ分だけ取得
		List<KozinMonster> monsterList =
				dao.findByPlayerIdPaging(
						playerId,
						sort,
						element,
						rank,
						keyword,
						page,
						limit);

		request.setAttribute("monsterList", monsterList);
		request.setAttribute("sort", sort);
		request.setAttribute("element", element);
		request.setAttribute("rank", rank);

		// 追加：検索キーワードをJSPに戻す
		request.setAttribute("keyword", keyword);

		// ページネーション用
		request.setAttribute("currentPage", page);
		request.setAttribute("totalPage", totalPage);
		request.setAttribute("totalCount", totalCount);

		request.getRequestDispatcher("/WEB-INF/battleTop.jsp")
				.forward(request, response);
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		doGet(request, response);
	}
}