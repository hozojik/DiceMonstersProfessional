package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Item;
import model.ItemTrade;
import util.DBManagerSSS;

public class ItemTradeDAO {

// in：自分 out：交換先プレイヤー

public List<ItemTrade> findAll(int playerId) {

	List<ItemTrade> itemTradeList =
			new ArrayList<>();

	try (Connection conn =
			DBManagerSSS.getConnection()) {

		// 修正内容
		// ・player.player.playerID → player.playerID
		// ・HAVING → WHERE
		// ・SQL文にスペース追加
		// ・プレースホルダ設定

		String sql =
				"SELECT it.item_tradeID, " +
				"       it.out_itemID, " +
				"       it.in_itemID " +
				"FROM ItemTrade it " +
				"JOIN itembox ib " +
				"ON it.out_itemID = ib.itemboxID " +
				"WHERE ib.playerID = ?";

		PreparedStatement pStmt =
				conn.prepareStatement(sql);

		pStmt.setInt(1, playerId);

		ResultSet rs =
				pStmt.executeQuery();

		while (rs.next()) {

			int itemTradeId =
					rs.getInt(
							"item_tradeID");

			int outItemId =
					rs.getInt(
							"out_itemID");

			int inItemId =
					rs.getInt(
							"in_itemID");

			ItemTrade itemTrade =
					new ItemTrade(
							itemTradeId,
							outItemId,
							inItemId);

			itemTradeList.add(itemTrade);
		}

	} catch (Exception e) {

		e.printStackTrace();
		return null;
	}

	return itemTradeList;
}

public ItemTrade findByItemTradeId(
		int targetItemTradeId) {

	ItemTrade itemTrade = null;

	try (Connection conn =
			DBManagerSSS.getConnection()) {

		String sql =
				"SELECT * " +
				"FROM ItemTrade " +
				"WHERE item_tradeID = ?";

		PreparedStatement pStmt =
				conn.prepareStatement(sql);

		pStmt.setInt(
				1,
				targetItemTradeId);

		ResultSet rs =
				pStmt.executeQuery();

		if (rs.next()) {

			int itemTradeId =
					rs.getInt(
							"item_tradeID");

			int outItemId =
					rs.getInt(
							"out_itemID");

			int inItemId =
					rs.getInt(
							"in_itemID");

			itemTrade =
					new ItemTrade(
							itemTradeId,
							outItemId,
							inItemId);
		}

	} catch (Exception e) {

		e.printStackTrace();
		return null;
	}

	return itemTrade;
}

// アイテムトレード作成
public void createTrade(
		int outItemBoxId,
		int inItemBoxId) {

	try (Connection conn =
			DBManagerSSS.getConnection()) {

		String sql =
				"INSERT INTO ItemTrade " +
				"(out_itemID, in_itemID) " +
				"VALUES (?, ?)";

		PreparedStatement pStmt =
				conn.prepareStatement(sql);

		pStmt.setInt(
				1,
				outItemBoxId);

		pStmt.setInt(
				2,
				inItemBoxId);

		pStmt.executeUpdate();

	} catch (Exception e) {

		e.printStackTrace();
	}
}

// アイテムトレード完了
public void completeTrade(
		Item outItem,
		Item inItem) {

	try (Connection conn =
			DBManagerSSS.getConnection()) {

		// 修正：
		// UPDATE文を分離

		String sql =
				"UPDATE itembox " +
				"SET playerID = ? " +
				"WHERE itemboxID = ?";

		PreparedStatement pStmt =
				conn.prepareStatement(sql);

		// 自分のアイテムを相手へ渡す
		pStmt.setInt(
				1,
				outItem.getPlayerId());

		pStmt.setInt(
				2,
				inItem.getItemBoxId());

		pStmt.executeUpdate();

		// 相手のアイテムを自分へ渡す
		pStmt.setInt(
				1,
				inItem.getPlayerId());

		pStmt.setInt(
				2,
				outItem.getItemBoxId());

		pStmt.executeUpdate();

	} catch (Exception e) {

		e.printStackTrace();
	}
}

public void deleteTrade(
        int itemTradeId) {

    try(Connection conn =
            DBManagerSSS.getConnection()) {

        String sql =
            "DELETE FROM ItemTrade " +
            "WHERE item_tradeID = ?";

        PreparedStatement pStmt =
            conn.prepareStatement(sql);

        pStmt.setInt(
                1,
                itemTradeId);

        pStmt.executeUpdate();

    } catch(Exception e) {

        e.printStackTrace();
    }
}

}
