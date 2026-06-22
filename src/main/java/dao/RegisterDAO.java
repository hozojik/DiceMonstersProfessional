package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Player;
import util.DBManagerSSS;
import util.PasswordUtil;

public class RegisterDAO {

	public boolean existsUserName(String playerName) {
		String sql = "SELECT playerID FROM player WHERE player_name = ?";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setString(1, playerName);

			try (ResultSet rs = pStmt.executeQuery()) {
				return rs.next();
			}

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public int create(Player player) {

		String sql = "INSERT INTO player "
				+ "(player_name,password,skillID) "
				+ "VALUES(?,?,?)";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pStmt = conn.prepareStatement(
						sql,
						PreparedStatement.RETURN_GENERATED_KEYS)) {

			String hashedPassword = PasswordUtil.hashPassword(
					player.getPassword());

			pStmt.setString(
					1,
					player.getPlayerName());

			pStmt.setString(
					2,
					hashedPassword);

			pStmt.setInt(
					3,
					1);

			int result = pStmt.executeUpdate();

			if (result != 1) {

				return -1;
			}

			ResultSet rs = pStmt.getGeneratedKeys();

			if (rs.next()) {

				return rs.getInt(1);
			}

			return -1;

		} catch (Exception e) {

			e.printStackTrace();

			return -1;
		}
	}
}