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
import model.Player;
import model.battle.BattleResult;
import model.battle.BattleSession;
import model.battle.DropItem;

@WebServlet("/BattleResultServlet")
public class BattleResultServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static final String LOGIN_PLAYER_SESSION_KEY =
			"loginPlayer";

	private static final String BATTLE_SESSION_KEY =
			"battleSession";

	private static final String BATTLE_RESULT_PROCESSED_SESSION_KEY =
			"battleResultProcessed";

	@Override
	protected void doGet(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session =
				request.getSession(false);

		Player loginPlayer =
				getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(
					request,
					response);
			return;
		}

		BattleSession battleSession =
				(BattleSession) session.getAttribute(
						BATTLE_SESSION_KEY);

		if (battleSession == null) {
			response.sendRedirect(
					"BattleTopServlet");
			return;
		}

		RequestDispatcher dispatcher =
				request.getRequestDispatcher(
						"/WEB-INF/battleResult.jsp");

		dispatcher.forward(
				request,
				response);
	}

	@Override
	protected void doPost(
			HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session =
				request.getSession(false);

		Player loginPlayer =
				getLoginPlayer(session);

		if (loginPlayer == null) {
			redirectToLogin(
					request,
					response);
			return;
		}

		BattleSession battleSession =
				(BattleSession) session.getAttribute(
						BATTLE_SESSION_KEY);

		if (battleSession == null) {
			response.sendRedirect(
					"BattleTopServlet");
			return;
		}

		if (!battleSession.isFinished()) {
			response.sendRedirect(
					"BattleServlet");
			return;
		}

		Boolean resultProcessed =
				(Boolean) session.getAttribute(
						BATTLE_RESULT_PROCESSED_SESSION_KEY);

		if (Boolean.TRUE.equals(resultProcessed)) {
			response.sendRedirect(
					"BattleResultServlet");
			return;
		}

		if (battleSession.getPlayerMonster() == null
				|| battleSession.getEnemyMonster() == null) {

			session.removeAttribute(
					BATTLE_SESSION_KEY);

			response.sendRedirect(
					"BattleTopServlet");
			return;
		}

		KozinMonster playerMonster =
				battleSession.getPlayerMonster()
						.getMonster();

		KozinMonster enemyMonster =
				battleSession.getEnemyMonster()
						.getMonster();

		if (playerMonster == null
				|| enemyMonster == null) {

			session.removeAttribute(
					BATTLE_SESSION_KEY);

			response.sendRedirect(
					"BattleTopServlet");
			return;
		}

		if (playerMonster.getPlayerId()
				!= loginPlayer.getPlayerId()) {

			session.removeAttribute(
					BATTLE_SESSION_KEY);

			response.sendRedirect(
					"BattleTopServlet");
			return;
		}

		BattleDAO battleDAO =
				new BattleDAO();

		int winPlayerId;
		int losePlayerId;
		int winMonsterId;
		int loseMonsterId;

		if (battleSession.isPlayerWin()) {

			winPlayerId =
					playerMonster.getPlayerId();

			losePlayerId =
					enemyMonster.getPlayerId();

			winMonsterId =
					playerMonster.getMonsterId();

			loseMonsterId =
					enemyMonster.getMonsterId();

		} else {

			winPlayerId =
					enemyMonster.getPlayerId();

			losePlayerId =
					playerMonster.getPlayerId();

			winMonsterId =
					enemyMonster.getMonsterId();

			loseMonsterId =
					playerMonster.getMonsterId();
		}

		battleDAO.insertBattle(
				winPlayerId,
				losePlayerId,
				winMonsterId,
				loseMonsterId);

		BattleResult battleResult =
				battleSession.getBattleResult();

		if (battleResult != null
				&& battleSession.isPlayerWin()) {

			MonsterLevelResult levelResult =
					MonsterLevelUtil.addExp(
							playerMonster.getRank(),
							playerMonster.getLevel(),
							playerMonster.getExp(),
							battleResult.getExp());

			MonsterboxDAO monsterboxDAO =
					new MonsterboxDAO();

			monsterboxDAO.updateExp(
					playerMonster.getMonsterBoxId(),
					levelResult.getExp());

			monsterboxDAO.updateLevel(
					playerMonster.getMonsterBoxId(),
					levelResult.getLevel());

			battleResult.setLevelUp(
					levelResult.isLevelUp());

			battleResult.setBeforeLevel(
					levelResult.getBeforeLevel());

			battleResult.setAfterLevel(
					levelResult.getLevel());

			ItemBoxDAO itemboxDAO =
					new ItemBoxDAO();

			for (DropItem item : battleResult.getDropItemList()) {

				itemboxDAO.addItem(
						playerMonster.getPlayerId(),
						item.getItemId(),
						item.getAmount());
			}

			PlayerDAO playerDAO =
					new PlayerDAO();

			playerDAO.addGold(
					playerMonster.getPlayerId(),
					battleResult.getGold());
		}

		session.setAttribute(
				BATTLE_RESULT_PROCESSED_SESSION_KEY,
				true);

		response.sendRedirect(
				"BattleResultServlet");
	}

	private Player getLoginPlayer(
			HttpSession session) {

		if (session == null) {
			return null;
		}

		return (Player) session.getAttribute(
				LOGIN_PLAYER_SESSION_KEY);
	}

	private void redirectToLogin(
			HttpServletRequest request,
			HttpServletResponse response)
			throws IOException {

		response.sendRedirect(
				request.getContextPath()
						+ "/LoginServlet");
	}
}