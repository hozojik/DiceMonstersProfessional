package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.EquipmentMaster;
import model.KozinMonster;
import util.DBManagerSSS;

public class EquipmentBoxDAO {

    public boolean addEquipment(
            int playerID,
            int equipmentID) {

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "INSERT INTO equipmentbox " +
                    "(playerID,equipmentID) " +
                    "VALUES (?,?)";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(
                    1,
                    playerID);

            pStmt.setInt(
                    2,
                    equipmentID);

            return pStmt.executeUpdate() == 1;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public List<EquipmentMaster> findByPlayerId(
            int playerID) {

        List<EquipmentMaster> list =
                new ArrayList<>();

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "SELECT " +
                    "eb.equipmentboxID, " +
                    "em.* " +
                    "FROM equipmentbox eb " +
                    "INNER JOIN equipment_master em " +
                    "ON eb.equipmentID = em.equipmentID " +
                    "WHERE eb.playerID = ? " +
                    "ORDER BY em.rarity DESC, " +
                    "em.equipmentID ASC";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(
                    1,
                    playerID);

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

                equipment.setEquipmentboxID(
                        rs.getInt(
                                "equipmentboxID"));

                list.add(equipment);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

   

    public boolean sellEquipment(
            int equipmentboxID) {

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "DELETE FROM equipmentbox " +
                    "WHERE equipmentboxID = ?";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(
                    1,
                    equipmentboxID);

            return pStmt.executeUpdate() == 1;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean isEquipped(
            int equipmentboxID) {

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "SELECT COUNT(*) " +
                    "FROM monsterbox " +
                    "WHERE equipmentboxID = ?";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(
                    1,
                    equipmentboxID);

            ResultSet rs =
                    pStmt.executeQuery();

            if(rs.next()) {

                return rs.getInt(1) > 0;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean isUsedEquipment(
            int equipmentboxID) {

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "SELECT COUNT(*) " +
                    "FROM monsterbox " +
                    "WHERE equipmentboxID = ?";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(
                    1,
                    equipmentboxID);

            ResultSet rs =
                    pStmt.executeQuery();

            if(rs.next()) {

                return rs.getInt(1) > 0;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public List<EquipmentMaster> findByPlayerIdOrderByAtk(
            int playerID,
            int offset,
            int limit) {

        List<EquipmentMaster> list =
                new ArrayList<>();

        try(Connection conn =
                DBManagerSSS.getConnection()) {

        	String sql =
        	        "SELECT eb.equipmentboxID, em.* " +
        	        "FROM equipmentbox eb " +
        	        "INNER JOIN equipment_master em " +
        	        "ON eb.equipmentID = em.equipmentID " +
        	        "WHERE eb.playerID = ? " +
        	        "ORDER BY em.addAt DESC " +
        	        "OFFSET ? ROWS " +
        	        "FETCH NEXT ? ROWS ONLY";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(1, playerID);
            pStmt.setInt(2, offset);
            pStmt.setInt(3, limit);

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
                                rs.getInt("addAt"));

                equipment.setEquipmentboxID(
                        rs.getInt("equipmentboxID"));

                list.add(equipment);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public List<EquipmentMaster> findByPlayerIdOrderByHp(
            int playerID,
            int offset,
            int limit) {

        List<EquipmentMaster> list =
                new ArrayList<>();

        try(Connection conn =
                DBManagerSSS.getConnection()) {

        	String sql =
        	        "SELECT eb.equipmentboxID, em.* " +
        	        "FROM equipmentbox eb " +
        	        "INNER JOIN equipment_master em " +
        	        "ON eb.equipmentID = em.equipmentID " +
        	        "WHERE eb.playerID = ? " +
        	        "ORDER BY em.addHp DESC " +
        	        "OFFSET ? ROWS " +
        	        "FETCH NEXT ? ROWS ONLY";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(1, playerID);
            pStmt.setInt(2, offset);
            pStmt.setInt(3, limit);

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
                                rs.getInt("addAt"));

                equipment.setEquipmentboxID(
                        rs.getInt("equipmentboxID"));

                list.add(equipment);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public List<EquipmentMaster> findByPlayerId(
            int playerID,
            int offset,
            int limit) {

        List<EquipmentMaster> list =
                new ArrayList<>();

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "SELECT " +
                    "eb.equipmentboxID, " +
                    "em.* " +
                    "FROM equipmentbox eb " +
                    "INNER JOIN equipment_master em " +
                    "ON eb.equipmentID = em.equipmentID " +
                    "WHERE eb.playerID = ? " +
                    "ORDER BY em.rarity DESC, " +
                    "em.equipmentID ASC " +
                    "OFFSET ? ROWS " +
                    "FETCH NEXT ? ROWS ONLY";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(1, playerID);
            pStmt.setInt(2, offset);
            pStmt.setInt(3, limit);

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
                                rs.getInt("addAt"));

                equipment.setEquipmentboxID(
                        rs.getInt("equipmentboxID"));

                list.add(equipment);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public int getCount(
            int playerID) {

        int count = 0;

        try(Connection conn =
                DBManagerSSS.getConnection()) {

            String sql =
                    "SELECT COUNT(*) " +
                    "FROM equipmentbox " +
                    "WHERE playerID = ?";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(1, playerID);

            ResultSet rs =
                    pStmt.executeQuery();

            if(rs.next()) {

                count = rs.getInt(1);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    
    public KozinMonster findEquippedMonster(
            int equipmentboxID) {

        KozinMonster monster = null;

        try(Connection conn =
                DBManagerSSS.getConnection()) {

        	String sql =
        		    "SELECT " +
        		    "mb.monsterbox_ID, " +
        		    "mb.monsterID, " +
        		    "mm.monster_name " +
        		    "FROM monsterbox mb " +
        		    "INNER JOIN monster_master mm " +
        		    "ON mb.monsterID = mm.monsterID " +
        		    "WHERE mb.equipmentboxID = ?";

            PreparedStatement pStmt =
                    conn.prepareStatement(sql);

            pStmt.setInt(
                    1,
                    equipmentboxID);

            ResultSet rs =
                    pStmt.executeQuery();

            if(rs.next()) {

                monster = new KozinMonster();

                monster.setMonsterBoxId(
                        rs.getInt(
                                "monsterbox_ID"));

                monster.setMonsterId(
                        rs.getInt(
                                "monsterID"));

                monster.setMonsterName(
                        rs.getString(
                                "monster_name"));
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return monster;
    }
    
    public boolean deleteEquipment(
            int equipmentboxID) {

        String sql =
                "DELETE FROM equipmentbox " +
                "WHERE equipmentboxID = ?";

        try(Connection conn =
                DBManagerSSS.getConnection();

            PreparedStatement pstmt =
                conn.prepareStatement(sql)) {

            pstmt.setInt(
                    1,
                    equipmentboxID);

            return pstmt.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    
    
}