package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.KozinMonster;
import model.MonsterTrade;
import util.DBManagerSSS;

public class MonsterTradeDAO {

	public enum TradeCreateResult {
		SUCCESS, OUT_MONSTER_NOT_OWNED, WANTED_MONSTER_NOT_FOUND, ALREADY_LISTED, FAILED
	}

	public enum TradeCompletionResult {
		SUCCESS, TRADE_NOT_FOUND, OWN_TRADE, OUT_MONSTER_NOT_OWNED, APPLICANT_MONSTER_NOT_OWNED, CONDITION_NOT_MET, TRADE_DELETE_FAILED, FAILED
	}

	public enum TradeDeleteResult {
		SUCCESS, TRADE_NOT_FOUND, NOT_OWNER, FAILED
	}

	public List<MonsterTrade> findAll(int playerId) {
		List<MonsterTrade> monsterTradeList = new ArrayList<>();

		String sql = """
				SELECT
					mt.*,
					p.player_name AS createPlayerName,
					outm.monster_name AS outMonsterName,
					inm.monster_name AS inMonsterName,
					outmb.level AS outMonsterLevel,
					outm.rank AS outMonsterRank,
					inm.rank AS inMonsterRank,
					oute.element_name AS outElement,
					ine.element_name AS inElement
				FROM MonsterTrade mt
				INNER JOIN player p
					ON mt.create_playerID = p.playerID
				INNER JOIN monsterbox outmb
					ON mt.out_monsterID = outmb.monsterbox_ID
				INNER JOIN monster_master outm
					ON outmb.monsterID = outm.monsterID
				INNER JOIN element_master oute
					ON outm.elementID = oute.elementID
				INNER JOIN monster_master inm
					ON mt.in_monsterID = inm.monsterID
				INNER JOIN element_master ine
					ON inm.elementID = ine.elementID
				WHERE mt.create_playerID <> ?
				AND outmb.playerID = mt.create_playerID
				""";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, playerId);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					MonsterTrade trade = mapTrade(rs);
					trade.setCreatePlayerName(rs.getString("createPlayerName"));
					setTradeDisplayInformation(trade, rs);
					monsterTradeList.add(trade);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monsterTradeList;
	}

	public MonsterTrade findByMonsterTradeId(int monsterTradeId) {
		String sql = """
				SELECT
					mt.monster_tradeID,
					mt.out_monsterID,
					mt.in_monsterID,
					mt.create_playerID
				FROM MonsterTrade mt
				INNER JOIN monsterbox mb
					ON mt.out_monsterID = mb.monsterbox_ID
				WHERE mt.monster_tradeID = ?
				AND mb.playerID = mt.create_playerID
				""";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, monsterTradeId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return mapTrade(rs);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public TradeCreateResult createTradeSecure(
			int outMonsterBoxId,
			int wantedMonsterId,
			int createPlayerId) {

		try (Connection conn = DBManagerSSS.getConnection()) {
			conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
			conn.setAutoCommit(false);

			try {
				if (!ownsMonsterForUpdate(conn, outMonsterBoxId, createPlayerId)) {
					conn.rollback();
					return TradeCreateResult.OUT_MONSTER_NOT_OWNED;
				}

				if (!wantedMonsterExists(conn, wantedMonsterId)) {
					conn.rollback();
					return TradeCreateResult.WANTED_MONSTER_NOT_FOUND;
				}

				if (isMonsterAlreadyListed(conn, outMonsterBoxId)) {
					conn.rollback();
					return TradeCreateResult.ALREADY_LISTED;
				}

				String sql = """
						INSERT INTO MonsterTrade (
							out_monsterID,
							in_monsterID,
							create_playerID
						)
						VALUES (?, ?, ?)
						""";

				try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
					pstmt.setInt(1, outMonsterBoxId);
					pstmt.setInt(2, wantedMonsterId);
					pstmt.setInt(3, createPlayerId);

					if (pstmt.executeUpdate() != 1) {
						conn.rollback();
						return TradeCreateResult.FAILED;
					}
				}

				conn.commit();
				return TradeCreateResult.SUCCESS;

			} catch (Exception e) {
				rollbackQuietly(conn);
				e.printStackTrace();
				return TradeCreateResult.FAILED;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return TradeCreateResult.FAILED;
		}
	}

	public TradeCompletionResult completeTradeSecure(
			int monsterTradeId,
			int applicantPlayerId,
			int applicantMonsterBoxId) {

		try (Connection conn = DBManagerSSS.getConnection()) {
			conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
			conn.setAutoCommit(false);

			try {
				TradeState tradeState = findTradeStateForUpdate(conn, monsterTradeId);

				if (tradeState == null) {
					conn.rollback();
					return TradeCompletionResult.TRADE_NOT_FOUND;
				}

				if (tradeState.getCreatePlayerId() == applicantPlayerId) {
					conn.rollback();
					return TradeCompletionResult.OWN_TRADE;
				}

				List<MonsterOwnershipState> monsterStates = findMonsterStatesForUpdate(
						conn,
						tradeState.getOutMonsterBoxId(),
						applicantMonsterBoxId);

				MonsterOwnershipState outMonsterState = findMonsterState(
						monsterStates,
						tradeState.getOutMonsterBoxId());

				MonsterOwnershipState applicantMonsterState = findMonsterState(
						monsterStates,
						applicantMonsterBoxId);

				if (outMonsterState == null
						|| outMonsterState.getPlayerId() != tradeState.getCreatePlayerId()) {

					conn.rollback();
					return TradeCompletionResult.OUT_MONSTER_NOT_OWNED;
				}

				if (applicantMonsterState == null
						|| applicantMonsterState.getPlayerId() != applicantPlayerId) {

					conn.rollback();
					return TradeCompletionResult.APPLICANT_MONSTER_NOT_OWNED;
				}

				if (applicantMonsterState.getMonsterId() != tradeState.getWantedMonsterId()) {
					conn.rollback();
					return TradeCompletionResult.CONDITION_NOT_MET;
				}

				boolean outMonsterUpdated = updateMonsterOwner(
						conn,
						tradeState.getOutMonsterBoxId(),
						tradeState.getCreatePlayerId(),
						applicantPlayerId);

				boolean applicantMonsterUpdated = updateMonsterOwner(
						conn,
						applicantMonsterBoxId,
						applicantPlayerId,
						tradeState.getCreatePlayerId());

				boolean outEquipmentUpdated = updateEquipmentOwner(
						conn,
						outMonsterState.getEquipmentBoxId(),
						tradeState.getCreatePlayerId(),
						applicantPlayerId);

				boolean applicantEquipmentUpdated = updateEquipmentOwner(
						conn,
						applicantMonsterState.getEquipmentBoxId(),
						applicantPlayerId,
						tradeState.getCreatePlayerId());

				if (!outMonsterUpdated
						|| !applicantMonsterUpdated
						|| !outEquipmentUpdated
						|| !applicantEquipmentUpdated) {

					conn.rollback();
					return TradeCompletionResult.FAILED;
				}

				boolean currentTradeDeleted = deleteTradeWithinTransaction(
						conn,
						monsterTradeId,
						tradeState.getCreatePlayerId(),
						tradeState.getOutMonsterBoxId());

				if (!currentTradeDeleted) {
					conn.rollback();
					return TradeCompletionResult.TRADE_DELETE_FAILED;
				}

				deleteStaleListings(
						conn,
						tradeState.getOutMonsterBoxId(),
						applicantMonsterBoxId);

				conn.commit();
				return TradeCompletionResult.SUCCESS;

			} catch (Exception e) {
				rollbackQuietly(conn);
				e.printStackTrace();
				return TradeCompletionResult.FAILED;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return TradeCompletionResult.FAILED;
		}
	}

	public TradeDeleteResult deleteTradeSecure(int monsterTradeId, int playerId) {
		try (Connection conn = DBManagerSSS.getConnection()) {
			conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
			conn.setAutoCommit(false);

			try {
				TradeState tradeState = findTradeStateForUpdate(conn, monsterTradeId);

				if (tradeState == null) {
					conn.rollback();
					return TradeDeleteResult.TRADE_NOT_FOUND;
				}

				if (tradeState.getCreatePlayerId() != playerId) {
					conn.rollback();
					return TradeDeleteResult.NOT_OWNER;
				}

				boolean deleted = deleteTradeWithinTransaction(
						conn,
						monsterTradeId,
						playerId,
						tradeState.getOutMonsterBoxId());

				if (!deleted) {
					conn.rollback();
					return TradeDeleteResult.FAILED;
				}

				conn.commit();
				return TradeDeleteResult.SUCCESS;

			} catch (Exception e) {
				rollbackQuietly(conn);
				e.printStackTrace();
				return TradeDeleteResult.FAILED;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return TradeDeleteResult.FAILED;
		}
	}

	public List<MonsterTrade> findMyTrade(int playerId) {
		List<MonsterTrade> tradeList = new ArrayList<>();

		String sql = """
				SELECT
					mt.*,
					outm.monster_name AS outMonsterName,
					inm.monster_name AS inMonsterName,
					outmb.level AS outMonsterLevel,
					outm.rank AS outMonsterRank,
					inm.rank AS inMonsterRank,
					oute.element_name AS outElement,
					ine.element_name AS inElement
				FROM MonsterTrade mt
				INNER JOIN monsterbox outmb
					ON mt.out_monsterID = outmb.monsterbox_ID
				INNER JOIN monster_master outm
					ON outmb.monsterID = outm.monsterID
				INNER JOIN element_master oute
					ON outm.elementID = oute.elementID
				INNER JOIN monster_master inm
					ON mt.in_monsterID = inm.monsterID
				INNER JOIN element_master ine
					ON inm.elementID = ine.elementID
				WHERE mt.create_playerID = ?
				AND outmb.playerID = mt.create_playerID
				""";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, playerId);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					MonsterTrade trade = mapTrade(rs);
					setTradeDisplayInformation(trade, rs);
					tradeList.add(trade);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return tradeList;
	}

	/*
	 * 既存クラスからの呼び出し互換性を維持するため残す。
	 * 新しいトレード作成処理ではcreateTradeSecureを使用する。
	 */
	@Deprecated
	public boolean createTrade(int outMonsterBoxId, int inMonsterId, int createPlayerId) {
		return createTradeSecure(
				outMonsterBoxId,
				inMonsterId,
				createPlayerId) == TradeCreateResult.SUCCESS;
	}

	/*
	 * 既存クラスからの呼び出し互換性を維持するため残す。
	 * 新しいトレード処理ではcompleteTradeSecureを使用する。
	 */
	@Deprecated
	public boolean completeTrade(KozinMonster outMonster, KozinMonster inMonster) {
		try (Connection conn = DBManagerSSS.getConnection()) {
			conn.setAutoCommit(false);

			try {
				boolean outMonsterUpdated = updateMonsterOwner(
						conn,
						outMonster.getMonsterBoxId(),
						outMonster.getPlayerId(),
						inMonster.getPlayerId());

				boolean inMonsterUpdated = updateMonsterOwner(
						conn,
						inMonster.getMonsterBoxId(),
						inMonster.getPlayerId(),
						outMonster.getPlayerId());

				if (outMonsterUpdated && inMonsterUpdated) {
					conn.commit();
					return true;
				}

				conn.rollback();
				return false;

			} catch (Exception e) {
				rollbackQuietly(conn);
				e.printStackTrace();
				return false;
			}

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/*
	 * 既存クラスからの呼び出し互換性を維持するため残す。
	 * 新しい削除処理ではdeleteTradeSecureを使用する。
	 */
	@Deprecated
	public boolean deleteTrade(int monsterTradeId) {
		String sql = """
				DELETE FROM MonsterTrade
				WHERE monster_tradeID = ?
				""";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, monsterTradeId);
			return pstmt.executeUpdate() == 1;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	private boolean ownsMonsterForUpdate(
			Connection conn,
			int monsterBoxId,
			int playerId)
			throws SQLException {

		String sql = """
				SELECT monsterbox_ID
				FROM monsterbox WITH (UPDLOCK, HOLDLOCK)
				WHERE monsterbox_ID = ?
				AND playerID = ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, monsterBoxId);
			pstmt.setInt(2, playerId);

			try (ResultSet rs = pstmt.executeQuery()) {
				return rs.next();
			}
		}
	}

	private boolean wantedMonsterExists(Connection conn, int monsterId)
			throws SQLException {

		String sql = """
				SELECT 1
				FROM monster_master
				WHERE monsterID = ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, monsterId);

			try (ResultSet rs = pstmt.executeQuery()) {
				return rs.next();
			}
		}
	}

	private boolean isMonsterAlreadyListed(Connection conn, int monsterBoxId)
			throws SQLException {

		String sql = """
				SELECT 1
				FROM MonsterTrade WITH (UPDLOCK, HOLDLOCK)
				WHERE out_monsterID = ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, monsterBoxId);

			try (ResultSet rs = pstmt.executeQuery()) {
				return rs.next();
			}
		}
	}

	private TradeState findTradeStateForUpdate(Connection conn, int monsterTradeId)
			throws SQLException {

		String sql = """
				SELECT
					out_monsterID,
					in_monsterID,
					create_playerID
				FROM MonsterTrade WITH (UPDLOCK, HOLDLOCK)
				WHERE monster_tradeID = ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, monsterTradeId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (!rs.next()) {
					return null;
				}

				return new TradeState(
						rs.getInt("out_monsterID"),
						rs.getInt("in_monsterID"),
						rs.getInt("create_playerID"));
			}
		}
	}

	private List<MonsterOwnershipState> findMonsterStatesForUpdate(
			Connection conn,
			int firstMonsterBoxId,
			int secondMonsterBoxId)
			throws SQLException {

		List<MonsterOwnershipState> monsterStates = new ArrayList<>();

		String sql = """
				SELECT
					monsterbox_ID,
					playerID,
					monsterID,
					equipmentboxID
				FROM monsterbox WITH (UPDLOCK, HOLDLOCK)
				WHERE monsterbox_ID IN (?, ?)
				ORDER BY monsterbox_ID
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, firstMonsterBoxId);
			pstmt.setInt(2, secondMonsterBoxId);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					Object equipmentBoxIdValue = rs.getObject("equipmentboxID");

					Integer equipmentBoxId = equipmentBoxIdValue == null
							? null
							: ((Number) equipmentBoxIdValue).intValue();

					monsterStates.add(new MonsterOwnershipState(
							rs.getInt("monsterbox_ID"),
							rs.getInt("playerID"),
							rs.getInt("monsterID"),
							equipmentBoxId));
				}
			}
		}

		return monsterStates;
	}

	private MonsterOwnershipState findMonsterState(
			List<MonsterOwnershipState> monsterStates,
			int monsterBoxId) {

		for (MonsterOwnershipState monsterState : monsterStates) {
			if (monsterState.getMonsterBoxId() == monsterBoxId) {
				return monsterState;
			}
		}

		return null;
	}

	private boolean updateMonsterOwner(
			Connection conn,
			int monsterBoxId,
			int currentPlayerId,
			int newPlayerId)
			throws SQLException {

		String sql = """
				UPDATE monsterbox
				SET playerID = ?
				WHERE monsterbox_ID = ?
				AND playerID = ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, newPlayerId);
			pstmt.setInt(2, monsterBoxId);
			pstmt.setInt(3, currentPlayerId);

			return pstmt.executeUpdate() == 1;
		}
	}

	private boolean updateEquipmentOwner(
			Connection conn,
			Integer equipmentBoxId,
			int currentPlayerId,
			int newPlayerId)
			throws SQLException {

		if (equipmentBoxId == null) {
			return true;
		}

		String sql = """
				UPDATE equipmentbox
				SET playerID = ?
				WHERE equipmentboxID = ?
				AND playerID = ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, newPlayerId);
			pstmt.setInt(2, equipmentBoxId);
			pstmt.setInt(3, currentPlayerId);

			return pstmt.executeUpdate() == 1;
		}
	}

	private boolean deleteTradeWithinTransaction(
			Connection conn,
			int monsterTradeId,
			int createPlayerId,
			int outMonsterBoxId)
			throws SQLException {

		String sql = """
				DELETE FROM MonsterTrade
				WHERE monster_tradeID = ?
				AND create_playerID = ?
				AND out_monsterID = ?
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, monsterTradeId);
			pstmt.setInt(2, createPlayerId);
			pstmt.setInt(3, outMonsterBoxId);

			return pstmt.executeUpdate() == 1;
		}
	}

	private void deleteStaleListings(
			Connection conn,
			int outMonsterBoxId,
			int applicantMonsterBoxId)
			throws SQLException {

		String sql = """
				DELETE FROM MonsterTrade
				WHERE out_monsterID IN (?, ?)
				""";

		try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, outMonsterBoxId);
			pstmt.setInt(2, applicantMonsterBoxId);
			pstmt.executeUpdate();
		}
	}

	private MonsterTrade mapTrade(ResultSet rs) throws SQLException {
		return new MonsterTrade(
				rs.getInt("monster_tradeID"),
				rs.getInt("out_monsterID"),
				rs.getInt("in_monsterID"),
				rs.getInt("create_playerID"));
	}

	private void setTradeDisplayInformation(MonsterTrade trade, ResultSet rs)
			throws SQLException {

		trade.setOutMonsterName(rs.getString("outMonsterName"));
		trade.setInMonsterName(rs.getString("inMonsterName"));
		trade.setOutMonsterLevel(rs.getInt("outMonsterLevel"));
		trade.setInMonsterLevel(0);
		trade.setOutMonsterRank(rs.getInt("outMonsterRank"));
		trade.setInMonsterRank(rs.getInt("inMonsterRank"));
		trade.setOutElement(rs.getString("outElement"));
		trade.setInElement(rs.getString("inElement"));
	}

	private void rollbackQuietly(Connection conn) {
		try {
			conn.rollback();

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private static class TradeState {

		private final int outMonsterBoxId;
		private final int wantedMonsterId;
		private final int createPlayerId;

		private TradeState(
				int outMonsterBoxId,
				int wantedMonsterId,
				int createPlayerId) {

			this.outMonsterBoxId = outMonsterBoxId;
			this.wantedMonsterId = wantedMonsterId;
			this.createPlayerId = createPlayerId;
		}

		private int getOutMonsterBoxId() {
			return outMonsterBoxId;
		}

		private int getWantedMonsterId() {
			return wantedMonsterId;
		}

		private int getCreatePlayerId() {
			return createPlayerId;
		}
	}

	private static class MonsterOwnershipState {

		private final int monsterBoxId;
		private final int playerId;
		private final int monsterId;
		private final Integer equipmentBoxId;

		private MonsterOwnershipState(
				int monsterBoxId,
				int playerId,
				int monsterId,
				Integer equipmentBoxId) {

			this.monsterBoxId = monsterBoxId;
			this.playerId = playerId;
			this.monsterId = monsterId;
			this.equipmentBoxId = equipmentBoxId;
		}

		private int getMonsterBoxId() {
			return monsterBoxId;
		}

		private int getPlayerId() {
			return playerId;
		}

		private int getMonsterId() {
			return monsterId;
		}

		private Integer getEquipmentBoxId() {
			return equipmentBoxId;
		}
	}
}
