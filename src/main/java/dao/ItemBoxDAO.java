package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Item;
import model.ItemBox;
import util.DBManagerSSS;

public class ItemBoxDAO {

	private static final int EQUIPMENT_TICKET_ITEM_ID = 3;
	private static final int MONSTER_TICKET_ITEM_ID = 5;

	private static final String SQL_SELECT_ITEM_AMOUNT = """
			SELECT item_amount
			FROM itembox
			WHERE playerID = ?
			AND itemID = ?
			""";

	private static final String SQL_INSERT_ITEM = """
			INSERT INTO itembox (
				playerID,
				item_amount,
				itemID
			)
			VALUES (?, ?, ?)
			""";

	private static final String SQL_ADD_ITEM_AMOUNT = """
			UPDATE itembox
			SET item_amount = item_amount + ?
			WHERE playerID = ?
			AND itemID = ?
			""";

	private static final String SQL_COUNT_PLAYER_ITEMS = """
			SELECT COUNT(*) AS cnt
			FROM itembox
			WHERE playerID = ?
			""";

	private static final String SQL_FIND_BY_PLAYER_ID = """
			SELECT
				ib.itemboxID,
				ib.playerID,
				ib.item_amount,
				ib.itemID,
				im.item_name,
				im.item_type,
				im.item_effect,
				im.rarity,
				im.sell_price
			FROM itembox ib
			INNER JOIN item_master im
			ON ib.itemID = im.itemID
			WHERE ib.playerID = ?
			AND ib.item_amount > 0
			""";

	private static final String SQL_USE_ITEM_IF_ENOUGH = """
			UPDATE itembox
			SET item_amount = item_amount - ?
			WHERE playerID = ?
			AND itemID = ?
			AND item_amount >= ?
			""";

	private static final String SQL_FIND_ITEM_FOR_TRADE = """
			SELECT
				ib.itemboxID,
				ib.itemID,
				im.item_name,
				im.item_type,
				im.item_effect,
				ib.playerID,
				p.player_name
			FROM itembox ib
			JOIN item_master im
			ON ib.itemID = im.itemID
			JOIN player p
			ON p.playerID = ib.playerID
			WHERE ib.itemboxID = ?
			""";

	private static final String SQL_FIND_TRAINING_ITEMS = """
			SELECT
				ib.itemboxID,
				ib.playerID,
				ib.item_amount,
				im.itemID,
				im.item_name,
				im.item_exp
			FROM itembox ib
			JOIN item_master im
			ON ib.itemID = im.itemID
			WHERE ib.playerID = ?
			AND im.item_exp IS NOT NULL
			""";

	private static final String SQL_SELECT_ITEM_EXP = """
			SELECT item_exp
			FROM item_master
			WHERE itemID = ?
			""";

	public boolean addItem(
	        int playerId,
	        int itemId,
	        int quantity) {

	    if(quantity <= 0) {
	        return false;
	    }

	    try (Connection conn = DBManagerSSS.getConnection()) {
			if (existsItem(
					conn,
					playerId,
					itemId)) {

				return updateItemAmount(
						conn,
						playerId,
						itemId,
						quantity);
			}

			return insertItem(
					conn,
					playerId,
					itemId,
					quantity);

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public int getQuantity(
			int playerId,
			int itemId) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_SELECT_ITEM_AMOUNT)) {

			pStmt.setInt(1, playerId);
			pStmt.setInt(2, itemId);

			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("item_amount");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}

	public int getGachaTicketCount(int playerId) {

		return getQuantity(
				playerId,
				MONSTER_TICKET_ITEM_ID);
	}

