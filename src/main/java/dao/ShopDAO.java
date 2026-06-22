package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Player;
import util.DBManagerSSS;

public class ShopDAO {

    // 購入
    public boolean buyItem(int playerID, int itemID, int quantity) {

        // 数量が0以下の場合は処理しない
        if (quantity <= 0) {
            return false;
        }

        PlayerDAO playerDAO = new PlayerDAO();
        ItemBoxDAO itemDAO = new ItemBoxDAO();

        Player player = playerDAO.findById(playerID);
        if (player == null) {
            return false;
        }

        int price = getPrice(itemID);
        if (price <= 0) {
            return false;
        }

        int totalPrice = price * quantity;
        if (player.getGold() < totalPrice) {
            return false;
        }

        // ゴールド消費
        boolean goldResult = playerDAO.useGold(playerID, totalPrice);
        if (!goldResult) {
            return false;
        }

        // アイテム付与
        return itemDAO.addItem(playerID, itemID, quantity);
    }

    // 売却
    public boolean sellItem(int playerID, int itemID, int quantity) {

        // 数量が0以下の場合は処理しない
        if (quantity <= 0) {
            return false;
        }

        ItemBoxDAO itemDAO = new ItemBoxDAO();
        PlayerDAO playerDAO = new PlayerDAO();

        int sellPrice = getSellPrice(itemID);
        if (sellPrice <= 0) {
            return false;
        }

        // アイテム削除（所持数チェックもDAO内部で行う想定）
        boolean removeResult = itemDAO.useItem(playerID, itemID, quantity);
        if (!removeResult) {
            return false;
        }

        // ゴールド付与
        return playerDAO.addGold(playerID, sellPrice * quantity);
    }

    // 購入価格取得
    public int getPrice(int itemID) {
        int price = 0;
        try (Connection conn = DBManagerSSS.getConnection();
             PreparedStatement pStmt = conn.prepareStatement(
                     "SELECT price FROM shop WHERE itemID = ?")) {
            pStmt.setInt(1, itemID);
            ResultSet rs = pStmt.executeQuery();
            if (rs.next()) {
                price = rs.getInt("price");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return price;
    }

    // 売却価格取得
    public int getSellPrice(int itemID) {
        int sellPrice = 0;
        try (Connection conn = DBManagerSSS.getConnection();
             PreparedStatement pStmt = conn.prepareStatement(
                     "SELECT sell_price FROM item_master WHERE itemID = ?")) {
            pStmt.setInt(1, itemID);
            ResultSet rs = pStmt.executeQuery();
            if (rs.next()) {
                sellPrice = rs.getInt("sell_price");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sellPrice;
    }
}