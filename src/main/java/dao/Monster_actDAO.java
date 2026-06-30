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
			int actId,
			int playerId) {

		final int minimumDicePosition = 1;
		final int maximumDicePosition = 6;

		if (dicePosition < minimumDicePosition
				|| dicePosition > maximumDicePosition) {

			return false;
		}

		String sql = """
				UPDATE ma
				SET ma.actID = ?
				FROM monster_act ma
				INNER JOIN monsterbox mb
					ON ma.monsterbox_ID = mb.monsterbox_ID
				INNER JOIN monster_master mm
					ON mb.monsterID = mm.monsterID
				WHERE ma.monsterbox_ID = ?
				AND ma.dice_position = ?
				AND mb.playerID = ?
				AND EXISTS (
					SELECT 1
					FROM act_master am
					WHERE am.actID = ?
					AND am.learn_level <= mb.level
					AND am.rarity <= mm.rank
					AND (
						am.elementID = mm.elementID
						OR am.elementID = 1
					)
				)
				""";

		try (
				Connection connection = DBManagerSSS.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

			preparedStatement.setInt(1, actId);
			preparedStatement.setInt(2, monsterBoxId);
			preparedStatement.setInt(3, dicePosition);
			preparedStatement.setInt(4, playerId);
			preparedStatement.setInt(5, actId);

			return preparedStatement.executeUpdate() == 1;

		} catch (SQLException | ClassNotFoundException exception) {
			exception.printStackTrace();
			return false;
		}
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

		final int minimumDicePosition = 1;
		final int maximumDicePosition = 6;
		final int attackTagId = 1;
		final int failTagId = 4;

		if (dicePosition < minimumDicePosition
				|| dicePosition > maximumDicePosition) {

			return false;
		}

		List<Act> currentActList = findActsByMonsterBoxId(
				monsterBoxId);

		if (currentActList.isEmpty()) {
			return false;
		}

		Integer newTagId = null;

		String sql = """
				SELECT tagID
				FROM act_master
				WHERE actID = ?
				""";

		try (
				Connection connection = DBManagerSSS.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

			preparedStatement.setInt(
					1,
					newActId);

			try (
					ResultSet resultSet = preparedStatement.executeQuery()) {

				if (!resultSet.next()) {
					return false;
				}

				newTagId = resultSet.getInt(
						"tagID");
			}

		} catch (SQLException | ClassNotFoundException exception) {

			exception.printStackTrace();

			return false;
		}

		int attackTagCount = 0;
		int failTagCount = 0;

		boolean targetDicePositionExists = false;

		for (Act currentAct : currentActList) {

			int tagId = currentAct.getTagId();

			if (currentAct.getDicePosition() == dicePosition) {

				tagId = newTagId;
				targetDicePositionExists = true;
			}

			if (tagId == attackTagId) {
				attackTagCount++;
			}

			if (tagId == failTagId) {
				failTagCount++;
			}
		}

		if (!targetDicePositionExists) {
			return false;
		}

		return attackTagCount >= 1
				&& failTagCount >= 1;
	}

	//ホウゾウジ作成 外部キー競合のためにmonsterboxIdを消すやつ

	public boolean deleteByMonsterBoxId(
			int monsterBoxId,
			int playerId) {

		String sql = """
				DELETE ma
				FROM monster_act ma
				INNER JOIN monsterbox mb
					ON ma.monsterbox_ID = mb.monsterbox_ID
				WHERE ma.monsterbox_ID = ?
				AND mb.playerID = ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(
					1,
					monsterBoxId);

			pstmt.setInt(
					2,
					playerId);

			return pstmt.executeUpdate() > 0;

		} catch (
				SQLException
				| ClassNotFoundException e) {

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
