package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Item;
import util.DBManagerSSS;

public class ItemDAO {

    public List<Item> getItemList() {

        List<Item> itemList =
                new ArrayList<>();

        String sql =
                "SELECT itemID, item_name, item_type, item_effect " +
                "FROM item_master";

        try (
            Connection conn =
                    DBManagerSSS.getConnection();

            PreparedStatement pStmt =
                    conn.prepareStatement(sql)
        ) {

            ResultSet rs =
                    pStmt.executeQuery();

            while (rs.next()) {

                Item item =
                        new Item();

                item.setItemId(
                        rs.getInt("itemID"));

                item.setItemName(
                        rs.getString("item_name"));

                item.setItemType(
                        rs.getString("item_type"));

                item.setItemEffect(
                        rs.getString("item_effect"));

                itemList.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

        return itemList;
    }
}