	public int getTotalItemCount(int playerId) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_COUNT_PLAYER_ITEMS)) {

			pStmt.setInt(1, playerId);

			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("cnt");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}

	public List<ItemBox> findByPlayerId(int playerId) {

		List<ItemBox> itemList = new ArrayList<>();

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_FIND_BY_PLAYER_ID)) {

			pStmt.setInt(1, playerId);

			try (ResultSet rs = pStmt.executeQuery()) {
				while (rs.next()) {
					itemList.add(mapItemBoxWithMaster(rs));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return itemList;
	}

	public boolean useItem(
			int playerId,
			int itemId,
			int quantity) {

		if (quantity <= 0) {
			return false;
		}

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_USE_ITEM_IF_ENOUGH)) {

			pStmt.setInt(1, quantity);
			pStmt.setInt(2, playerId);
			pStmt.setInt(3, itemId);
			pStmt.setInt(4, quantity);

			return pStmt.executeUpdate() == 1;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public Item findItemForTrade(int targetItemBoxId) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_FIND_ITEM_FOR_TRADE)) {

			pStmt.setInt(1, targetItemBoxId);

			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return mapTradeItem(rs);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	public List<ItemBox> findTrainingItems(int playerId) {

		List<ItemBox> itemList = new ArrayList<>();

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_FIND_TRAINING_ITEMS)) {

			pStmt.setInt(1, playerId);

			try (ResultSet rs = pStmt.executeQuery()) {
				while (rs.next()) {
					itemList.add(mapTrainingItemBox(rs));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return itemList;
	}

	public int getItemExp(int itemId) {

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(SQL_SELECT_ITEM_EXP)) {

			pStmt.setInt(1, itemId);

			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("item_exp");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 0;
	}

	public int getEquipmentTicketCount(int playerId) {

		return getQuantity(
				playerId,
				EQUIPMENT_TICKET_ITEM_ID);
	}

	public int getMonsterTicketCount(int playerId) {

		return getQuantity(
				playerId,
				MONSTER_TICKET_ITEM_ID);
	}

	private boolean existsItem(
			Connection conn,
			int playerId,
			int itemId)
			throws SQLException {

		try (PreparedStatement pStmt = conn.prepareStatement(SQL_SELECT_ITEM_AMOUNT)) {

			pStmt.setInt(1, playerId);
			pStmt.setInt(2, itemId);

			try (ResultSet rs = pStmt.executeQuery()) {
				return rs.next();
			}
		}
	}

	private boolean insertItem(
			Connection conn,
			int playerId,
			int itemId,
			int quantity)
			throws SQLException {

		try (PreparedStatement pStmt = conn.prepareStatement(SQL_INSERT_ITEM)) {

			pStmt.setInt(1, playerId);
			pStmt.setInt(2, quantity);
			pStmt.setInt(3, itemId);

			return pStmt.executeUpdate() == 1;
		}
	}

	private boolean updateItemAmount(
			Connection conn,
			int playerId,
			int itemId,
			int quantity)
			throws SQLException {

		try (PreparedStatement pStmt = conn.prepareStatement(SQL_ADD_ITEM_AMOUNT)) {

			pStmt.setInt(1, quantity);
			pStmt.setInt(2, playerId);
			pStmt.setInt(3, itemId);

			return pStmt.executeUpdate() == 1;
		}
	}

	private ItemBox mapItemBoxWithMaster(ResultSet rs) throws SQLException {

		ItemBox item = new ItemBox();

		item.setItemboxID(rs.getInt("itemboxID"));
		item.setPlayerID(rs.getInt("playerID"));
		item.setItemAmount(rs.getInt("item_amount"));
		item.setItemID(rs.getInt("itemID"));
		item.setItemName(rs.getString("item_name"));
		item.setItemType(rs.getString("item_type"));
		item.setItemEffect(rs.getString("item_effect"));
		item.setRarity(rs.getInt("rarity"));
		item.setSellPrice(rs.getInt("sell_price"));

		return item;
	}

	private ItemBox mapTrainingItemBox(ResultSet rs) throws SQLException {

		ItemBox item = new ItemBox();

		item.setItemboxID(rs.getInt("itemboxID"));
		item.setPlayerID(rs.getInt("playerID"));
		item.setItemAmount(rs.getInt("item_amount"));
		item.setItemID(rs.getInt("itemID"));
		item.setItemName(rs.getString("item_name"));
		item.setItemExp(rs.getInt("item_exp"));

		return item;
	}

	private Item mapTradeItem(ResultSet rs) throws SQLException {

		return new Item(
				rs.getInt("itemboxID"),
				rs.getInt("itemID"),
				rs.getString("item_name"),
				rs.getString("item_type"),
				rs.getString("item_effect"),
				rs.getInt("playerID"),
				rs.getString("player_name"));
	}
}