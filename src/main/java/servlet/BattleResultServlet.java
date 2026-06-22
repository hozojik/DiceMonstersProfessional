package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.BattleDAO;
import dao.ItemBoxDAO;
import dao.MonsterboxDAO;
import dao.PlayerDAO;
import model.KozinMonster;
import model.MonsterLevelResult;
import model.MonsterLevelUtil;
import model.battle.BattleResult;
import model.battle.BattleSession;
import model.battle.DropItem;

@WebServlet("/BattleResultServlet")
public class BattleResultServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"/WEB-INF/battleResult.jsp");

		dispatcher.forward(
				request,
				response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		BattleSession battleSession =
				(BattleSession) session.getAttribute("battleSession");

		if (battleSession == null) {
			response.sendRedirect("BattleTopServlet");
			return;
		}

		KozinMonster playerMonster =
				battleSession.getPlayerMonster().getMonster();

		KozinMonster enemyMonster =
				battleSession.getEnemyMonster().getMonster();


		// =========================
		// バトル履歴登録
		// =========================
		BattleDAO battleDAO = new BattleDAO();

		int winPlayerId;
		int losePlayerId;
		int winMonsterId;
		int loseMonsterId;

		if (battleSession.isPlayerWin()) {

			winPlayerId = playerMonster.getPlayerId();
			losePlayerId = enemyMonster.getPlayerId();

			winMonsterId = playerMonster.getMonsterId();
			loseMonsterId = enemyMonster.getMonsterId();

		} else {

			winPlayerId = enemyMonster.getPlayerId();
			losePlayerId = playerMonster.getPlayerId();

			winMonsterId = enemyMonster.getMonsterId();
			loseMonsterId = playerMonster.getMonsterId();
		}

		battleDAO.insertBattle(
				winPlayerId,
				losePlayerId,
				winMonsterId,
				loseMonsterId);


		// =========================
		// ここから報酬処理
		// 敗北時は報酬なしなので結果画面へ
		// =========================
		BattleResult battleResult = battleSession.getBattleResult();

		if (battleResult == null || !battleSession.isPlayerWin()) {
			response.sendRedirect("BattleResultServlet");
			return;
		}


		MonsterLevelResult levelResult = MonsterLevelUtil.addExp(
				playerMonster.getRank(),
				playerMonster.getLevel(),
				playerMonster.getExp(),
				battleResult.getExp());

		MonsterboxDAO monsterboxDAO = new MonsterboxDAO();

		// exp更新
		monsterboxDAO.updateExp(
				playerMonster.getMonsterBoxId(),
				levelResult.getExp());

		// level更新
		monsterboxDAO.updateLevel(
				playerMonster.getMonsterBoxId(),
				levelResult.getLevel());

		battleResult.setLevelUp(levelResult.isLevelUp());
		battleResult.setBeforeLevel(levelResult.getBeforeLevel());
		battleResult.setAfterLevel(levelResult.getLevel());


		// item更新
		ItemBoxDAO itemboxDAO = new ItemBoxDAO();

		for (DropItem item : battleResult.getDropItemList()) {

			itemboxDAO.addItem(
					playerMonster.getPlayerId(),
					item.getItemId(),
					item.getAmount());
		}


		// Gold更新
		PlayerDAO playerDAO = new PlayerDAO();

		playerDAO.addGold(
				playerMonster.getPlayerId(),
				battleResult.getGold());

		response.sendRedirect("BattleResultServlet");
	}

}
