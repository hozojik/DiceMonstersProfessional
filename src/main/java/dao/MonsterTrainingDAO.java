package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.MonsterLevelResult;
import model.MonsterLevelUtil;
import util.DBManagerSSS;

public class MonsterTrainingDAO {

	private static final int TAP_TRAINING_ITEM_ID = 0;
	private static final int TAP_TRAINING_EXP = 1;
	private static final int TAP_TRAINING_QUANTITY = 1;

	private static final String SQL_FIND_MONSTER_FOR_UPDATE = """
			SELECT
				mm.rank,
				mb.exp,
				mb.level
			FROM monsterbox mb WITH (UPDLOCK, HOLDLOCK)
			INNER JOIN monster_master mm
				ON mb.monsterID = mm.monsterID
			WHERE mb.monsterbox_ID = ?
			AND mb.playerID = ?
			""";

	private static final String SQL_FIND_TRAINING_ITEM_FOR_UPDATE = """
			SELECT im.item_exp
			FROM itembox ib WITH (UPDLOCK, HOLDLOCK)
			INNER JOIN item_master im
				ON ib.itemID = im.itemID
			WHERE ib.playerID = ?
			AND ib.itemID = ?
			AND ib.item_amount >= ?
			AND im.item_exp IS NOT NULL
			AND im.item_exp > 0
			""";

	private static final String SQL_CONSUME_ITEM = """
			UPDATE itembox
			SET item_amount = item_amount - ?
			WHERE playerID = ?
			AND itemID = ?
			AND item_amount >= ?
			""";

	private static final String SQL_UPDATE_MONSTER = """
			UPDATE monsterbox
			SET
				exp = ?,
				level = ?,
				max_exp = ?,
				max_level = ?
			WHERE monsterbox_ID = ?
			AND playerID = ?
			""";

	public TrainingResult train(
			int playerId,
			int monsterBoxId,
			int itemId,
			int quantity) {

		if (quantity <= 0) {
			return TrainingResult.failure(TrainingStatus.INVALID_INPUT);
		}

		int effectiveQuantity = itemId == TAP_TRAINING_ITEM_ID
				? TAP_TRAINING_QUANTITY
				: quantity;

		try (Connection conn = DBManagerSSS.getConnection()) {
			conn.setAutoCommit(false);

			try {
				TrainingMonsterState monsterState = findMonsterForUpdate(
						conn,
						playerId,
						monsterBoxId);

				if (monsterState == null) {
					return rollbackAndReturn(
							conn,
							TrainingStatus.MONSTER_NOT_FOUND);
				}

				if (monsterState.getLevel() >= MonsterLevelUtil.MAX_LEVEL) {
					return rollbackAndReturn(
							conn,
							TrainingStatus.MAX_LEVEL);
				}

				Integer singleTrainingExp = findSingleTrainingExp(
						conn,
						playerId,
						itemId,
						effectiveQuantity);

				if (singleTrainingExp == null || singleTrainingExp <= 0) {
					return rollbackAndReturn(
							conn,
							TrainingStatus.ITEM_NOT_AVAILABLE);
				}

				int totalGainedExp;

				try {
					totalGainedExp = Math.multiplyExact(
							singleTrainingExp,
							effectiveQuantity);

				} catch (ArithmeticException e) {
					return rollbackAndReturn(
							conn,
							TrainingStatus.INVALID_INPUT);
				}

				MonsterLevelResult levelResult = MonsterLevelUtil.addExp(
						monsterState.getRank(),
						monsterState.getLevel(),
						monsterState.getExp(),
						totalGainedExp);

				if (itemId != TAP_TRAINING_ITEM_ID
						&& !consumeItem(
								conn,
								playerId,
								itemId,
								effectiveQuantity)) {

					return rollbackAndReturn(
							conn,
							TrainingStatus.ITEM_NOT_AVAILABLE);
				}

				boolean monsterUpdated = updateMonster(
						conn,
						playerId,
						monsterBoxId,
						levelResult);

				if (!monsterUpdated) {
					return rollbackAndReturn(
							conn,
							TrainingStatus.UPDATE_FAILED);
				}

				conn.commit();

				return TrainingResult.success(
						itemId,
						effectiveQuantity,
						totalGainedExp,
						levelResult.getBeforeLevel(),
						levelResult.getLevel());

			} catch (Exception e) {
				rollbackQuietly(conn);
				e.printStackTrace();

				return TrainingResult.failure(
						TrainingStatus.SYSTEM_ERROR);
			}

		} catch (Exception e) {
			e.printStackTrace();

			return TrainingResult.failure(
					TrainingStatus.SYSTEM_ERROR);
		}
	}

