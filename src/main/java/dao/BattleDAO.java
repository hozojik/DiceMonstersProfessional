package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBManagerSSS;

public class BattleDAO {

	public int getWinCount(int playerId) {

		int winCount = 0;

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT COUNT(*) AS winCount
					FROM battle
					WHERE win_playerID = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, playerId);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				winCount = rs.getInt("winCount");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return winCount;
	}

	public int getLoseCount(int playerId) {

		int loseCount = 0;

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT COUNT(*) AS loseCount
					FROM battle
					WHERE lose_playerID = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, playerId);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				loseCount = rs.getInt("loseCount");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return loseCount;
	}

	public int getBattleCount(int playerId) {

		int battleCount = 0;

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT COUNT(*) AS battleCount
					FROM battle
					WHERE win_playerID = ?
					OR lose_playerID = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, playerId);
			pStmt.setInt(2, playerId);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				battleCount = rs.getInt("battleCount");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return battleCount;
	}

	public boolean insertBattle(
			int winPlayerId,
			int losePlayerId,
			int winMonsterId,
			int loseMonsterId) {

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					INSERT INTO battle (
						win_playerID,
						lose_playerID,
						win_monsterID,
						lose_monsterID
					)
					VALUES (?, ?, ?, ?)
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, winPlayerId);
			pStmt.setInt(2, losePlayerId);
			pStmt.setInt(3, winMonsterId);
			pStmt.setInt(4, loseMonsterId);

			return pStmt.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public int getPlayerRank(
			int playerId) {

		int rank = 1;

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT COUNT(*) + 1
					FROM player p
					WHERE (
						SELECT COUNT(*)
						FROM battle
						WHERE win_playerID =
							p.playerID
					)
					>
					(
						SELECT COUNT(*)
						FROM battle
						WHERE win_playerID = ?
					)
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(
					1,
					playerId);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {

				rank = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rank;
	}
}