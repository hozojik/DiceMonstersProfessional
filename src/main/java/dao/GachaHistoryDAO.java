package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.GachaHistory;
import util.DBManagerSSS;

public class GachaHistoryDAO {

    private static final String BASE_SELECT_SQL = """
            SELECT
                gh.historyID,
                gh.playerID,
                gh.gachaID,
                gh.monsterID,
                gh.draw_date,
                gm.gacha_name,
                mm.monster_name,
                mm.rank
            FROM gacha_history gh
            INNER JOIN monster_master mm
                ON gh.monsterID = mm.monsterID
            INNER JOIN gacha_master gm
                ON gh.gachaID = gm.gachaID
            WHERE gh.playerID = ?
            """;

    public List<GachaHistory> findByPlayerId(
            int playerID) {

        String sql =
                BASE_SELECT_SQL +
                " ORDER BY gh.draw_date DESC";

        List<GachaHistory> historyList =
                new ArrayList<>();

        try (
                Connection conn =
                        DBManagerSSS.getConnection();

                PreparedStatement pStmt =
                        conn.prepareStatement(sql)) {

            pStmt.setInt(
                    1,
                    playerID);

            ResultSet rs =
                    pStmt.executeQuery();

            while (rs.next()) {

                historyList.add(
                        createHistory(rs));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return historyList;
    }

    public List<GachaHistory> findByPlayerId(
            int playerID,
            int offset,
            int limit) {

        String sql =
                BASE_SELECT_SQL +
                """
                 ORDER BY gh.draw_date DESC
                 OFFSET ? ROWS
                 FETCH NEXT ? ROWS ONLY
                """;

        List<GachaHistory> historyList =
                new ArrayList<>();

        try (
                Connection conn =
                        DBManagerSSS.getConnection();

                PreparedStatement pStmt =
                        conn.prepareStatement(sql)) {

            pStmt.setInt(1, playerID);
            pStmt.setInt(2, offset);
            pStmt.setInt(3, limit);

            ResultSet rs =
                    pStmt.executeQuery();

            while (rs.next()) {

                historyList.add(
                        createHistory(rs));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return historyList;
    }

    public boolean insert(
            int playerID,
            int gachaID,
            int monsterID) {

        String sql =
                """
                INSERT INTO gacha_history
                (
                    playerID,
                    gachaID,
                    monsterID,
                    draw_date
                )
                VALUES
                (
                    ?, ?, ?, GETDATE()
                )
                """;

        try (
                Connection conn =
                        DBManagerSSS.getConnection();

                PreparedStatement pStmt =
                        conn.prepareStatement(sql)) {

            pStmt.setInt(1, playerID);
            pStmt.setInt(2, gachaID);
            pStmt.setInt(3, monsterID);

            return pStmt.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public int getCount(
            int playerID) {

        String sql =
                """
                SELECT COUNT(*)
                FROM gacha_history
                WHERE playerID = ?
                """;

        try (
                Connection conn =
                        DBManagerSSS.getConnection();

                PreparedStatement pStmt =
                        conn.prepareStatement(sql)) {

            pStmt.setInt(
                    1,
                    playerID);

            ResultSet rs =
                    pStmt.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    private GachaHistory createHistory(
            ResultSet rs)
            throws Exception {

        GachaHistory history =
                new GachaHistory();

        history.setHistoryId(
                rs.getInt("historyID"));

        history.setPlayerId(
                rs.getInt("playerID"));

        history.setMonsterMasterId(
                rs.getInt("monsterID"));

        history.setMonsterName(
                rs.getString("monster_name"));

        history.setRank(
                rs.getInt("rank"));

        history.setGachaName(
                rs.getString("gacha_name"));

        history.setGachaDate(
                rs.getTimestamp("draw_date"));

        return history;
    }
}