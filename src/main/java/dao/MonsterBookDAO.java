package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import util.DBManagerSSS;

public class MonsterBookDAO {

	public boolean registerMonster(
			int playerId,
			int monsterId) {

		String sql = """
				IF NOT EXISTS (
					SELECT 1
					FROM monster_book
					WHERE playerID = ?
					AND monsterID = ?
				)
				INSERT INTO monster_book (
					playerID,
					monsterID
				)
				VALUES (?, ?)
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, playerId);
			pstmt.setInt(2, monsterId);
			pstmt.setInt(3, playerId);
			pstmt.setInt(4, monsterId);

			pstmt.executeUpdate();

			return true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	public List<Integer> findDiscoveredMonsterIds(
			int playerId) {

		List<Integer> monsterIdList = new ArrayList<>();

		String sql = """
				SELECT monsterID
				FROM monster_book
				WHERE playerID = ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, playerId);

			try (
					ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					monsterIdList.add(
							rs.getInt(
									"monsterID"));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monsterIdList;
	}

	public int getDiscoveryCount(
			int playerId) {

		String sql = """
				SELECT COUNT(*)
				FROM monster_book
				WHERE playerID = ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, playerId);

			try (
					ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {
					return rs.getInt(1);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}
}