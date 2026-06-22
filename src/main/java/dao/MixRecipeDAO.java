package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.MixRecipe;
import util.DBManagerSSS;

public class MixRecipeDAO {

	public List<MixRecipe> findRecipeListPaging(
			int playerId,
			String monsterName,
			String sort,
			Integer element,
			Integer rank,
			int page,
			int limit) {

		List<MixRecipe> recipeList = new ArrayList<>();

		int offset = (page - 1) * limit;

		String sql = "SELECT "
				+ "m.mix_number, "
				+ "p1.monsterID AS parent1Id, "
				+ "p1.monster_name AS parent1Name, "
				+ "p2.monsterID AS parent2Id, "
				+ "p2.monster_name AS parent2Name, "
				+ "r.monsterID AS resultId, "
				+ "r.monster_name AS resultName, "
				+ "r.rank AS rank, "
				+ "r.elementID AS elementID, "
				+ "CASE "
				+ "WHEN mb.monsterID IS NULL "
				+ "THEN 0 "
				+ "ELSE 1 "
				+ "END AS discovered "
				+ "FROM mix_monster m "
				+ "INNER JOIN monster_master p1 "
				+ "ON m.mixmonster_1 = p1.monsterID "
				+ "INNER JOIN monster_master p2 "
				+ "ON m.mixmonster_2 = p2.monsterID "
				+ "INNER JOIN monster_master r "
				+ "ON m.result_monster = r.monsterID "
				+ "LEFT JOIN monster_book mb "
				+ "ON mb.monsterID = r.monsterID "
				+ "AND mb.playerID = ? "
				+ "WHERE 1 = 1 ";

		if (monsterName != null
				&& !monsterName.isBlank()) {

			sql += """
					AND (
					    p1.monster_name LIKE ?
					    OR p2.monster_name LIKE ?
					    OR r.monster_name LIKE ?
					)
					""";
		}

		if (element != null) {

			sql += "AND r.elementID = ? ";
		}

		if (rank != null) {

			sql += "AND r.rank = ? ";
		}

		if ("rankDesc".equals(
				sort)) {

			sql += "ORDER BY r.rank DESC ";

		} else if ("rankAsc".equals(
				sort)) {

			sql += "ORDER BY r.rank ASC ";

		} else if ("nameAsc".equals(
				sort)) {

			sql += "ORDER BY r.monster_name ASC ";

		} else if ("nameDesc".equals(
				sort)) {

			sql += "ORDER BY r.monster_name DESC ";

		} else {

			sql += "ORDER BY r.rank ASC, m.mix_number ";
		}

		sql += "OFFSET ? ROWS "
				+ "FETCH NEXT ? ROWS ONLY";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(
						sql)) {

			int index = 1;

			pstmt.setInt(
					index++,
					playerId);

			if (monsterName != null
					&& !monsterName.isBlank()) {

				pstmt.setString(
						index++,
						"%" + monsterName + "%");

				pstmt.setString(
						index++,
						"%" + monsterName + "%");

				pstmt.setString(
						index++,
						"%" + monsterName + "%");
			}

			if (element != null) {

				pstmt.setInt(
						index++,
						element);
			}

			if (rank != null) {

				pstmt.setInt(
						index++,
						rank);
			}

			pstmt.setInt(
					index++,
					offset);

			pstmt.setInt(
					index++,
					limit);

			try (
					ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					MixRecipe recipe = new MixRecipe();

					recipe.setMixNumber(
							rs.getInt(
									"mix_number"));

					recipe.setParent1Id(
							rs.getInt(
									"parent1Id"));

					recipe.setParent1Name(
							rs.getString(
									"parent1Name"));

					recipe.setParent2Id(
							rs.getInt(
									"parent2Id"));

					recipe.setParent2Name(
							rs.getString(
									"parent2Name"));

					recipe.setResultId(
							rs.getInt(
									"resultId"));

					recipe.setResultName(
							rs.getString(
									"resultName"));

					recipe.setRank(
							rs.getInt(
									"rank"));

					recipe.setElementId(
							rs.getInt(
									"elementID"));

					recipe.setDiscovered(
							rs.getInt(
									"discovered") == 1);

					recipeList.add(
							recipe);
				}
			}

		} catch (
				SQLException
				| ClassNotFoundException e) {

			e.printStackTrace();
		}

		return recipeList;
	}

	public int getRecipeCount(
			String monsterName,
			Integer element,
			Integer rank) {

		int count = 0;

		String sql = "SELECT COUNT(*) "
				+ "FROM mix_monster m "
				+ "INNER JOIN monster_master p1 "
				+ "ON m.mixmonster_1 = p1.monsterID "
				+ "INNER JOIN monster_master p2 "
				+ "ON m.mixmonster_2 = p2.monsterID "
				+ "INNER JOIN monster_master r "
				+ "ON m.result_monster = r.monsterID "
				+ "WHERE 1 = 1 ";

		if (monsterName != null
				&& !monsterName.isBlank()) {

			sql += """
					AND (
					    p1.monster_name LIKE ?
					    OR p2.monster_name LIKE ?
					    OR r.monster_name LIKE ?
					)
					""";
		}

		if (element != null) {

			sql += "AND r.elementID = ? ";
		}

		if (rank != null) {

			sql += "AND r.rank = ? ";
		}

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(
						sql)) {

			int index = 1;

			if (monsterName != null
					&& !monsterName.isBlank()) {

				pstmt.setString(
						index++,
						"%" + monsterName + "%");

				pstmt.setString(
						index++,
						"%" + monsterName + "%");

				pstmt.setString(
						index++,
						"%" + monsterName + "%");
			}

			if (element != null) {

				pstmt.setInt(
						index++,
						element);
			}

			if (rank != null) {

				pstmt.setInt(
						index++,
						rank);
			}

			try (
					ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {

					count = rs.getInt(
							1);
				}
			}

		} catch (
				SQLException
				| ClassNotFoundException e) {

			e.printStackTrace();
		}

		return count;
	}

}
