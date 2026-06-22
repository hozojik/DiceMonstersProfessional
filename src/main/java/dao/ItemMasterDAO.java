package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.ItemMaster;
import util.DBManagerSSS;

public class ItemMasterDAO {

    public ItemMaster findById(int itemID) {
        ItemMaster item = null;
        try {
            Connection conn = DBManagerSSS.getConnection();
            String sql = "SELECT itemID,\r\n"
            		+ "       item_name,\r\n"
            		+ "       item_type,\r\n"
            		+ "       item_effect,\r\n"
            		+ "       rarity,\r\n"
            		+ "       sell_price FROM item_master WHERE itemID = ?";
            PreparedStatement pStmt = conn.prepareStatement(sql);
            pStmt.setInt(1, itemID);

            ResultSet rs = pStmt.executeQuery();
            if (rs.next()) {
                item = new ItemMaster();
                item.setItemID(rs.getInt("itemID"));
                item.setItemName(rs.getString("item_name"));
                item.setItemType(rs.getString("item_type"));
                item.setItemEffect(rs.getString("item_effect"));
                item.setRarity(rs.getInt("rarity"));
                item.setSellPrice(rs.getInt("sell_price"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return item;
    }

    public List<ItemMaster> findAll() {
        List<ItemMaster> itemList = new ArrayList<>();
        try {
            Connection conn = DBManagerSSS.getConnection();
            String sql = "SELECT itemID,\r\n"
            		+ "       item_name,\r\n"
            		+ "       item_type,\r\n"
            		+ "       item_effect,\r\n"
            		+ "       rarity,\r\n"
            		+ "       sell_price FROM item_master";
            PreparedStatement pStmt = conn.prepareStatement(sql);

            ResultSet rs = pStmt.executeQuery();
            while (rs.next()) {
                ItemMaster item = new ItemMaster();
                item.setItemID(rs.getInt("itemID"));
                item.setItemName(rs.getString("item_name"));
                item.setItemType(rs.getString("item_type"));
                item.setItemEffect(rs.getString("item_effect"));
                item.setRarity(rs.getInt("rarity"));
                item.setSellPrice(rs.getInt("sell_price"));
                itemList.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return itemList;
    }
    public List<ItemMaster> findByType(
            String itemType) {

        List<ItemMaster> itemList =
                new ArrayList<>();

        try {

            Connection conn =
                    DBManagerSSS.getConnection();

            String sql =
                    "SELECT itemID, " +
                    "item_name, " +
                    "item_type, " +
                    "item_effect, " +
                    "rarity, " +
                    "sell_price " +
                    "FROM item_master " +
                    "WHERE item_type = ?";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setString(
                    1,
                    itemType);

            ResultSet rs =
                    pStmt.executeQuery();

            while(rs.next()) {

                ItemMaster item =
                        new ItemMaster();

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
    public List<ItemMaster> findAllOrderByRarity() {

        List<ItemMaster> itemList =
                new ArrayList<>();

        try {

            Connection conn =
                    DBManagerSSS.getConnection();

            String sql =
                    "SELECT itemID, " +
                    "item_name, " +
                    "item_type, " +
                    "item_effect, " +
                    "rarity, " +
                    "sell_price " +
                    "FROM item_master " +
                    "ORDER BY rarity DESC";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    pStmt.executeQuery();

            while(rs.next()) {

                ItemMaster item =
                        new ItemMaster();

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
    public List<ItemMaster> findAllOrderByPrice() {

        List<ItemMaster> itemList =
                new ArrayList<>();

        try {

            Connection conn =
                    DBManagerSSS.getConnection();

            String sql =
                    "SELECT itemID, " +
                    "item_name, " +
                    "item_type, " +
                    "item_effect, " +
                    "rarity, " +
                    "sell_price " +
                    "FROM item_master " +
                    "ORDER BY sell_price ASC";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    pStmt.executeQuery();

            while(rs.next()) {

                ItemMaster item =
                        new ItemMaster();

                item.setItemID(rs.getInt("itemID"));
                item.setItemName(rs.getString("item_name"));
                item.setItemType(rs.getString("item_type"));
                item.setItemEffect(rs.getString("item_effect"));
                item.setRarity(rs.getInt("rarity"));
                item.setSellPrice(rs.getInt("sell_price"));

                itemList.add(item);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return itemList;
    }
}