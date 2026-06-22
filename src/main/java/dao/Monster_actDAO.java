package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Act;
import util.DBManagerSSS;

public class Monster_actDAO {

	//actの情報を持ってくる
	public Act findAct(int monsterboxId, int dice, int level) {

		Act act = null;

		String sql = "SELECT "
				+ "a.actID AS actId, "
				+ "a.act_name AS actName, "
				+ "a.attack_rate AS attackRate, "
				+ "a.status_rate AS statusRate, "
				+ "a.attack_multiplier AS attackMultiplier, "
				+ "a.elementID AS elementId, "
				+ "a.act_info AS actInfo, "
				+ "a.tagID AS tagId, "
				+ "a.learn_level AS learnLevel, "
				+ "a.statusID AS statusId "
				+ "FROM monster_act ma "
				+ "INNER JOIN act_master a "
				+ "ON ma.actID = a.actID "
				+ "WHERE ma.monsterbox_ID = ? "
				+ "AND ma.dice_position = ? "
				+ "AND a.learn_level <= ?";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, monsterboxId);
			pstmt.setInt(2, dice);
			pstmt.setInt(3, level);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					act = new Act(
							rs.getInt("actId"),
							rs.getString("actName"),
							rs.getDouble("attackRate"),
							rs.getDouble("statusRate"),
							rs.getDouble("attackMultiplier"),
							rs.getInt("elementId"),
							rs.getString("actInfo"),
							rs.getInt("tagId"),
							rs.getInt("learnLevel"),
							rs.getInt("statusId"));
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return act;
	}

	//タグをカウントする
	public int countActTag(int monsterId, int tagId) {

		int count = 0;

		String sql = "SELECT COUNT(*) AS tagCount "
				+ "FROM monster_act ma "
				+ "INNER JOIN act_master am "
				+ "ON ma.actID = am.actID "
				+ "WHERE ma.monsterbox_ID = ? "
				+ "AND am.tagID = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, monsterId);
			pstmt.setInt(2, tagId);

			try (ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {
					count = rs.getInt("tagCount");
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return count;
	}

	//モンスターが持ってる一覧
	public List<Act> findActsByMonsterBoxId(int monsterBoxId) {

		List<Act> actList = new ArrayList<>();

		String sql = "SELECT "
				+ "ma.dice_position AS dicePosition, "
				+ "a.actID AS actId, "
				+ "a.act_name AS actName, "
				+ "a.attack_rate AS attackRate, "
				+ "a.status_rate AS statusRate, "
				+ "a.attack_multiplier AS attackMultiplier, "
				+ "a.elementID AS elementId, "
				+ "a.act_info AS actInfo, "
				+ "a.tagID AS tagId, "
				+ "a.learn_level AS learnLevel, "
				+ "a.statusID AS statusId "
				+ "FROM monster_act ma "
				+ "INNER JOIN act_master a "
				+ "ON ma.actID = a.actID "
				+ "WHERE ma.monsterbox_ID = ? "
				+ "ORDER BY ma.dice_position";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, monsterBoxId);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {

					Act act = new Act(
							rs.getInt("actId"),
							rs.getString("actName"),
							rs.getDouble("attackRate"),
							rs.getDouble("statusRate"),
							rs.getDouble("attackMultiplier"),
							rs.getInt("elementId"),
							rs.getString("actInfo"),
							rs.getInt("tagId"),
							rs.getInt("learnLevel"),
							rs.getInt("statusId"));

					act.setDicePosition(rs.getInt("dicePosition"));

					actList.add(act);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return actList;
	}

	//ホウゾウジ追加 属性別ダイス行動取得
	public List<Act> findAvailableActs(
			int elementId,
			int level,
			int rank) {

		List<Act> actList = new ArrayList<>();

		String sql = "SELECT * "
				+ "FROM act_master "
				+ "WHERE learn_level <= ? "
				+ "AND rarity <= ? "
				+ "AND (elementID = ? OR elementID = 1) "
				+ "ORDER BY learn_level, actID";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, level);
			pstmt.setInt(2, rank);
			pstmt.setInt(3, elementId);

			try (ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					Act act = new Act(
							rs.getInt("actID"),
							rs.getString("act_name"),
							rs.getDouble("attack_rate"),
							rs.getDouble("status_rate"),
							rs.getDouble("attack_multiplier"),
							rs.getInt("elementID"),
							rs.getString("act_info"),
							rs.getInt("tagID"),
							rs.getInt("learn_level"),
							rs.getInt("statusID"));

					actList.add(act);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return actList;
	}

	public boolean updateAct(
			int monsterBoxId,
			int dicePosition,
			int actId) {

		boolean result = false;

		String sql = "UPDATE monster_act "
				+ "SET actID = ? "
				+ "WHERE monsterbox_ID = ? "
				+ "AND dice_position = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, actId);
			pstmt.setInt(2, monsterBoxId);
			pstmt.setInt(3, dicePosition);

			result = pstmt.executeUpdate() > 0;

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return result;
	}
	
	//ダイス変更ページネーション用メソッド①
	public List<Act> findAvailableActsPaging(
			int elementId,
			int level,
			int rank,
			int page,
			int limit) {

		List<Act> actList = new ArrayList<>();

		int offset = (page - 1) * limit;

		String sql = """
				SELECT *
				FROM act_master
				WHERE learn_level <= ?
				AND rarity <= ?
				AND (elementID = ? OR elementID = 1)
				ORDER BY learn_level, actID
				OFFSET ? ROWS
				FETCH NEXT ? ROWS ONLY
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, level);
			pstmt.setInt(2, rank);
			pstmt.setInt(3, elementId);
			pstmt.setInt(4, offset);
			pstmt.setInt(5, limit);

			try (ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					Act act = new Act(
							rs.getInt("actID"),
							rs.getString("act_name"),
							rs.getDouble("attack_rate"),
							rs.getDouble("status_rate"),
							rs.getDouble("attack_multiplier"),
							rs.getInt("elementID"),
							rs.getString("act_info"),
							rs.getInt("tagID"),
							rs.getInt("learn_level"),
							rs.getInt("statusID"));

					act.setRarity(
							rs.getInt("rarity"));

					act.setRequiredRank(
							rs.getInt("required_rank"));

					actList.add(act);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {

			e.printStackTrace();
		}

		return actList;
	}
	
	//ダイス変更ページネーション用メソッド②
	
	public int getAvailableActsCount(
			int elementId,
			int level,
			int rank) {

		int count = 0;

		String sql = """
				SELECT COUNT(*)
				FROM act_master
				WHERE learn_level <= ?
				AND rarity <= ?
				AND (elementID = ? OR elementID = 1)
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, level);
			pstmt.setInt(2, rank);
			pstmt.setInt(3, elementId);

			try (ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {

					count = rs.getInt(1);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {

			e.printStackTrace();
		}

		return count;
	}

	

	//デフォルトmonster_act獲得 ホウゾウジ
	public boolean createDefaultDice(
			int monsterBoxId) {

		String checkSql = """
				SELECT COUNT(*)
				FROM monster_act
				WHERE monsterbox_ID = ?
				""";

		String insertSql = """
				INSERT INTO monster_act
				(dice_position, actID, monsterbox_ID)
				VALUES
				(1, 1, ?),
				(2, 2, ?),
				(3, 61, ?),
				(4, 41, ?),
				(5, 76, ?),
				(6, 75, ?)
				""";

		try (
				Connection conn = DBManagerSSS.getConnection()) {

			PreparedStatement checkStmt = conn.prepareStatement(
					checkSql);

			checkStmt.setInt(
					1,
					monsterBoxId);

			ResultSet rs = checkStmt.executeQuery();

			if (rs.next()
					&& rs.getInt(1) > 0) {

				return true;
			}

			PreparedStatement insertStmt = conn.prepareStatement(
					insertSql);

			for (int i = 1; i <= 6; i++) {

				insertStmt.setInt(
						i,
						monsterBoxId);
			}

			return insertStmt.executeUpdate() == 6;

		} catch (Exception e) {

			e.printStackTrace();
		}

		return false;
	}

	//ホウゾウジ作成 攻撃タグ失敗タグ制御
	public boolean canChangeAct(
			int monsterBoxId,
			int dicePosition,
			int newActId) {

		List<Act> actList = findActsByMonsterBoxId(
				monsterBoxId);

		int attackCount = 0;
		int failCount = 0;

		int newTagId = 0;

		String sql = "SELECT tagID "
				+ "FROM act_master "
				+ "WHERE actID = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, newActId);

			try (ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {
					newTagId = rs.getInt("tagID");
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			return false;
		}

		for (Act act : actList) {

			int tagId = act.getTagId();

			if (act.getDicePosition() == dicePosition) {
				tagId = newTagId;
			}

			if (tagId == 1) {
				attackCount++;
			}

			if (tagId == 4) {
				failCount++;
			}
		}

		return attackCount >= 1
				&& failCount >= 1;
	}

	//ホウゾウジ作成 外部キー競合のためにmonsterboxIdを消すやつ

	public boolean deleteByMonsterBoxId(
			int monsterBoxId) {

		String sql = """
				DELETE FROM monster_act
				WHERE monsterbox_ID = ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, monsterBoxId);

			return pstmt.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}

	public List<Act> findActsForDiceView(
			int monsterBoxId) {

		List<Act> actList = new ArrayList<>();

		String sql = """
				SELECT
					ma.dice_position AS dicePosition,
					a.actID AS actId,
					a.act_name AS actName,
					a.attack_rate AS attackRate,
					a.status_rate AS statusRate,
					a.attack_multiplier AS attackMultiplier,
					a.elementID AS elementId,
					a.act_info AS actInfo,
					a.tagID AS tagId,
					a.learn_level AS learnLevel,
					a.statusID AS statusId,
					a.rarity AS rarity,
					a.required_rank AS requiredRank
				FROM monster_act ma
				INNER JOIN act_master a
				ON ma.actID = a.actID
				WHERE ma.monsterbox_ID = ?
				ORDER BY ma.dice_position
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(
					1,
					monsterBoxId);

			try (
					ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					Act act = new Act(
							rs.getInt("actId"),
							rs.getString("actName"),
							rs.getDouble("attackRate"),
							rs.getDouble("statusRate"),
							rs.getDouble("attackMultiplier"),
							rs.getInt("elementId"),
							rs.getString("actInfo"),
							rs.getInt("tagId"),
							rs.getInt("learnLevel"),
							rs.getInt("statusId"));

					act.setDicePosition(
							rs.getInt("dicePosition"));

					act.setRarity(
							rs.getInt("rarity"));

					act.setRequiredRank(
							rs.getInt("requiredRank"));

					actList.add(act);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return actList;
	}

}
