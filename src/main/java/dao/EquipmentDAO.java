package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.EquipmentMaster;
import util.DBManagerSSS;

public class EquipmentDAO {

    private static final String SQL_FIND_ALL =
            "SELECT * FROM equipment_master";

    private static final String SQL_FIND_BY_ID =
            "SELECT * " +
            "FROM equipment_master " +
            "WHERE equipmentID = ?";

    // 全装備取得
    public List<EquipmentMaster> findAll() {

        List<EquipmentMaster> equipmentList =
                new ArrayList<>();

        try (Connection conn =
                DBManagerSSS.getConnection();

             PreparedStatement pStmt =
                     conn.prepareStatement(
                             SQL_FIND_ALL);

             ResultSet rs =
                     pStmt.executeQuery()) {

            while (rs.next()) {

                equipmentList.add(
                        createEquipment(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return equipmentList;
    }

    // ID検索
    public EquipmentMaster findById(
            int equipmentID) {

        EquipmentMaster equipment =
                null;

        try (Connection conn =
                DBManagerSSS.getConnection();

             PreparedStatement pStmt =
                     conn.prepareStatement(
                             SQL_FIND_BY_ID)) {

            pStmt.setInt(
                    1,
                    equipmentID);

            try (ResultSet rs =
                    pStmt.executeQuery()) {

                if (rs.next()) {

                    equipment =
                            createEquipment(
                                    rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return equipment;
    }

    /**
     * ResultSetからEquipmentMasterを生成する
     */
    private EquipmentMaster createEquipment(
            ResultSet rs)
            throws Exception {

        return new EquipmentMaster(

                rs.getInt(
                        "equipmentID"),

                rs.getString(
                        "equipment_name"),

                rs.getString(
                        "equipment_effect"),

                rs.getInt(
                        "tagID"),

                rs.getInt(
                        "required_count"),

                rs.getFloat(
                        "effect_value"),

                rs.getInt(
                        "rarity"),

                rs.getInt(
                        "sell_price"),

                rs.getInt(
                        "addHp"),

                rs.getInt(
                        "addAt"));
    }
}