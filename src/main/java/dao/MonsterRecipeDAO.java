package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.MonsterRecipeMethod;
import util.DBManagerSSS;

public class MonsterRecipeDAO {

	public List<MonsterRecipeMethod> findByResultMonsterId(
			int resultMonsterId) {

		List<MonsterRecipeMethod> recipeList = new ArrayList<>();

		String sql = """
				SELECT
					parent1.monsterID AS parent1Id,
					parent1.monster_name AS parent1Name,
					parent2.monsterID AS parent2Id,
					parent2.monster_name AS parent2Name
				FROM mix_monster mix
				INNER JOIN monster_master parent1
					ON mix.mixmonster_1 = parent1.monsterID
				INNER JOIN monster_master parent2
					ON mix.mixmonster_2 = parent2.monsterID
				WHERE mix.result_monster = ?
				ORDER BY
					parent1.monster_name,
					parent2.monster_name
				""";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, resultMonsterId);

			try (ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					recipeList.add(
							new MonsterRecipeMethod(
									rs.getInt("parent1Id"),
									rs.getString("parent1Name"),
									rs.getInt("parent2Id"),
									rs.getString("parent2Name")));
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return recipeList;
	}
}
