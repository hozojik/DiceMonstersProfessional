package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Player;
import util.DBManagerSSS;

public class PlayerDAO {

	private static final int DEFAULT_PAGE = 1;
	private static final int DEFAULT_LIMIT = 10;

	private static final String SQL_LOGIN = """
			SELECT *
			FROM player
			WHERE player_name = ?
			AND password = ?
			""";

	private static final String SQL_UPDATE_PLAYER = """
			UPDATE player
			SET player_name = ?,
			    password = ?
			WHERE playerID = ?
			""";

	private static final String SQL_INSERT_PLAYER = """
			INSERT INTO player (
				player_name,
				password,
				skillID
			)
			VALUES (?, ?, ?)
			""";

	private static final String SQL_FIND_BY_ID = """
			SELECT *
			FROM player
			WHERE playerID = ?
			""";

	private static final String SQL_FIND_BATTLE_PLAYERS = """
			SELECT *
			FROM player
			WHERE playerID <> ?
			ORDER BY playerID
			""";

	private static final String SQL_EXISTS_PLAYER_NAME = """
			SELECT COUNT(*)
			FROM player
			WHERE player_name = ?
			""";

	private static final String SQL_COUNT_PLAYERS = """
			SELECT COUNT(*)
			FROM player
			""";

	private static final String SQL_USE_GOLD = """
			UPDATE player
			SET gold = gold - ?
			WHERE playerID = ?
			AND gold >= ?
			""";

	private static final String SQL_SELECT_GOLD = """
			SELECT gold
			FROM player
			WHERE playerID = ?
			""";

	private static final String SQL_ADD_GOLD = """
			UPDATE player
			SET gold = gold + ?
			WHERE playerID = ?
			""";

	private static final String SQL_UPDATE_SKILL = """
			UPDATE player
			SET skillID = ?
			WHERE playerID = ?
			""";

	private static final String SQL_FIND_BATTLE_PLAYERS_WITH_SEARCH = """
			SELECT
				playerID,
				player_name,
				password,
				skillID,
				gold
			FROM player
			WHERE playerID <> ?
			AND (
				? IS NULL
				OR ? = ''
				OR player_name LIKE ?
			)
			ORDER BY playerID
			OFFSET ? ROWS
			FETCH NEXT ? ROWS ONLY
			""";

	private static final String SQL_COUNT_BATTLE_PLAYERS_WITH_SEARCH = """
			SELECT COUNT(*) AS playerCount
			FROM player
			WHERE playerID <> ?
			AND (
				? IS NULL
				OR ? = ''
				OR player_name LIKE ?
			)
			""";

	public Player login(
			String inputedName,
			String inputedPassword) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_LOGIN)) {

			pStmt.setString(1, inputedName);
			pStmt.setString(2, inputedPassword);

			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return mapPlayer(rs);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public void update(
			Player player,
			String playerName,
			String password) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_UPDATE_PLAYER)) {

			pStmt.setString(1, playerName);
			pStmt.setString(2, password);
			pStmt.setInt(3, player.getPlayerId());

			pStmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void insert(Player player) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_INSERT_PLAYER)) {

			pStmt.setString(1, player.getPlayerName());
			pStmt.setString(2, player.getPassword());
			pStmt.setInt(3, player.getSkillId());

			pStmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Player findById(int playerId) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_FIND_BY_ID)) {

			pStmt.setInt(1, playerId);

			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return mapPlayer(rs);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public List<Player> findBattlePlayers(int loginPlayerId) {

		List<Player> playerList = new ArrayList<>();

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_FIND_BATTLE_PLAYERS)) {

			pStmt.setInt(1, loginPlayerId);

			try (ResultSet rs = pStmt.executeQuery()) {
				while (rs.next()) {
					playerList.add(mapPlayer(rs));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return playerList;
	}

	public boolean existsPlayerName(String playerName) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_EXISTS_PLAYER_NAME)) {

			pStmt.setString(1, playerName);

			try (ResultSet rs = pStmt.executeQuery()) {
				return rs.next() && rs.getInt(1) > 0;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public int getPlayerCount() {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_COUNT_PLAYERS);
				ResultSet rs = pStmt.executeQuery()) {

			if (rs.next()) {
				return rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}

	public boolean useGold(
			int playerId,
			int amount) {

		if (amount <= 0) {
			return false;
		}

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_USE_GOLD)) {

			pStmt.setInt(1, amount);
			pStmt.setInt(2, playerId);
			pStmt.setInt(3, amount);

			return pStmt.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public int getGold(int playerId) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_SELECT_GOLD)) {

			pStmt.setInt(1, playerId);

			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("gold");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}

	public boolean addGold(
			int playerId,
			int amount) {

		if (amount <= 0) {
			return false;
		}

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_ADD_GOLD)) {

			pStmt.setInt(1, amount);
			pStmt.setInt(2, playerId);

			return pStmt.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public boolean updateSkill(
			int playerId,
			int skillId) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_UPDATE_SKILL)) {

			pStmt.setInt(1, skillId);
			pStmt.setInt(2, playerId);

			return pStmt.executeUpdate() == 1;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Player> findBattlePlayers(
			int loginPlayerId,
			String playerName,
			int page,
			int limit) {

		List<Player> playerList = new ArrayList<>();

		int safePage = normalizePage(page);
		int safeLimit = normalizeLimit(limit);
		int offset = calculateOffset(
				safePage,
				safeLimit);

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_FIND_BATTLE_PLAYERS_WITH_SEARCH)) {

			setBattlePlayersSearchParameters(
					pStmt,
					loginPlayerId,
					playerName,
					offset,
					safeLimit);

			try (ResultSet rs = pStmt.executeQuery()) {
				while (rs.next()) {
					playerList.add(mapPlayer(rs));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return playerList;
	}

	public int countBattlePlayers(
			int loginPlayerId,
			String playerName) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_COUNT_BATTLE_PLAYERS_WITH_SEARCH)) {

			pStmt.setInt(1, loginPlayerId);
			pStmt.setString(2, playerName);
			pStmt.setString(3, playerName);
			pStmt.setString(4, toLikeKeyword(playerName));

			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("playerCount");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}

	private Player mapPlayer(ResultSet rs) throws SQLException {

		return new Player(
				rs.getInt("playerID"),
				rs.getString("player_name"),
				rs.getString("password"),
				rs.getInt("skillID"),
				rs.getInt("gold"));
	}

	private int normalizePage(int page) {

		if (page < 1) {
			return DEFAULT_PAGE;
		}

		return page;
	}

	private int normalizeLimit(int limit) {

		if (limit < 1) {
			return DEFAULT_LIMIT;
		}

		return limit;
	}

	private int calculateOffset(
			int page,
			int limit) {

		return (page - 1) * limit;
	}

	private void setBattlePlayersSearchParameters(
			PreparedStatement pStmt,
			int loginPlayerId,
			String playerName,
			int offset,
			int limit)
			throws SQLException {

		pStmt.setInt(1, loginPlayerId);
		pStmt.setString(2, playerName);
		pStmt.setString(3, playerName);
		pStmt.setString(4, toLikeKeyword(playerName));
		pStmt.setInt(5, offset);
		pStmt.setInt(6, limit);
	}

	private String toLikeKeyword(String keyword) {

		return "%" + keyword + "%";
	}
}