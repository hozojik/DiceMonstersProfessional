package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.EquipmentMaster;
import util.DBManagerSSS;

public class EquipmentDAO {

    // 全装備取得
    public List<EquipmentMaster> findAll() {

        List<EquipmentMaster> list =
                new ArrayList<>();

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "SELECT * FROM equipment_master";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    pStmt.executeQuery();

            while(rs.next()) {

                EquipmentMaster equipment =
                        new EquipmentMaster(
                                rs.getInt("equipmentID"),
                                rs.getString("equipment_name"),
                                rs.getString("equipment_effect"),
                                rs.getInt("tagID"),
                                rs.getInt("required_count"),
                                rs.getFloat("effect_value"),
                                rs.getInt("rarity"),
                                rs.getInt("sell_price"),
                                rs.getInt("addHp"),
                                rs.getInt("addAt")
                        );

                list.add(equipment);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ID検索
    public EquipmentMaster findById(
            int equipmentID) {

        EquipmentMaster equipment =
                null;

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "SELECT * " +
                    "FROM equipment_master " +
                    "WHERE equipmentID = ?";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(
                    1,
                    equipmentID);

            ResultSet rs =
                    pStmt.executeQuery();

            if(rs.next()) {

                equipment =
                        new EquipmentMaster(
                                rs.getInt("equipmentID"),
                                rs.getString("equipment_name"),
                                rs.getString("equipment_effect"),
                                rs.getInt("tagID"),
                                rs.getInt("required_count"),
                                rs.getFloat("effect_value"),
                                rs.getInt("rarity"),
                                rs.getInt("sell_price"),
                                rs.getInt("addHp"),
                                rs.getInt("addAt")
                        );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return equipment;
    }
}