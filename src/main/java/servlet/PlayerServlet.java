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

import dao.BattleDAO;
import dao.GachaHistoryDAO;
import dao.MonsterBookDAO;
import dao.MonsterMasterDAO;
import dao.MonsterboxDAO;
import dao.PlayerDAO;
import dao.SkillDAO;
import model.GachaHistory;
import model.KozinMonster;
import model.Player;
import model.Skill;

@WebServlet("/PlayerServlet")
public class PlayerServlet extends HttpServlet {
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

		int playerId = loginPlayer.getPlayerId();
		
		
		SkillDAO skillDao = new SkillDAO();

		Skill currentSkill = skillDao.findById(
				loginPlayer.getSkillId());
		

		BattleDAO battleDao = new BattleDAO();

		int winCount = battleDao.getWinCount(
				playerId);

		int battleCount = battleDao.getBattleCount(
				playerId);

		int playerRank = battleDao.getPlayerRank(
				playerId);

		double winRate = 0;

		if (battleCount > 0) {

			winRate = (double) winCount
					/ battleCount
					* 100;
		}

		MonsterboxDAO monsterDao = new MonsterboxDAO();

		List<KozinMonster> monsterList = monsterDao.findForPlayerProfile(
				playerId);

		int monsterCount = monsterList.size();

		int maxLevel = 0;

		int totalLevel = 0;

		int rank1Count = 0;
		int rank2Count = 0;
		int rank3Count = 0;
		int rank4Count = 0;
		int rank5Count = 0;

		int noneCount = 0;
		int fireCount = 0;
		int waterCount = 0;
		int grassCount = 0;

		KozinMonster strongestMonster = null;

		for (KozinMonster monster : monsterList) {

			totalLevel += monster.getLevel();

			if (monster.getLevel() > maxLevel) {

				maxLevel = monster.getLevel();
			}

			if (strongestMonster == null
					|| monster.getLevel() > strongestMonster.getLevel()) {

				strongestMonster = monster;
			}

			switch (monster.getRank()) {

			case 1:
				rank1Count++;
				break;

			case 2:
				rank2Count++;
				break;

			case 3:
				rank3Count++;
				break;

			case 4:
				rank4Count++;
				break;

			case 5:
				rank5Count++;
				break;
			}

			switch (monster.getElementId()) {

			case 1:
				noneCount++;
				break;

			case 2:
				fireCount++;
				break;

			case 3:
				waterCount++;
				break;

			case 4:
				grassCount++;
				break;
			}
		}

		double averageLevel = 0;

		if (monsterCount > 0) {

			averageLevel = (double) totalLevel
					/ monsterCount;
		}

		MonsterBookDAO bookDao = new MonsterBookDAO();

		int discoveryCount = bookDao.getDiscoveryCount(
				playerId);

		MonsterMasterDAO masterDao = new MonsterMasterDAO();

		int totalMonsterCount = masterDao.getMonsterCount();

		double achievementRate = 0;

		if (totalMonsterCount > 0) {

			achievementRate = (double) discoveryCount
					/ totalMonsterCount
					* 100;
		}

		GachaHistoryDAO gachaDao = new GachaHistoryDAO();

		List<GachaHistory> gachaHistoryList = gachaDao.findByPlayerId(
				playerId);

		int gachaCount = gachaHistoryList.size();

		PlayerDAO playerDao = new PlayerDAO();

		int playerCount = playerDao.getPlayerCount();

		String trainerRank = "見習い";

		if (winCount >= 100) {

			trainerRank = "マスター";

		} else if (winCount >= 50) {

			trainerRank = "上級";

		} else if (winCount >= 10) {

			trainerRank = "中級";
		}

		request.setAttribute(
				"winCount",
				winCount);

		request.setAttribute(
				"battleCount",
				battleCount);

		request.setAttribute(
				"winRate",
				String.format(
						"%.1f",
						winRate));

		request.setAttribute(
				"playerRank",
				playerRank);

		request.setAttribute(
				"playerCount",
				playerCount);

		request.setAttribute(
				"trainerRank",
				trainerRank);

		request.setAttribute(
				"monsterCount",
				monsterCount);

		request.setAttribute(
				"maxLevel",
				maxLevel);

		request.setAttribute(
				"averageLevel",
				String.format(
						"%.1f",
						averageLevel));

		request.setAttribute(
				"strongestMonster",
				strongestMonster);

		request.setAttribute(
				"discoveryCount",
				discoveryCount);

		request.setAttribute(
				"totalMonsterCount",
				totalMonsterCount);

		request.setAttribute(
				"achievementRate",
				String.format(
						"%.1f",
						achievementRate));

		request.setAttribute(
				"rank1Count",
				rank1Count);

		request.setAttribute(
				"rank2Count",
				rank2Count);

		request.setAttribute(
				"rank3Count",
				rank3Count);

		request.setAttribute(
				"rank4Count",
				rank4Count);

		request.setAttribute(
				"rank5Count",
				rank5Count);

		request.setAttribute(
				"noneCount",
				noneCount);

		request.setAttribute(
				"fireCount",
				fireCount);

		request.setAttribute(
				"waterCount",
				waterCount);

		request.setAttribute(
				"grassCount",
				grassCount);

		request.setAttribute(
				"gachaCount",
				gachaCount);
		
		request.setAttribute(
				"currentSkill",
				currentSkill);

		RequestDispatcher dispatcher = request.getRequestDispatcher(
				"player/playerInfo.jsp");

		dispatcher.forward(
				request,
				response);
	}

}
