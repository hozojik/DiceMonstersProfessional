package servlet;

import java.io.IOException;
import java.util.List;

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
import model.MonsterTrade;
import model.Player;

@WebServlet("/TradeDetailServlet")
public class TradeDetailServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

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

			String monsterTradeIdStr = request.getParameter(
					"monsterTradeId");

			if (monsterTradeIdStr == null
					|| monsterTradeIdStr.isEmpty()) {

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			int monsterTradeId = Integer.parseInt(
					monsterTradeIdStr);

			MonsterTradeDAO tradeDAO = new MonsterTradeDAO();

			MonsterTrade trade = tradeDAO.findByMonsterTradeId(
					monsterTradeId);

			if (trade == null) {

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			if (trade.getCreatePlayerId() == loginPlayer.getPlayerId()) {

				session.setAttribute(
						"error",
						"自分の出品には応募できません");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			MonsterboxDAO monsterboxDAO = new MonsterboxDAO();

			MonsterMasterDAO masterDAO = new MonsterMasterDAO();

			KozinMonster outMonster = monsterboxDAO.findBattleMonster(
					trade.getOutMonsterId());

			MonsterMaster inMonster = masterDAO.findById(
					trade.getInMonsterId());

			if (outMonster == null
					|| inMonster == null) {

				session.setAttribute(
						"error",
						"モンスター情報が存在しません");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			List<KozinMonster> candidateMonsterList = monsterboxDAO.findByPlayerId(
					loginPlayer.getPlayerId());

			if (candidateMonsterList != null) {

				candidateMonsterList.removeIf(
						monster -> monster.getMonsterId() != trade.getInMonsterId());
			}

			request.setAttribute(
					"monsterTrade",
					trade);

			request.setAttribute(
					"inMonster",
					inMonster);

			request.setAttribute(
					"outMonster",
					outMonster);

			request.setAttribute(
					"candidateMonsterList",
					candidateMonsterList);

			request.getRequestDispatcher(
					"trade/tradeDetail.jsp")
					.forward(
							request,
							response);

		} catch (Exception e) {

			e.printStackTrace();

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

		if ("戻る".equals(button)) {

			response.sendRedirect(
					"TradeServlet");

			return;
		}

		try {

			int monsterTradeId = Integer.parseInt(
					request.getParameter(
							"monsterTradeId"));

			MonsterTradeDAO tradeDAO = new MonsterTradeDAO();

			MonsterTrade trade = tradeDAO.findByMonsterTradeId(
					monsterTradeId);

			if (trade == null) {

				session.setAttribute(
						"error",
						"取引情報が見つかりません");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			if (trade.getCreatePlayerId() == loginPlayer.getPlayerId()) {

				session.setAttribute(
						"error",
						"自分の出品には応募できません");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			MonsterboxDAO monsterboxDAO = new MonsterboxDAO();

			KozinMonster outMonster = monsterboxDAO.findBattleMonster(
					trade.getOutMonsterId());

			if (outMonster == null) {

				session.setAttribute(
						"error",
						"出品モンスターが存在しません");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			String myMonsterBoxIdStr = request.getParameter(
					"myMonsterBoxId");

			if (myMonsterBoxIdStr == null
					|| myMonsterBoxIdStr.isEmpty()) {

				session.setAttribute(
						"error",
						"交換モンスターを選択してください");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			int myMonsterBoxId = Integer.parseInt(
					myMonsterBoxIdStr);

			KozinMonster myMonster = monsterboxDAO.findBattleMonster(
					myMonsterBoxId);

			if (myMonster == null) {

				session.setAttribute(
						"error",
						"選択モンスターが存在しません");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			if (myMonster.getPlayerId() != loginPlayer.getPlayerId()) {

				session.setAttribute(
						"error",
						"不正なモンスターです");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			if (myMonster.getMonsterId() != trade.getInMonsterId()) {

				session.setAttribute(
						"error",
						"交換条件を満たしていません");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			boolean tradeResult = tradeDAO.completeTrade(
					outMonster,
					myMonster);

			if (!tradeResult) {

				session.setAttribute(
						"error",
						"交換処理に失敗しました");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			boolean deleteResult = tradeDAO.deleteTrade(
					monsterTradeId);

			if (!deleteResult) {

				session.setAttribute(
						"error",
						"トレード削除に失敗しました");

				response.sendRedirect(
						"TradeServlet");

				return;
			}

			session.removeAttribute(
					"monsterTradeList");

			session.removeAttribute(
					"monsterboxList");

			request.setAttribute(
					"inMonster",
					myMonster);

			request.setAttribute(
					"outMonster",
					outMonster);

			request.getRequestDispatcher(
					"trade/tradeResult.jsp")
					.forward(
							request,
							response);

		} catch (Exception e) {

			e.printStackTrace();

			session.setAttribute(
					"error",
					"交換処理中にエラーが発生しました");

			response.sendRedirect(
					"TradeServlet");
		}
	}

}
