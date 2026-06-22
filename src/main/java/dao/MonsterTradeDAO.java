package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.KozinMonster;
import model.MonsterTrade;
import util.DBManagerSSS;

public class MonsterTradeDAO {

	public List<MonsterTrade> findAll(int playerId) {

		List<MonsterTrade> monsterTradeList = new ArrayList<>();

		String sql = """
				SELECT
					mt.*,
					p.player_name AS createPlayerName,
					outm.monster_name AS outMonsterName,
					inm.monster_name AS inMonsterName,
					outmb.level AS outMonsterLevel,
					outm.rank AS outMonsterRank,
					inm.rank AS inMonsterRank,
					oute.element_name AS outElement,
					ine.element_name AS inElement
				FROM MonsterTrade mt
				INNER JOIN player p
					ON mt.create_playerID = p.playerID
				INNER JOIN monsterbox outmb
					ON mt.out_monsterID = outmb.monsterbox_ID
				INNER JOIN monster_master outm
					ON outmb.monsterID = outm.monsterID
				INNER JOIN element_master oute
					ON outm.elementID = oute.elementID
				INNER JOIN monster_master inm
					ON mt.in_monsterID = inm.monsterID
				INNER JOIN element_master ine
					ON inm.elementID = ine.elementID
				WHERE mt.create_playerID <> ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setInt(1, playerId);

			try (ResultSet rs = pStmt.executeQuery()) {

				while (rs.next()) {

					MonsterTrade mt = new MonsterTrade(
							rs.getInt("monster_tradeID"),
							rs.getInt("out_monsterID"),
							rs.getInt("in_monsterID"),
							rs.getInt("create_playerID"));

					mt.setCreatePlayerName(
							rs.getString("createPlayerName"));

					mt.setOutMonsterName(
							rs.getString("outMonsterName"));

					mt.setInMonsterName(
							rs.getString("inMonsterName"));

					mt.setOutMonsterLevel(
							rs.getInt("outMonsterLevel"));

					mt.setInMonsterLevel(
							0);

					mt.setOutMonsterRank(
							rs.getInt("outMonsterRank"));

					mt.setInMonsterRank(
							rs.getInt("inMonsterRank"));

					mt.setOutElement(
							rs.getString("outElement"));

					mt.setInElement(
							rs.getString("inElement"));

					monsterTradeList.add(mt);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return monsterTradeList;
	}

	public MonsterTrade findByMonsterTradeId(int targetMonsterTradeId) {

		String sql = """
				SELECT *
				FROM MonsterTrade
				WHERE monster_tradeID = ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setInt(1, targetMonsterTradeId);

			try (ResultSet rs = pStmt.executeQuery()) {

				if (rs.next()) {

					return new MonsterTrade(
							rs.getInt("monster_tradeID"),
							rs.getInt("out_monsterID"),
							rs.getInt("in_monsterID"),
							rs.getInt("create_playerID"));
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return null;
	}

	public boolean createTrade(
			int outMonsterBoxId,
			int inMonsterId,
			int createPlayerId) {

		String sql = """
				INSERT INTO MonsterTrade
				(
					out_monsterID,
					in_monsterID,
					create_playerID
				)
				VALUES
				(
					?,
					?,
					?
				)
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setInt(1, outMonsterBoxId);
			pStmt.setInt(2, inMonsterId);
			pStmt.setInt(3, createPlayerId);

			return pStmt.executeUpdate() > 0;

		} catch (Exception e) {

			e.printStackTrace();

			return false;
		}
	}

	public boolean completeTrade(
			KozinMonster outMonster,
			KozinMonster inMonster) {

		try (
				Connection conn = DBManagerSSS.getConnection()) {

			conn.setAutoCommit(false);

			String sql = "UPDATE monsterbox " +
					"SET playerID = ? " +
					"WHERE monsterbox_ID = ?";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			// 出品モンスター → 応募者へ
			pStmt.setInt(
					1,
					inMonster.getPlayerId());

			pStmt.setInt(
					2,
					outMonster.getMonsterBoxId());

			int count1 = pStmt.executeUpdate();

			// 応募モンスター → 出品者へ
			pStmt.setInt(
					1,
					outMonster.getPlayerId());

			pStmt.setInt(
					2,
					inMonster.getMonsterBoxId());

			int count2 = pStmt.executeUpdate();

			if (count1 == 1
					&& count2 == 1) {

				conn.commit();

				return true;
			}

			conn.rollback();

			return false;

		} catch (Exception e) {

			e.printStackTrace();

			return false;
		}
	}

	public boolean deleteTrade(int monsterTradeId) {

		String sql = """
				DELETE FROM MonsterTrade
				WHERE monster_tradeID = ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setInt(1, monsterTradeId);

			return pStmt.executeUpdate() > 0;

		} catch (Exception e) {

			e.printStackTrace();

			return false;
		}
	}

	public List<MonsterTrade> findMyTrade(int playerId) {

		List<MonsterTrade> tradeList = new ArrayList<>();

		String sql = """
				SELECT
					mt.*,
					outm.monster_name AS outMonsterName,
					inm.monster_name AS inMonsterName,
					outmb.level AS outMonsterLevel,
					outm.rank AS outMonsterRank,
					inm.rank AS inMonsterRank,
					oute.element_name AS outElement,
					ine.element_name AS inElement
				FROM MonsterTrade mt
				INNER JOIN monsterbox outmb
					ON mt.out_monsterID = outmb.monsterbox_ID
				INNER JOIN monster_master outm
					ON outmb.monsterID = outm.monsterID
				INNER JOIN element_master oute
					ON outm.elementID = oute.elementID
				INNER JOIN monster_master inm
					ON mt.in_monsterID = inm.monsterID
				INNER JOIN element_master ine
					ON inm.elementID = ine.elementID
				WHERE mt.create_playerID = ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setInt(1, playerId);

			try (ResultSet rs = pStmt.executeQuery()) {

				while (rs.next()) {

					MonsterTrade trade = new MonsterTrade(
							rs.getInt("monster_tradeID"),
							rs.getInt("out_monsterID"),
							rs.getInt("in_monsterID"),
							rs.getInt("create_playerID"));

					trade.setOutMonsterName(
							rs.getString("outMonsterName"));

					trade.setInMonsterName(
							rs.getString("inMonsterName"));

					trade.setOutMonsterLevel(
							rs.getInt("outMonsterLevel"));

					trade.setInMonsterLevel(
							0);

					trade.setOutMonsterRank(
							rs.getInt("outMonsterRank"));

					trade.setInMonsterRank(
							rs.getInt("inMonsterRank"));

					trade.setOutElement(
							rs.getString("outElement"));

					trade.setInElement(
							rs.getString("inElement"));

					tradeList.add(trade);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return tradeList;
	}

}
