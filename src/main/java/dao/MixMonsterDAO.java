package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.KozinMonster;
import util.DBManagerSSS;

public class MixMonsterDAO {

	public int findResultMonsterId(
			int monsterId1,
			int monsterId2) {

		String sql = """
				SELECT result_monster
				FROM mix_monster
				WHERE
				(
					mixmonster_1 = ?
					AND mixmonster_2 = ?
				)
				OR
				(
					mixmonster_1 = ?
					AND mixmonster_2 = ?
				)
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, monsterId1);
			pstmt.setInt(2, monsterId2);
			pstmt.setInt(3, monsterId2);
			pstmt.setInt(4, monsterId1);

			try (ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {
					return rs.getInt("result_monster");
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return -1;
	}
	
	public KozinMonster findResultMonster(
			int monsterId1,
			int monsterId2) {

			String sql = """
					SELECT mm.monsterID,
					       mm.monster_name,
					       mm.rank,
					       mm.baseHp,
					       mm.baseAt,
					       em.element_name
					FROM mix_monster mix
					INNER JOIN monster_master mm
					    ON mix.result_monster = mm.monsterID
					LEFT JOIN element_master em
					    ON mm.elementID = em.elementID
					WHERE
					(
						mix.mixmonster_1 = ?
						AND mix.mixmonster_2 = ?
					)
					OR
					(
						mix.mixmonster_1 = ?
						AND mix.mixmonster_2 = ?
					)
					""";

			try (
					Connection conn = DBManagerSSS.getConnection();
					PreparedStatement pstmt =
							conn.prepareStatement(sql)) {

				pstmt.setInt(1, monsterId1);
				pstmt.setInt(2, monsterId2);
				pstmt.setInt(3, monsterId2);
				pstmt.setInt(4, monsterId1);

				try (ResultSet rs = pstmt.executeQuery()) {

					if (rs.next()) {

						return new KozinMonster(
								0,
								rs.getInt("monsterID"),
								rs.getString("monster_name"),
								rs.getInt("rank"),
								rs.getInt("baseHp"),
								rs.getInt("baseAt"),
								rs.getString("element_name"),
								0,
								1);
					}
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

			return null;

			}


}
