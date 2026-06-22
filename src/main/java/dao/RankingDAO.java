package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Ranking;
import util.DBManagerSSS;

public class RankingDAO {

	public List<Ranking> findTotalRanking() {

		String sql = """
				SELECT TOP 5
					p.playerID,
					p.player_name,

					COUNT(
						CASE
							WHEN b.win_playerID = p.playerID
							THEN 1
						END
					) AS winCount,

					COUNT(
						CASE
							WHEN b.win_playerID = p.playerID
								OR b.lose_playerID = p.playerID
							THEN 1
						END
					) AS battleCount

				FROM player p

				LEFT JOIN battle b
					ON p.playerID = b.win_playerID
					OR p.playerID = b.lose_playerID

				GROUP BY
					p.playerID,
					p.player_name

				ORDER BY
					winCount DESC,
					p.playerID ASC
				""";

		return getRankingList(sql);
	}

	public List<Ranking> findMonthlyRanking() {

		String sql = """
				SELECT TOP 5
					p.playerID,
					p.player_name,

					COUNT(
						CASE
							WHEN b.win_playerID = p.playerID
							THEN 1
						END
					) AS winCount,

					COUNT(
						CASE
							WHEN b.win_playerID = p.playerID
								OR b.lose_playerID = p.playerID
							THEN 1
						END
					) AS battleCount

				FROM player p

				LEFT JOIN battle b
					ON (
						p.playerID = b.win_playerID
						OR p.playerID = b.lose_playerID
					)
					AND b.battle_date >= DATEADD(MONTH,-1,GETDATE())

				GROUP BY
					p.playerID,
					p.player_name

				ORDER BY
					winCount DESC,
					p.playerID ASC
				""";

		return getRankingList(sql);
	}

	public List<Ranking> findWeeklyRanking() {

		String sql = """
				SELECT TOP 5
					p.playerID,
					p.player_name,

					COUNT(
						CASE
							WHEN b.win_playerID = p.playerID
							THEN 1
						END
					) AS winCount,

					COUNT(
						CASE
							WHEN b.win_playerID = p.playerID
								OR b.lose_playerID = p.playerID
							THEN 1
						END
					) AS battleCount

				FROM player p

				LEFT JOIN battle b
					ON (
						p.playerID = b.win_playerID
						OR p.playerID = b.lose_playerID
					)
					AND b.battle_date >= DATEADD(DAY,-7,GETDATE())

				GROUP BY
					p.playerID,
					p.player_name

				ORDER BY
					winCount DESC,
					p.playerID ASC
				""";

		return getRankingList(sql);
	}

	private List<Ranking> getRankingList(
			String sql) {

		List<Ranking> rankingList = new ArrayList<>();

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(
						sql);

				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {

				Ranking ranking = new Ranking();

				int winCount = rs.getInt(
						"winCount");

				int battleCount = rs.getInt(
						"battleCount");

				double winRate = 0;

				if (battleCount > 0) {

					winRate = Math.round(
							(double) winCount
									* 1000
									/ battleCount)
							/ 10.0;
				}

				ranking.setPlayerId(
						rs.getInt(
								"playerID"));

				ranking.setPlayerName(
						rs.getString(
								"player_name"));

				ranking.setWinCount(
						winCount);

				ranking.setBattleCount(
						battleCount);

				ranking.setWinRate(
						winRate);

				rankingList.add(
						ranking);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return rankingList;
	}
}