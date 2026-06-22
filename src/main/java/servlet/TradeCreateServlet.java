package servlet;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MonsterMasterDAO;
import dao.MonsterTradeDAO;
import dao.MonsterboxDAO;
import model.KozinMonster;
import model.MonsterMaster;
import model.Player;

@WebServlet("/TradeCreateServlet")
public class TradeCreateServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final int PAGE_SIZE = 12;

	@Override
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

		try {

			MonsterboxDAO monsterboxDAO = new MonsterboxDAO();

			List<KozinMonster> allMonsterboxList = monsterboxDAO.findByPlayerId(
					loginPlayer.getPlayerId());

			int page = 1;

			String pageStr = request.getParameter(
					"page");

			if (pageStr != null) {

				try {

					page = Integer.parseInt(
							pageStr);

				} catch (Exception e) {

					page = 1;
				}
			}

			int totalCount = allMonsterboxList.size();

			int totalPage = (int) Math.ceil(
					(double) totalCount
							/ PAGE_SIZE);

			if (totalPage == 0) {

				totalPage = 1;
			}

			if (page < 1) {

				page = 1;
			}

			if (page > totalPage) {

				page = totalPage;
			}

			int start = (page - 1)
					* PAGE_SIZE;

			int end = Math.min(
					start + PAGE_SIZE,
					totalCount);

			List<KozinMonster> monsterboxList = allMonsterboxList.subList(
					start,
					end);

			MonsterMasterDAO masterDAO = new MonsterMasterDAO();

			List<MonsterMaster> monsterList = masterDAO.findAllForBook();

			String monsterName = request.getParameter(
					"monsterName");

			String rankStr = request.getParameter(
					"rank");

			String element = request.getParameter(
					"element");

			if (monsterName != null
					&& !monsterName.isBlank()) {

				String keyword = monsterName.toLowerCase();

				monsterList = monsterList.stream()
						.filter(
								m -> m.getMonsterName()
										.toLowerCase()
										.contains(
												keyword))
						.collect(
								Collectors.toList());
			}

			if (rankStr != null
					&& !rankStr.isBlank()) {

				int rank = Integer.parseInt(
						rankStr);

				monsterList = monsterList.stream()
						.filter(
								m -> m.getRank() == rank)
						.collect(
								Collectors.toList());
			}

			if (element != null
					&& !element.isBlank()) {

				monsterList = monsterList.stream()
						.filter(
								m -> element.equals(
										m.getElement()))
						.collect(
								Collectors.toList());
			}

			request.setAttribute(
					"monsterboxList",
					monsterboxList);

			request.setAttribute(
					"monsterList",
					monsterList);

			request.setAttribute(
					"currentPage",
					page);

			request.setAttribute(
					"totalPage",
					totalPage);

			request.getRequestDispatcher(
					"trade/tradeCreate.jsp")
					.forward(
							request,
							response);

		} catch (Exception e) {

			e.printStackTrace();

			session.setAttribute(
					"error",
					"データの読み込みに失敗しました");

			response.sendRedirect(
					"TradeServlet");
		}
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding(
				"UTF-8");

		String button = request.getParameter(
				"button");

		HttpSession session = request.getSession();

		Player loginPlayer = (Player) session.getAttribute(
				"loginPlayer");

		if (loginPlayer == null) {

			response.sendRedirect(
					"LoginServlet");

			return;
		}

		if ("戻る".equals(
				button)) {

			response.sendRedirect(
					"TradeServlet");

			return;
		}

		if ("作成".equals(
				button)) {

			try {

				String outMonsterBoxIdStr = request.getParameter(
						"outMonsterBoxId");

				if (outMonsterBoxIdStr == null
						|| outMonsterBoxIdStr.isBlank()) {

					session.setAttribute(
							"error",
							"出品モンスターを選択してください");

					response.sendRedirect(
							"TradeCreateServlet");

					return;
				}

				String wantMonsterIdStr = request.getParameter(
						"wantMonsterId");

				if (wantMonsterIdStr == null
						|| wantMonsterIdStr.isBlank()) {

					session.setAttribute(
							"error",
							"欲しいモンスターを選択してください");

					response.sendRedirect(
							"TradeCreateServlet");

					return;
				}

				int outMonsterBoxId = Integer.parseInt(
						outMonsterBoxIdStr);

				int wantMonsterId = Integer.parseInt(
						wantMonsterIdStr);

				MonsterboxDAO monsterboxDAO = new MonsterboxDAO();

				boolean ownMonster = false;

				List<KozinMonster> myMonsterList = monsterboxDAO.findByPlayerId(
						loginPlayer.getPlayerId());

				for (KozinMonster monster : myMonsterList) {

					if (monster.getMonsterBoxId() == outMonsterBoxId) {

						ownMonster = true;

						break;
					}
				}

				if (!ownMonster) {

					session.setAttribute(
							"error",
							"自分のモンスターのみ出品できます");

					response.sendRedirect(
							"TradeCreateServlet");

					return;
				}

				MonsterTradeDAO tradeDAO = new MonsterTradeDAO();

				boolean result = tradeDAO.createTrade(
						outMonsterBoxId,
						wantMonsterId,
						loginPlayer.getPlayerId());

				if (result) {

					session.removeAttribute(
							"monsterTradeList");

					session.setAttribute(
							"message",
							"出品が完了しました");

				} else {

					session.setAttribute(
							"error",
							"出品に失敗しました");
				}

			} catch (NumberFormatException e) {

				e.printStackTrace();

				session.setAttribute(
						"error",
						"入力値が不正です");

			} catch (Exception e) {

				e.printStackTrace();

				session.setAttribute(
						"error",
						"システムエラーが発生しました");
			}
		}

		response.sendRedirect(
				"TradeServlet");

	}

}