	private TrainingMonsterState findMonsterForUpdate(
			Connection conn,
			int playerId,
			int monsterBoxId)
			throws SQLException {

		try (PreparedStatement pstmt = conn.prepareStatement(
				SQL_FIND_MONSTER_FOR_UPDATE)) {

			pstmt.setInt(1, monsterBoxId);
			pstmt.setInt(2, playerId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (!rs.next()) {
					return null;
				}

				return new TrainingMonsterState(
						rs.getInt("rank"),
						rs.getInt("exp"),
						rs.getInt("level"));
			}
		}
	}

	private Integer findSingleTrainingExp(
			Connection conn,
			int playerId,
			int itemId,
			int quantity)
			throws SQLException {

		if (itemId == TAP_TRAINING_ITEM_ID) {
			return TAP_TRAINING_EXP;
		}

		try (PreparedStatement pstmt = conn.prepareStatement(
				SQL_FIND_TRAINING_ITEM_FOR_UPDATE)) {

			pstmt.setInt(1, playerId);
			pstmt.setInt(2, itemId);
			pstmt.setInt(3, quantity);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("item_exp");
				}
			}
		}

		return null;
	}

	private boolean consumeItem(
			Connection conn,
			int playerId,
			int itemId,
			int quantity)
			throws SQLException {

		try (PreparedStatement pstmt = conn.prepareStatement(
				SQL_CONSUME_ITEM)) {

			pstmt.setInt(1, quantity);
			pstmt.setInt(2, playerId);
			pstmt.setInt(3, itemId);
			pstmt.setInt(4, quantity);

			return pstmt.executeUpdate() == 1;
		}
	}

	private boolean updateMonster(
			Connection conn,
			int playerId,
			int monsterBoxId,
			MonsterLevelResult levelResult)
			throws SQLException {

		try (PreparedStatement pstmt = conn.prepareStatement(
				SQL_UPDATE_MONSTER)) {

			pstmt.setInt(1, levelResult.getExp());
			pstmt.setInt(2, levelResult.getLevel());
			pstmt.setInt(3, levelResult.getMaxExp());
			pstmt.setInt(4, MonsterLevelUtil.MAX_LEVEL);
			pstmt.setInt(5, monsterBoxId);
			pstmt.setInt(6, playerId);

			return pstmt.executeUpdate() == 1;
		}
	}

	private TrainingResult rollbackAndReturn(
			Connection conn,
			TrainingStatus status) {

		rollbackQuietly(conn);
		return TrainingResult.failure(status);
	}

	private void rollbackQuietly(Connection conn) {
		try {
			conn.rollback();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public enum TrainingStatus {
		SUCCESS, MONSTER_NOT_FOUND, MAX_LEVEL, ITEM_NOT_AVAILABLE, INVALID_INPUT, UPDATE_FAILED, SYSTEM_ERROR
	}

	public static final class TrainingResult {

		private final TrainingStatus status;
		private final int itemId;
		private final int quantity;
		private final int totalGainedExp;
		private final int beforeLevel;
		private final int afterLevel;

		private TrainingResult(
				TrainingStatus status,
				int itemId,
				int quantity,
				int totalGainedExp,
				int beforeLevel,
				int afterLevel) {

			this.status = status;
			this.itemId = itemId;
			this.quantity = quantity;
			this.totalGainedExp = totalGainedExp;
			this.beforeLevel = beforeLevel;
			this.afterLevel = afterLevel;
		}

		private static TrainingResult success(
				int itemId,
				int quantity,
				int totalGainedExp,
				int beforeLevel,
				int afterLevel) {

			return new TrainingResult(
					TrainingStatus.SUCCESS,
					itemId,
					quantity,
					totalGainedExp,
					beforeLevel,
					afterLevel);
		}

		private static TrainingResult failure(
				TrainingStatus status) {

			return new TrainingResult(
					status,
					0,
					0,
					0,
					0,
					0);
		}

		public TrainingStatus getStatus() {
			return status;
		}

		public int getItemId() {
			return itemId;
		}

		public int getQuantity() {
			return quantity;
		}

		public int getTotalGainedExp() {
			return totalGainedExp;
		}

		public int getBeforeLevel() {
			return beforeLevel;
		}

		public int getAfterLevel() {
			return afterLevel;
		}

		public boolean isLevelUp() {
			return afterLevel > beforeLevel;
		}
	}

	private static final class TrainingMonsterState {

		private final int rank;
		private final int exp;
		private final int level;

		private TrainingMonsterState(
				int rank,
				int exp,
				int level) {

			this.rank = rank;
			this.exp = exp;
			this.level = level;
		}

		private int getRank() {
			return rank;
		}

		private int getExp() {
			return exp;
		}

		private int getLevel() {
			return level;
		}
	}
}
