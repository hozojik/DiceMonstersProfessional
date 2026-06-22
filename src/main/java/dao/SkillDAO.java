package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Skill;
import util.DBManagerSSS;

public class SkillDAO {

    public List<Skill> findAll() {

        List<Skill> skillList = new ArrayList<>();

        String sql =
                "SELECT "
              + "skillID, "
              + "skill_name, "
              + "skill_effect "
              + "FROM skill_master "
              + "ORDER BY skillID";

        try (
                Connection con = DBManagerSSS.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql);

                ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Skill skill = new Skill(
                        rs.getInt("skillID"),
                        rs.getString("skill_name"),
                        rs.getString("skill_effect"));

                skillList.add(skill);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return skillList;
    }
    
    public Skill findById(int skillId) {

        Skill skill = null;

        String sql =
                "SELECT "
              + "skillID, "
              + "skill_name, "
              + "skill_effect "
              + "FROM skill_master "
              + "WHERE skillID = ?";

        try (
                Connection con = DBManagerSSS.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql)) {


            pstmt.setInt(1, skillId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    skill = new Skill(
                            rs.getInt("skillID"),
                            rs.getString("skill_name"),
                            rs.getString("skill_effect"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return skill;
    }
    
}