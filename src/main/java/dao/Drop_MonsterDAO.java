package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import model.battle.BattleResult;
import model.battle.DropItem;
import util.DBManagerSSS;

public class Drop_MonsterDAO {

	public BattleResult createBattleResult(
			boolean win,
			int elementId,
			int rank) {

		BattleResult result = new BattleResult();

		if (!win) {
			return result;
		}

		String sql = "SELECT "
				+ "d.drop_type AS dropType, "
				+ "d.itemID AS itemId, "
				+ "d.min_amount AS minAmount, "
				+ "d.max_amount AS maxAmount, "
				+ "d.drop_rate AS dropRate, "
				+ "i.item_name AS itemName "
				+ "FROM drop_monster d "
				+ "LEFT JOIN item_master i "
				+ "ON d.itemID = i.itemID "
				+ "WHERE d.elementID = ? "
				+ "AND d.rank = ?";

		int exp = 0;
		int gold = 0;

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, elementId);
			pstmt.setInt(2, rank);

			try (ResultSet rs = pstmt.executeQuery()) {

				Random random = new Random();

				while (rs.next()) {

					String dropType = rs.getString("dropType");

					int amount = randomAmount(
							rs.getInt("minAmount"),
							rs.getInt("maxAmount"),
							random);

					double dropRate = rs.getDouble("dropRate");

					switch (dropType) {

					case "exp":

						exp += amount;
						break;

					case "gold":

						gold += amount;
						break;

					case "item":

						if (Math.random() <= dropRate) {

							DropItem item = new DropItem(
									rs.getInt("itemId"),
									rs.getString("itemName"),
									amount);

							result.addDropItem(item);
						}
						break;
					}
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		result.setExp(exp);
		result.setGold(gold);

		return result;
	}

	private int randomAmount(
			int min,
			int max,
			Random random) {

		return random.nextInt(max - min + 1)
				+ min;
	}
}
