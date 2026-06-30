package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.MonsterLevelUtil;
import util.DBManagerSSS;

public class MonsterEvolutionDAO {

	private static final int EVOLUTION_STONE_ITEM_ID = 1;
	private static final int EVOLUTION_NOT_FOUND = -1;
	private static final int EVOLVED_MONSTER_INITIAL_LEVEL = 1;

	public EvolutionResult evolve(int playerId, int monsterBoxId) {
		try (Connection conn = DBManagerSSS.getConnection()) {
			conn.setAutoCommit(false);

			try {
				EvolutionState currentMonster = findEvolutionState(conn, playerId, monsterBoxId);

				if (currentMonster == null) {
					return rollbackAndReturn(conn, EvolutionResult.MONSTER_NOT_FOUND);
				}

				EvolutionRequirement requirement = getRequirement(currentMonster.getRank());

				if (requirement == null) {
					return rollbackAndReturn(conn, EvolutionResult.NOT_EVOLVABLE);
				}

				if (currentMonster.getLevel() < requirement.getRequiredLevel()) {
					return rollbackAndReturn(conn, EvolutionResult.LEVEL_SHORTAGE);
				}

				int nextRank = currentMonster.getRank() + 1;
				int evolvedMonsterId = findEvolutionMonsterId(
						conn,
						currentMonster.getElementId(),
						nextRank);

				if (evolvedMonsterId == EVOLUTION_NOT_FOUND) {
					return rollbackAndReturn(
							conn,
							EvolutionResult.EVOLUTION_DESTINATION_NOT_FOUND);
				}

				boolean stoneWasUsed = consumeEvolutionStone(
						conn,
						playerId,
						requirement.getRequiredItemCount());

				if (!stoneWasUsed) {
					return rollbackAndReturn(conn, EvolutionResult.STONE_SHORTAGE);
				}

				int evolvedMonsterMaxExp = MonsterLevelUtil.calcMaxExp(
						nextRank,
						EVOLVED_MONSTER_INITIAL_LEVEL);

				boolean evolutionSucceeded = updateMonster(
						conn,
						playerId,
						monsterBoxId,
						currentMonster.getMonsterId(),
						currentMonster.getRank(),
						requirement.getRequiredLevel(),
						evolvedMonsterId,
						evolvedMonsterMaxExp);

				if (!evolutionSucceeded) {
					return rollbackAndReturn(conn, EvolutionResult.EVOLUTION_FAILED);
				}

				registerMonsterBook(conn, playerId, evolvedMonsterId);

				conn.commit();
				return EvolutionResult.SUCCESS;

			} catch (Exception e) {
				rollbackQuietly(conn);
				e.printStackTrace();
				return EvolutionResult.EVOLUTION_FAILED;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return EvolutionResult.EVOLUTION_FAILED;
		}
	}

	public static EvolutionRequirement getRequirement(int currentRank) {
		switch (currentRank) {
		case 1:
			return new EvolutionRequirement(20, 5);
		case 2:
			return new EvolutionRequirement(40, 10);
		case 3:
			return new EvolutionRequirement(60, 15);
		default:
			return null;
		}
	}

	private EvolutionState findEvolutionState(
			Connection conn,
			int playerId,
			int monsterBoxId)
			throws SQLException {

		String sql = """
				SELECT
					mb.monsterID,
					mb.level,
					mm.rank,
					mm.elementID
				FROM monsterbox mb WITH (UPDLOCK, HOLDLOCK)
				INNER JOIN monster_master mm
					ON mb.monsterID = mm.monsterID
				WHERE mb.monsterbox_ID = ?
				AND mb.playerID = ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, monsterBoxId);
			pstmt.setInt(2, playerId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (!rs.next()) {
					return null;
				}

				return new EvolutionState(
						rs.getInt("monsterID"),
						rs.getInt("level"),
						rs.getInt("rank"),
						rs.getInt("elementID"));
			}
		}
	}

	private int findEvolutionMonsterId(
			Connection conn,
			int elementId,
			int nextRank)
			throws SQLException {

		String sql = """
				SELECT TOP 1 monsterID
				FROM monster_master
				WHERE elementID = ?
				AND rank = ?
				ORDER BY NEWID()
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, elementId);
			pstmt.setInt(2, nextRank);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("monsterID");
				}
			}
		}

		return EVOLUTION_NOT_FOUND;
	}

	private boolean consumeEvolutionStone(
			Connection conn,
			int playerId,
			int requiredItemCount)
			throws SQLException {

		String sql = """
				UPDATE itembox
				SET item_amount = item_amount - ?
				WHERE playerID = ?
				AND itemID = ?
				AND item_amount >= ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, requiredItemCount);
			pstmt.setInt(2, playerId);
			pstmt.setInt(3, EVOLUTION_STONE_ITEM_ID);
			pstmt.setInt(4, requiredItemCount);

			return pstmt.executeUpdate() == 1;
		}
	}

	private boolean updateMonster(
			Connection conn,
			int playerId,
			int monsterBoxId,
			int currentMonsterId,
			int currentRank,
			int requiredLevel,
			int evolvedMonsterId,
			int evolvedMonsterMaxExp)
			throws SQLException {

		String sql = """
				UPDATE mb
				SET
					monsterID = ?,
					level = 1,
					exp = 0,
					max_exp = ?
				FROM monsterbox mb
				INNER JOIN monster_master mm
					ON mb.monsterID = mm.monsterID
				WHERE mb.monsterbox_ID = ?
				AND mb.playerID = ?
				AND mb.monsterID = ?
				AND mm.rank = ?
				AND mb.level >= ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, evolvedMonsterId);
			pstmt.setInt(2, evolvedMonsterMaxExp);
			pstmt.setInt(3, monsterBoxId);
			pstmt.setInt(4, playerId);
			pstmt.setInt(5, currentMonsterId);
			pstmt.setInt(6, currentRank);
			pstmt.setInt(7, requiredLevel);

			return pstmt.executeUpdate() == 1;
		}
	}

	private void registerMonsterBook(
			Connection conn,
			int playerId,
			int monsterId)
			throws SQLException {

		String sql = """
				IF NOT EXISTS (
					SELECT 1
					FROM monster_book WITH (UPDLOCK, HOLDLOCK)
					WHERE playerID = ?
					AND monsterID = ?
				)
				BEGIN
					INSERT INTO monster_book (
						playerID,
						monsterID
					)
					VALUES (?, ?)
				END
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, playerId);
			pstmt.setInt(2, monsterId);
			pstmt.setInt(3, playerId);
			pstmt.setInt(4, monsterId);
			pstmt.executeUpdate();
		}
	}

	private EvolutionResult rollbackAndReturn(
			Connection conn,
			EvolutionResult result) {

		rollbackQuietly(conn);
		return result;
	}

	private void rollbackQuietly(Connection conn) {
		try {
			conn.rollback();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public enum EvolutionResult {
		SUCCESS, MONSTER_NOT_FOUND, NOT_EVOLVABLE, LEVEL_SHORTAGE, STONE_SHORTAGE, EVOLUTION_DESTINATION_NOT_FOUND, EVOLUTION_FAILED
	}

	public static class EvolutionRequirement {

		private final int requiredLevel;
		private final int requiredItemCount;

		private EvolutionRequirement(int requiredLevel, int requiredItemCount) {
			this.requiredLevel = requiredLevel;
			this.requiredItemCount = requiredItemCount;
		}

		public int getRequiredLevel() {
			return requiredLevel;
		}

		public int getRequiredItemCount() {
			return requiredItemCount;
		}
	}

	private static class EvolutionState {

		private final int monsterId;
		private final int level;
		private final int rank;
		private final int elementId;

		private EvolutionState(int monsterId, int level, int rank, int elementId) {
			this.monsterId = monsterId;
			this.level = level;
			this.rank = rank;
			this.elementId = elementId;
		}

		private int getMonsterId() {
			return monsterId;
		}

		private int getLevel() {
			return level;
		}

		private int getRank() {
			return rank;
		}

		private int getElementId() {
			return elementId;
		}
	}
}
