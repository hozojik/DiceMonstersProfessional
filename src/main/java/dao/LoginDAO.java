package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Player;
import util.DBManagerSSS;
import util.PasswordUtil;

public class LoginDAO {

	public Player login(String userName, String password) {
		Player player = null;

		try (Connection conn = DBManagerSSS.getConnection()) {
			String sql = "SELECT * FROM player WHERE player_name = ?";
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setString(1, userName);
			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				String hashedPassword = PasswordUtil.hashPassword(password);
				if (hashedPassword.equals(rs.getString("password"))) {
					player = new Player(
						    rs.getInt("playerID"),
						    rs.getString("player_name"),
						    rs.getString("password"),
						    rs.getInt("skillID"),
						    rs.getInt("gold"));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return player;
	}
}