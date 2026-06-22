package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.ItemMarket;
import util.DBManagerSSS;

public class ItemMarketDAO {

/**
 * 出品
 */
	public boolean createMarket(
	        int itemBoxId,
	        int price,
	        int itemAmount,
	        int sellerPlayerId) {

	    try(Connection conn =
	            DBManagerSSS.getConnection()) {

	        String sql =
	                "INSERT INTO item_market " +
	                "(item_boxID, price, item_amount, seller_playerID) " +
	                "VALUES (?, ?, ?, ?)";

	        PreparedStatement pStmt =
	                conn.prepareStatement(sql);

	        pStmt.setInt(1, itemBoxId);
	        pStmt.setInt(2, price);
	        pStmt.setInt(3, itemAmount);
	        pStmt.setInt(4, sellerPlayerId);

	        return pStmt.executeUpdate() > 0;

	    } catch(Exception e) {

	        e.printStackTrace();

	        return false;
	    }
	}

/**
 * 自分以外の出品一覧取得
 */
	public List<ItemMarket> findAll(
	        int playerId) {

	    List<ItemMarket> marketList =
	            new ArrayList<>();

	    try(Connection conn =
	            DBManagerSSS.getConnection()) {

	    	String sql =
	    	        "SELECT im.*, " +
	    	        "ims.item_name, " +
	    	        "p.player_name " +
	    	        "FROM item_market im " +
	    	        "INNER JOIN itembox ib " +
	    	        "ON im.item_boxID = ib.itemboxID " +
	    	        "INNER JOIN item_master ims " +
	    	        "ON ib.itemID = ims.itemID " +
	    	        "INNER JOIN player p " +
	    	        "ON im.seller_playerID = p.playerID " +
	    	        "WHERE im.seller_playerID <> ?";

	        PreparedStatement pStmt =
	                conn.prepareStatement(sql);

	        pStmt.setInt(
	                1,
	                playerId);

	        ResultSet rs =
	                pStmt.executeQuery();

	        while(rs.next()) {

	            ItemMarket market =
	                    new ItemMarket(
	                            rs.getInt("item_tradeID"),
	                            rs.getInt("item_boxID"),
	                            rs.getInt("price"),
	                            rs.getInt("item_amount"),
	                            rs.getInt("seller_playerID"));

	            market.setItemName(
	                    rs.getString("item_name"));

	            market.setPlayerName(
	                    rs.getString("player_name"));

	            marketList.add(market);
	        }

	    } catch(Exception e) {

	        e.printStackTrace();
	    }

	    return marketList;
	}

/**
 * ID検索
 */
public ItemMarket findById(
        int itemTradeId) {

    ItemMarket market = null;

    try(Connection conn =
            DBManagerSSS.getConnection()) {

    	String sql =
    	        "SELECT im.*, " +
    	        "p.player_name " +
    	        "FROM item_market im " +
    	        "INNER JOIN player p " +
    	        "ON im.seller_playerID = p.playerID " +
    	        "WHERE im.item_tradeID = ?";

        PreparedStatement pStmt =
                conn.prepareStatement(sql);

        pStmt.setInt(
                1,
                itemTradeId);

        ResultSet rs =
                pStmt.executeQuery();

        if(rs.next()) {

            market =
                    new ItemMarket(
                            rs.getInt("item_tradeID"),
                            rs.getInt("item_boxID"),
                            rs.getInt("price"),
                            rs.getInt("item_amount"),
                            rs.getInt("seller_playerID"));

            market.setPlayerName(
                    rs.getString("player_name"));
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return market;
}

/**
 * 出品削除
 */
public boolean deleteMarket(
        int itemTradeId) {

    try(Connection conn =
            DBManagerSSS.getConnection()) {

        String sql =
                "DELETE FROM item_market " +
                "WHERE item_tradeID = ?";

        PreparedStatement pStmt =
                conn.prepareStatement(sql);

        pStmt.setInt(
                1,
                itemTradeId);

        return pStmt.executeUpdate() > 0;

    } catch(Exception e) {

        e.printStackTrace();

        return false;
    }
}

public List<ItemMarket> findMyMarket(
        int playerId) {

    List<ItemMarket> marketList =
            new ArrayList<>();

    try(Connection conn =
            DBManagerSSS.getConnection()) {

    	String sql =
    	        "SELECT im.*, " +
    	        "ims.item_name, " +
    	        "p.player_name " +
    	        "FROM item_market im " +
    	        "INNER JOIN itembox ib " +
    	        "ON im.item_boxID = ib.itemboxID " +
    	        "INNER JOIN item_master ims " +
    	        "ON ib.itemID = ims.itemID " +
    	        "INNER JOIN player p " +
    	        "ON im.seller_playerID = p.playerID " +
    	        "WHERE im.seller_playerID = ?";

        PreparedStatement pStmt =
                conn.prepareStatement(sql);

        pStmt.setInt(
                1,
                playerId);

        ResultSet rs =
                pStmt.executeQuery();

        while(rs.next()) {

            ItemMarket market =
                    new ItemMarket(
                            rs.getInt("item_tradeID"),
                            rs.getInt("item_boxID"),
                            rs.getInt("price"),
                            rs.getInt("item_amount"),
                            rs.getInt("seller_playerID"));

            market.setItemName(
                    rs.getString("item_name"));
            
            market.setPlayerName(
                    rs.getString("player_name"));

            marketList.add(market);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return marketList;
}

}
