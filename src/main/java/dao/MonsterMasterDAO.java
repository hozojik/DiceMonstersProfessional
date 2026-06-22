package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.MonsterMaster;
import util.DBManagerSSS;

public class MonsterMasterDAO {

	// ID検索
	public MonsterMaster findById(int monsterId) {

		MonsterMaster monster = null;

		String sql = "SELECT monsterID, rank, monster_name, " +
				"baseHp, baseAt, elementID " +
				"FROM monster_master " +
				"WHERE monsterID = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setInt(1, monsterId);

			ResultSet rs = pStmt.executeQuery();

			if (rs.next()) {

				monster = new MonsterMaster();

				monster.setMonsterId(
						rs.getInt("monsterID"));

				monster.setRank(
						rs.getInt("rank"));

				monster.setMonsterName(
						rs.getString("monster_name"));

				monster.setBaseHp(
						rs.getInt("baseHp"));

				monster.setBaseAt(
						rs.getInt("baseAt"));

				monster.setElementId(
						rs.getInt("elementID"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monster;
	}

	// 全件取得
	public List<MonsterMaster> findAll() {

		List<MonsterMaster> monsterList = new ArrayList<>();

		String sql = "SELECT monsterID, rank, monster_name, " +
				"baseHp, baseAt, elementID " +
				"FROM monster_master";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			ResultSet rs = pStmt.executeQuery();

			while (rs.next()) {

				MonsterMaster monster = new MonsterMaster();

				monster.setMonsterId(
						rs.getInt("monsterID"));

				monster.setRank(
						rs.getInt("rank"));

				monster.setMonsterName(
						rs.getString("monster_name"));

				monster.setBaseHp(
						rs.getInt("baseHp"));

				monster.setBaseAt(
						rs.getInt("baseAt"));

				monster.setElementId(
						rs.getInt("elementID"));

				monsterList.add(monster);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	// ランク検索（ガチャ用）
	public List<MonsterMaster> findByRank(int rank) {

		List<MonsterMaster> monsterList = new ArrayList<>();

		String sql = "SELECT monsterID, rank, monster_name, " +
				"baseHp, baseAt, elementID " +
				"FROM monster_master " +
				"WHERE rank = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setInt(1, rank);

			ResultSet rs = pStmt.executeQuery();

			while (rs.next()) {

				MonsterMaster monster = new MonsterMaster();

				monster.setMonsterId(
						rs.getInt("monsterID"));

				monster.setRank(
						rs.getInt("rank"));

				monster.setMonsterName(
						rs.getString("monster_name"));

				monster.setBaseHp(
						rs.getInt("baseHp"));

				monster.setBaseAt(
						rs.getInt("baseAt"));

				monster.setElementId(
						rs.getInt("elementID"));

				monsterList.add(monster);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	public List<MonsterMaster> findAllForBook() {

		List<MonsterMaster> monsterList = new ArrayList<>();

		String sql = """
				SELECT
					m.monsterID,
					m.rank,
					m.monster_name,
					m.baseHp,
					m.baseAt,
					m.elementID,
					e.element_name
				FROM monster_master m
				INNER JOIN element_master e
					ON m.elementID = e.elementID
				ORDER BY m.monsterID
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pStmt = conn.prepareStatement(sql);

				ResultSet rs = pStmt.executeQuery()) {

			while (rs.next()) {

				MonsterMaster monster = new MonsterMaster();

				monster.setMonsterId(
						rs.getInt("monsterID"));

				monster.setRank(
						rs.getInt("rank"));

				monster.setMonsterName(
						rs.getString("monster_name"));

				monster.setBaseHp(
						rs.getInt("baseHp"));

				monster.setBaseAt(
						rs.getInt("baseAt"));

				monster.setElementId(
						rs.getInt("elementID"));

				monster.setElement(
						rs.getString("element_name"));

				monsterList.add(monster);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monsterList;
	}
	
	//寳蔵寺作成 そうモンスター数獲得

	public int getMonsterCount() {

		String sql = """
				SELECT COUNT(*)
				FROM monster_master
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(
						sql);

				ResultSet rs = pstmt.executeQuery()) {

			if (rs.next()) {

				return rs.getInt(1);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return 0;
	}

}
