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

	public boolean addItem(int playerID, int itemID, int quantity) {
		try {
			Connection conn = DBManagerSSS.getConnection();

			// SQLの定義（itembox, item_amount, playerID, itemID）に修正
			String sql = "SELECT item_amount FROM itembox WHERE playerID = ? AND itemID = ?";
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setInt(1, playerID);
			pStmt.setInt(2, itemID);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {
				sql = "UPDATE itembox SET item_amount = item_amount + ? WHERE playerID = ? AND itemID = ?";
				pStmt = conn.prepareStatement(sql);
				pStmt.setInt(1, quantity);
				pStmt.setInt(2, playerID);
				pStmt.setInt(3, itemID);
			} else {
				sql = "INSERT INTO itembox (playerID, item_amount, itemID) VALUES (?, ?, ?)";
				pStmt = conn.prepareStatement(sql);
				pStmt.setInt(1, playerID);
				pStmt.setInt(2, quantity);
				pStmt.setInt(3, itemID);
			}

			return pStmt.executeUpdate() == 1;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public int getQuantity(int playerID, int itemID) {
		int quantity = 0;
		try {
			Connection conn = DBManagerSSS.getConnection();
			String sql = "SELECT item_amount FROM itembox WHERE playerID = ? AND itemID = ?";
			PreparedStatement pStmt = conn.prepareStatement(sql);
			pStmt.setInt(1, playerID);
			pStmt.setInt(2, itemID);

			ResultSet rs = pStmt.executeQuery();
			if (rs.next()) {
				quantity = rs.getInt("item_amount");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quantity;
	}

    public int getGachaTicketCount(
            int playerID) {

        return getQuantity(
                playerID,
                5);
    }
    public int getTotalItemCount(
            int playerID) {

        int count = 0;

        try {

            Connection conn =
                    DBManagerSSS.getConnection();

            String sql =
                    "SELECT COUNT(*) AS cnt " +
                    "FROM itembox " +
                    "WHERE playerID = ?";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(1, playerID);

            ResultSet rs =
                    pStmt.executeQuery();

            if(rs.next()) {

                count =
                        rs.getInt("cnt");
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return count;
    }
    
    public List<ItemBox> findByPlayerId(int playerID) {

        List<ItemBox> itemList =
                new ArrayList<>();

        try (
            Connection conn =
                    DBManagerSSS.getConnection()
        ) {

            String sql =
                "SELECT " +
                "ib.itemboxID, " +
                "ib.playerID, " +
                "ib.item_amount, " +
                "ib.itemID, " +
                "im.item_name, " +
                "im.item_type, " +
                "im.item_effect, " +
                "im.rarity, " +
                "im.sell_price " +
                "FROM itembox ib " +
                "INNER JOIN item_master im " +
                "ON ib.itemID = im.itemID " +
                "WHERE ib.playerID = ? " +
                "AND ib.item_amount > 0";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(1, playerID);

            ResultSet rs =
                    pStmt.executeQuery();

            while(rs.next()) {

                ItemBox item =
                        new ItemBox();

                item.setItemboxID(
                        rs.getInt("itemboxID"));

                item.setPlayerID(
                        rs.getInt("playerID"));

                item.setItemAmount(
                        rs.getInt("item_amount"));

                item.setItemID(
                        rs.getInt("itemID"));

                item.setItemName(
                        rs.getString("item_name"));

                item.setItemType(
                        rs.getString("item_type"));

                item.setItemEffect(
                        rs.getString("item_effect"));

                item.setRarity(
                        rs.getInt("rarity"));

                item.setSellPrice(
                        rs.getInt("sell_price"));

                itemList.add(item);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return itemList;
    }

 
	public boolean useItem(int playerID, int itemID, int quantity) {
		if (quantity <= 0) {
			return false;
		}
		try {
			Connection conn = DBManagerSSS.getConnection();
 
			int currentQuantity = getQuantity(playerID, itemID);
			if (currentQuantity < quantity) {
				return false;
			}
 
			String sql;
			PreparedStatement pStmt;
 
			if (currentQuantity == quantity) {

			    sql =
			        "UPDATE itembox " +
			        "SET item_amount = 0 " +
			        "WHERE playerID = ? " +
			        "AND itemID = ?";

			    pStmt =
			        conn.prepareStatement(sql);

			    pStmt.setInt(
			            1,
			            playerID);

			    pStmt.setInt(
			            2,
			            itemID);

			} else {

			    sql =
			        "UPDATE itembox " +
			        "SET item_amount = item_amount - ? " +
			        "WHERE playerID = ? " +
			        "AND itemID = ?";

			    pStmt =
			        conn.prepareStatement(sql);

			    pStmt.setInt(
			            1,
			            quantity);

			    pStmt.setInt(
			            2,
			            playerID);

			    pStmt.setInt(
			            3,
			            itemID);
			}
 
			return pStmt.executeUpdate() == 1;
 
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
    
    //小澤追加（トレードするアイテムの取得のため）
	public Item findItemForTrade(int targetItemBoxId) {

	    Item item = null;

	    String sql = """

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

	    try(Connection conn = DBManagerSSS.getConnection()) {

	        PreparedStatement pStmt =
	                conn.prepareStatement(sql);

	        pStmt.setInt(1, targetItemBoxId);

	        ResultSet rs =
	                pStmt.executeQuery();

	        if(rs.next()) {

	            int itemBoxId =
	                    rs.getInt("itemboxID");

	            int itemId =
	                    rs.getInt("itemID");

	            String itemName =
	                    rs.getString("item_name");

	            String itemType =
	                    rs.getString("item_type");

	            String itemEffect =
	                    rs.getString("item_effect");

	            int playerId =
	                    rs.getInt("playerID");

	            String playerName =
	                    rs.getString("player_name");

	            item = new Item(
	                    itemBoxId,
	                    itemId,
	                    itemName,
	                    itemType,
	                    itemEffect,
	                    playerId,
	                    playerName);
	        }

	    } catch(Exception e) {

	        e.printStackTrace();
	        return null;
	    }

	    return item;
	}
    //小澤ここまで
	
	
	//育成画面アイテム使用　寳蔵寺↓
	public List<ItemBox> findTrainingItems(int playerID) {
	    List<ItemBox> list = new ArrayList<>();

	    String sql =
	        "SELECT ib.itemboxID, ib.playerID, ib.item_amount, " +
	        "im.itemID, im.item_name, im.item_exp " +
	        "FROM itembox ib " +
	        "JOIN item_master im ON ib.itemID = im.itemID " +
	        "WHERE ib.playerID = ? " +
	        "AND im.item_exp IS NOT NULL";

	    try (Connection conn = DBManagerSSS.getConnection();
	         PreparedStatement pStmt = conn.prepareStatement(sql)) {

	        pStmt.setInt(1, playerID);

	        try (ResultSet rs = pStmt.executeQuery()) {

	            while (rs.next()) {
	                list.add(mapToItemBox(rs));
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}

	private ItemBox mapToItemBox(ResultSet rs) throws SQLException {

	    ItemBox item = new ItemBox();

	    item.setItemboxID(rs.getInt("itemboxID"));
	    item.setPlayerID(rs.getInt("playerID"));
	    item.setItemAmount(rs.getInt("item_amount"));
	    item.setItemID(rs.getInt("itemID"));

	    item.setItemName(rs.getString("item_name"));
	    item.setItemExp(rs.getInt("item_exp"));

	    return item;
	}
	
	public int getItemExp(int itemId) {
	    int exp = 0;
	    String sql = "SELECT item_exp FROM item_master WHERE itemID = ?";
	    try (Connection conn = DBManagerSSS.getConnection();
	         PreparedStatement pStmt = conn.prepareStatement(sql)) {
	        pStmt.setInt(1, itemId);
	        try (ResultSet rs = pStmt.executeQuery()) {
	            if (rs.next()) {
	                exp = rs.getInt("item_exp");
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return exp;
	}

	//育成画面アイテム使用　寳蔵寺↑
	
	//寳蔵寺作成ガチャ券使用分岐
	
	public int getEquipmentTicketCount(
	        int playerID) {

	    return getQuantity(
	            playerID,
	            3);
	}

	public int getMonsterTicketCount(
	        int playerID) {

	    return getQuantity(
	            playerID,
	            5);
	}
	
	//ガチャ券ここまで
}