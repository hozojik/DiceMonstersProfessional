package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Player;
import util.DBManagerSSS;

public class PlayerDAO {

	public Player login(
			String inputedName,
			String inputedPassword) {

		Player player = null;

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT *
					FROM player
					WHERE player_name = ?
					AND password = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setString(1, inputedName);
			pStmt.setString(2, inputedPassword);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {

				player = new Player(
						rs.getInt("playerID"),
						rs.getString("player_name"),
						rs.getString("password"),
						rs.getInt("skillID"),
						rs.getInt("gold"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return player;
	}

	public void update(
			Player player,
			String playerName,
			String password) {

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					UPDATE player
					SET player_name = ?,
					    password = ?
					WHERE playerID = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setString(1, playerName);
			pStmt.setString(2, password);
			pStmt.setInt(3, player.getPlayerId());

			pStmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void insert(Player player) {

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					INSERT INTO player(
						player_name,
						password,
						skillID
					)
					VALUES (?, ?, ?)
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setString(
					1,
					player.getPlayerName());

			pStmt.setString(
					2,
					player.getPassword());

			pStmt.setInt(
					3,
					player.getSkillId());

			pStmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Player findById(int playerID) {

		Player player = null;

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT *
					FROM player
					WHERE playerID = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, playerID);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {

				player = new Player(
						rs.getInt("playerID"),
						rs.getString("player_name"),
						rs.getString("password"),
						rs.getInt("skillID"),
						rs.getInt("gold"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return player;
	}

	public List<Player> findBattlePlayers(
			int loginPlayerId) {

		List<Player> playerList = new ArrayList<>();

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT *
					FROM player
					WHERE playerID <> ?
					ORDER BY playerID
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(
					1,
					loginPlayerId);

			ResultSet rs = pStmt.executeQuery();

			while (rs.next()) {

				Player player = new Player(
						rs.getInt("playerID"),
						rs.getString("player_name"),
						rs.getString("password"),
						rs.getInt("skillID"),
						rs.getInt("gold"));

				playerList.add(player);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return playerList;
	}

	public boolean existsPlayerName(
			String playerName) {

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT COUNT(*)
					FROM player
					WHERE player_name = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setString(
					1,
					playerName);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				return rs.getInt(1) > 0;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public int getPlayerCount() {

		int count = 0;

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT COUNT(*)
					FROM player
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				count = rs.getInt(1);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return count;
	}

	public boolean useGold(
			int playerID,
			int amount) {
		
		if(amount <= 0) {
		    return false;
		}

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					UPDATE player
					SET gold = gold - ?
					WHERE playerID = ?
					AND gold >= ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, amount);
			pStmt.setInt(2, playerID);
			pStmt.setInt(3, amount);

			return pStmt.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public int getGold(int playerID) {

		int gold = 0;

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					SELECT gold
					FROM player
					WHERE playerID = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, playerID);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				gold = rs.getInt("gold");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return gold;
	}

	public boolean addGold(
			int playerID,
			int amount) {
		
		if(amount <= 0) {
		    return false;
		}

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql = """
					UPDATE player
					SET gold = gold + ?
					WHERE playerID = ?
					""";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, amount);
			pStmt.setInt(2, playerID);

			return pStmt.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}
	
	//スキル変更
	public boolean updateSkill(int playerId, int skillId) {

	    String sql =
	            "UPDATE player "
	          + "SET skillID = ? "
	          + "WHERE playerID = ?";

	    try (
	            Connection con = DBManagerSSS.getConnection();
	            PreparedStatement pstmt = con.prepareStatement(sql)) {

	        pstmt.setInt(1, skillId);
	        pstmt.setInt(2, playerId);

	        int result = pstmt.executeUpdate();

	        return result == 1;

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

	    if (page < 1) {
	        page = 1;
	    }

	    if (limit < 1) {
	        limit = 10;
	    }

	    int offset = (page - 1) * limit;

	    try (Connection conn = DBManagerSSS.getConnection()) {

	        String sql = """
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

	        PreparedStatement pStmt = conn.prepareStatement(sql);

	        pStmt.setInt(1, loginPlayerId);

	        pStmt.setString(2, playerName);
	        pStmt.setString(3, playerName);
	        pStmt.setString(4, "%" + playerName + "%");

	        pStmt.setInt(5, offset);
	        pStmt.setInt(6, limit);

	        ResultSet rs = pStmt.executeQuery();

	        while (rs.next()) {

	            Player player = new Player(
	                    rs.getInt("playerID"),
	                    rs.getString("player_name"),
	                    rs.getString("password"),
	                    rs.getInt("skillID"),
	                    rs.getInt("gold"));

	            playerList.add(player);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return playerList;
	}
	
	public int countBattlePlayers(
	        int loginPlayerId,
	        String playerName) {

	    int count = 0;

	    try (Connection conn = DBManagerSSS.getConnection()) {

	        String sql = """
	                SELECT COUNT(*) AS playerCount
	                FROM player
	                WHERE playerID <> ?
	                AND (
	                    ? IS NULL
	                    OR ? = ''
	                    OR player_name LIKE ?
	                )
	                """;

	        PreparedStatement pStmt = conn.prepareStatement(sql);

	        pStmt.setInt(1, loginPlayerId);

	        pStmt.setString(2, playerName);
	        pStmt.setString(3, playerName);
	        pStmt.setString(4, "%" + playerName + "%");

	        ResultSet rs = pStmt.executeQuery();

	        if (rs.next()) {
	            count = rs.getInt("playerCount");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return count;
	}
}