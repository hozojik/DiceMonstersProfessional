package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.KozinMonster;
import util.DBManagerSSS;

public class MonsterboxDAO {

	//Kozinmonsterインスタンス作成　やま
	public KozinMonster findEnemyMonster(int rank, int playerID) {

		KozinMonster monster = null;

		String sql = "SELECT TOP 1 "
				+ "mb.monsterbox_ID AS monsterBoxId, "
				+ "p.playerID AS playerId, "
				+ "p.player_name AS playerName, "
				+ "p.gold AS gold, "
				+ "sm.skillID AS skillId, "
				+ "sm.skill_name AS skillName, "
				+ "sm.skill_effect AS skillEffect, "
				+ "mm.monsterID AS monsterId, "
				+ "mm.monster_name AS monsterName, "
				+ "mm.rank AS rank, "
				+ "mm.baseHp AS baseHp, "
				+ "mm.baseAt AS baseAt, "
				+ "elm.elementID AS elementId, "
				+ "elm.element_name AS element, "
				+ "mb.exp AS exp, "
				+ "mb.level AS level, "
				+ "eb.equipmentboxID AS equipmentboxId, "
				+ "eq.equipment_name AS equipment_name, "
				+ "eq.equipment_effect AS equipment_effect, "
				+ "eq.addHp AS addHp, "
				+ "eq.addAt AS addAt, "
				+ "eq.required_count AS required_count, "
				+ "eq.tagID AS tagID, "
				+ "eq.effect_value AS effect_value "
				+ "FROM monsterbox mb "
				+ "INNER JOIN player p ON mb.playerID = p.playerID "
				+ "LEFT JOIN skill_master sm ON p.skillID = sm.skillID "
				+ "INNER JOIN monster_master mm ON mb.monsterID = mm.monsterID "
				+ "LEFT JOIN element_master elm ON mm.elementID = elm.elementID "
				+ "LEFT JOIN equipment_master eq ON mb.equipmentID = eq.equipmentID "
				+ "LEFT JOIN equipmentbox eb ON eq.equipmentID = eb.equipmentID "
				+ "AND p.playerID = eb.playerID "
				+ "WHERE mm.rank = ? "
				+ "AND p.playerID <> ? "
				+ "ORDER BY NEWID()";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, rank);
			pstmt.setInt(2, playerID);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					// MonsterboxDAO.java 内の呼び出しをこのように修正
					monster = new KozinMonster(

							rs.getInt("monsterBoxId"),
							rs.getInt("playerId"),
							rs.getString("playerName"),
							rs.getInt("gold"),

							rs.getInt("skillId"),
							rs.getString("skillName"),
							rs.getString("skillEffect"),

							rs.getInt("monsterId"),
							rs.getString("monsterName"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getInt("elementId"),
							rs.getString("element"),

							rs.getInt("exp"),
							rs.getInt("level"),

							rs.getInt("equipmentboxId"),
							rs.getString("equipment_name"),
							rs.getString("equipment_effect"),

							rs.getInt("addHp"),
							rs.getInt("addAt"),

							rs.getInt("required_count"),
							rs.getInt("tagID"),
							rs.getDouble("effect_value"));

				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		return monster;
	}

	//BattleMonsterインスタンス作成　やま
	public KozinMonster findBattleMonster(int monsterboxId, int playerId) {

		KozinMonster monster = null;

		String sql = "SELECT "
				+ "mb.monsterbox_ID AS monsterBoxId, "
				+ "p.playerID AS playerId, "
				+ "p.player_name AS playerName, "
				+ "p.gold AS gold, "

				+ "sm.skillID AS skillId, "
				+ "sm.skill_name AS skillName, "
				+ "sm.skill_effect AS skillEffect, "

				+ "mm.monsterID AS monsterId, "
				+ "mm.monster_name AS monsterName, "
				+ "mm.rank AS rank, "
				+ "mm.baseHp AS baseHp, "
				+ "mm.baseAt AS baseAt, "
				+ "elm.elementID AS elementId, "
				+ "elm.element_name AS element, "

				+ "mb.exp AS exp, "
				+ "mb.level AS level, "

				+ "eq.equipmentID AS equipmentId, "
				+ "eb.equipmentboxID AS equipmentboxID, "
				+ "eq.equipment_name AS equipment_name, "
				+ "eq.equipment_effect AS equipment_effect, "
				+ "eq.addHp AS addHp, "
				+ "eq.addAt AS addAt, "
				+ "eq.required_count AS required_count, "
				+ "eq.tagID AS tagID, "
				+ "eq.effect_value AS effect_value "

				+ "FROM monsterbox mb "

				+ "INNER JOIN player p "
				+ "ON mb.playerID = p.playerID "

				+ "LEFT JOIN skill_master sm "
				+ "ON p.skillID = sm.skillID "

				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "

				+ "LEFT JOIN element_master elm "
				+ "ON mm.elementID = elm.elementID "

				+ "LEFT JOIN equipmentbox eb "
				+ "ON mb.equipmentboxID = eb.equipmentboxID "

				+ "LEFT JOIN equipment_master eq "
				+ "ON eb.equipmentID = eq.equipmentID "

				+ "WHERE mb.monsterbox_ID = ?"
				+ " AND mb.playerID = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, monsterboxId);
			pstmt.setInt(2, playerId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					monster = new KozinMonster(

							rs.getInt("monsterBoxId"),
							rs.getInt("playerId"),
							rs.getString("playerName"),
							rs.getInt("gold"),

							rs.getInt("skillId"),
							rs.getString("skillName"),
							rs.getString("skillEffect"),

							rs.getInt("monsterId"),
							rs.getString("monsterName"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getInt("elementId"),
							rs.getString("element"),

							rs.getInt("exp"),
							rs.getInt("level"),

							rs.getInt("equipmentId"),
							rs.getInt("equipmentboxID"),
							rs.getString("equipment_name"),
							rs.getString("equipment_effect"),

							rs.getInt("addHp"),
							rs.getInt("addAt"),

							rs.getInt("required_count"),
							rs.getInt("tagID"),
							rs.getDouble("effect_value"));

				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return monster;
	}

	//ほうぞうじ追加、モンスター一覧用①↓

	public List<KozinMonster> findByPlayerId(int playerId) {

		List<KozinMonster> monsterList = new ArrayList<>();

		String sql = "SELECT "
				+ "mb.monsterbox_ID AS monsterBoxId, "
				+ "mb.playerID AS playerId, "
				+ "mm.monsterID AS monsterId, "
				+ "mm.monster_name AS monsterName, "
				+ "mm.rank AS rank, "
				+ "mm.baseHp AS baseHp, "
				+ "mm.baseAt AS baseAt, "
				+ "mm.elementID AS elementId, "
				+ "elm.element_name AS element, "
				+ "mb.gender AS gender, "
				+ "mb.exp AS exp, "
				+ "mb.level AS level, "
				+ "eq.equipment_name AS equipment_name, "
				+ "eq.addHp AS addHp, "
				+ "eq.addAt AS addAt "
				+ "FROM monsterbox mb "
				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "
				+ "LEFT JOIN element_master elm "
				+ "ON mm.elementID = elm.elementID "
				+ "LEFT JOIN equipmentbox eb "
				+ "ON mb.equipmentboxID = eb.equipmentboxID "
				+ "LEFT JOIN equipment_master eq "
				+ "ON eb.equipmentID = eq.equipmentID "
				+ "WHERE mb.playerID = ? "
				+ "ORDER BY mm.rank DESC, "
				+ "mb.level DESC, "
				+ "mm.monster_name";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, playerId);

			try (ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					KozinMonster monster = new KozinMonster(
							rs.getInt("monsterBoxId"),
							rs.getInt("monsterId"),
							rs.getString("monsterName"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getString("element"),
							rs.getInt("exp"),
							rs.getInt("level"));

					monster.setPlayerId(
							rs.getInt("playerId"));

					monster.setElementId(
							rs.getInt("elementId"));

					monster.setGender(
							rs.getString("gender").charAt(0));

					monster.setEquipment_name(
							rs.getString("equipment_name"));

					monster.setAddHp(
							rs.getInt("addHp"));

					monster.setAddAt(
							rs.getInt("addAt"));

					monsterList.add(monster);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	//寳蔵寺作成のもの①↑

	//findByPlayerId()の並び替え,絞り込み用　やま
	public List<KozinMonster> findByPlayerId(
			int playerId,
			String sort,
			Integer element,
			Integer rank) {

		List<KozinMonster> monsterList = new ArrayList<>();

		String sql = "SELECT "
				+ "mb.monsterbox_ID AS monsterBoxId, "
				+ "mm.monsterID AS monsterId, "
				+ "mm.monster_name AS monsterName, "
				+ "mm.rank AS rank, "
				+ "mm.baseHp AS baseHp, "
				+ "mm.baseAt AS baseAt, "
				+ "elm.element_name AS element, "
				+ "eq.equipment_name AS equipmentName, "
				+ "eq.equipment_effect AS equipmentEffect, "
				+ "eq.addHp AS addHp, "
				+ "eq.addAt AS addAt, "
				+ "mb.exp AS exp, "
				+ "mb.level AS level "
				+ "FROM monsterbox mb "
				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "
				+ "LEFT JOIN element_master elm "
				+ "ON mm.elementID = elm.elementID "
				+ "LEFT JOIN equipmentbox eb "
				+ "ON mb.equipmentboxID = eb.equipmentboxID "
				+ "LEFT JOIN equipment_master eq "
				+ "ON eb.equipmentID = eq.equipmentID "
				+ "WHERE mb.playerID = ?";

		if (element != null) {
			sql += " AND mm.elementID = ?";
		}

		if (rank != null) {
			sql += " AND mm.rank = ?";
		}

		if ("levelDesc".equals(sort)) {
			sql += " ORDER BY mb.level DESC";

		} else if ("levelAsc".equals(sort)) {
			sql += " ORDER BY mb.level ASC";

		} else if ("rankDesc".equals(sort)) {
			sql += " ORDER BY mm.rank DESC";

		} else if ("rankAsc".equals(sort)) {
			sql += " ORDER BY mm.rank ASC";

		} else {
			sql += " ORDER BY monsterbox_ID";
		}

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			int index = 1;

			pstmt.setInt(index++, playerId);

			if (element != null) {
				pstmt.setInt(index++, element);
			}

			if (rank != null) {
				pstmt.setInt(index++, rank);
			}

			try (ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					KozinMonster monster = new KozinMonster(
							rs.getInt("monsterBoxId"),
							rs.getInt("monsterId"),
							rs.getString("monsterName"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getString("element"),
							rs.getString("equipmentName"),
							rs.getString("equipmentEffect"),
							rs.getInt("addHp"),
							rs.getInt("addAt"),
							rs.getInt("exp"),
							rs.getInt("level"));

					monsterList.add(monster);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	//寳蔵寺作成モンスター育成関連↓

	public KozinMonster findTrainingMonster(int monsterBoxId, int playerId) {
		KozinMonster monster = null;

		String sql = """
				SELECT
				    mb.monsterbox_ID,
				    mm.monsterID,
				    mm.monster_name,
				    mm.rank,
				    mm.baseHp,
				    mm.baseAt,
				    mm.elementID,
				    elm.element_name,
				    mb.gender,
				    mb.exp,
				    mb.level,
				    mb.max_exp,
				    mb.max_level,
				    eq.equipment_name,
				    eq.addHp,
				    eq.addAt
				FROM monsterbox mb
				INNER JOIN monster_master mm
				    ON mb.monsterID = mm.monsterID
				LEFT JOIN element_master elm
				    ON mm.elementID = elm.elementID
				LEFT JOIN equipmentbox eb
				    ON mb.equipmentboxID = eb.equipmentboxID
				LEFT JOIN equipment_master eq
				    ON eb.equipmentID = eq.equipmentID
				WHERE mb.monsterbox_ID = ?
				AND mb.playerID = ?
				""";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, monsterBoxId);
			pstmt.setInt(2, playerId);

			try (ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {
					monster = new KozinMonster(
							rs.getInt("monsterbox_ID"),
							rs.getInt("monsterID"),
							rs.getString("monster_name"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getInt("elementID"),
							rs.getString("element_name"),
							rs.getString("gender").charAt(0),
							rs.getInt("exp"),
							rs.getInt("level"),
							rs.getInt("max_exp"),
							rs.getInt("max_level"));

					// SQLで取得するようにしたのでエラーが消えます
					monster.setEquipment_name(rs.getString("equipment_name"));
					monster.setAddHp(rs.getInt("addHp"));
					monster.setAddAt(rs.getInt("addAt"));
				}
			}
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return monster;
	}

	//進化可能モンスター取得 ホウゾウジ
	public int findEvolutionMonsterId(int elementId, int nextRank) {

		String sql = """
				SELECT TOP 1 monsterID
				FROM monster_master
				WHERE elementID = ?
				AND rank = ?
				ORDER BY NEWID()
				""";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, elementId);
			pstmt.setInt(2, nextRank);

			try (ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {
					return rs.getInt("monsterID");
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return -1;
	}

	//モンスター進化処理 ホウゾウジ
	public boolean evolveMonster(
			int monsterBoxId,
			int newMonsterId,
			int maxExp) {

		String sql = """
				UPDATE monsterbox
				SET
				    monsterID = ?,
				    level = 1,
				    exp = 0,
				    max_exp = ?
				WHERE monsterbox_ID = ?
				""";

		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, newMonsterId);
			pstmt.setInt(2, maxExp);
			pstmt.setInt(3, monsterBoxId);

			return pstmt.executeUpdate() > 0;

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean updateMonster(int monsterBoxId, int exp, int level, int maxExp, int maxLevel) {
		String sql = """
				UPDATE monsterbox
				SET
				    exp = ?,
				    level = ?,
				    max_exp = ?,
				    max_level = ?
				WHERE monsterbox_ID = ?
				""";
		try (Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, exp);
			pstmt.setInt(2, level);
			pstmt.setInt(3, maxExp);
			pstmt.setInt(4, maxLevel);
			pstmt.setInt(5, monsterBoxId);
			int rowsAffected = pstmt.executeUpdate();
			return rowsAffected > 0;
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			return false;
		}
	}

	//寳蔵寺↑

	//寳蔵寺合成用メソッド↓
	public boolean deleteMonster(
			int monsterBoxId,
			int playerId) {

		String sql = """
				DELETE FROM monsterbox
				WHERE monsterbox_ID = ?
				AND playerID = ?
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

			return pstmt.executeUpdate() == 1;

		} catch (
				SQLException
				| ClassNotFoundException e) {

			e.printStackTrace();

			return false;
		}
	}

	// ガチャで獲得したモンスターを保存(miyazaki)
	public char addMonster(
			int playerID,
			int monsterID) {

		String sql = "INSERT INTO monsterbox "
				+ "(playerID, monsterID, gender, exp, level, equipmentID, max_exp, max_level) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(
						sql,
						PreparedStatement.RETURN_GENERATED_KEYS)) {

			char gender = Math.random() < 0.5
					? 'M'
					: 'F';

			pstmt.setInt(1, playerID);
			pstmt.setInt(2, monsterID);
			pstmt.setString(3, String.valueOf(gender));
			pstmt.setInt(4, 0);
			pstmt.setInt(5, 1);
			pstmt.setNull(6, java.sql.Types.INTEGER);
			pstmt.setInt(7, 100);
			pstmt.setInt(8, 10);

			pstmt.executeUpdate();

			int monsterBoxId = 0;

			try (ResultSet rs = pstmt.getGeneratedKeys()) {

				if (rs.next()) {
					monsterBoxId = rs.getInt(1);
				}
			}

			if (monsterBoxId > 0) {

				Monster_actDAO actDao = new Monster_actDAO();

				actDao.createDefaultDice(
						monsterBoxId);
			}

			return gender;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return 'U';

	}

	//expを更新　山口
	public boolean updateExp(int monsterBoxId, int exp) {

		String sql = "UPDATE monsterbox "
				+ "SET exp = ? "
				+ "WHERE monsterbox_ID = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, exp);
			pstmt.setInt(2, monsterBoxId);

			return pstmt.executeUpdate() > 0;

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			return false;
		}
	}

	//levelを更新　山口
	public boolean updateLevel(int monsterBoxId, int level) {

		String sql = "UPDATE monsterbox "
				+ "SET level = ? "
				+ "WHERE monsterbox_ID = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, level);
			pstmt.setInt(2, monsterBoxId);

			return pstmt.executeUpdate() > 0;

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			return false;
		}
	}

	//ページネーションようメソッド↓取得
	public List<KozinMonster> findByPlayerIdPaging(
			int playerId,
			String sort,
			Integer element,
			Integer rank,
			int page,
			int limit) {

		List<KozinMonster> monsterList = new ArrayList<>();

		int offset = (page - 1) * limit;

		String sql = "SELECT "
				+ "mb.monsterbox_ID AS monsterBoxId, "
				+ "mm.monsterID AS monsterId, "
				+ "mm.monster_name AS monsterName, "
				+ "mm.rank AS rank, "
				+ "mm.baseHp AS baseHp, "
				+ "mm.baseAt AS baseAt, "
				+ "elm.element_name AS element, "
				+ "eq.equipment_name AS equipmentName, "
				+ "eq.equipment_effect AS equipmentEffect, "
				+ "eq.addHp AS addHp, "
				+ "eq.addAt AS addAt, "
				+ "mb.exp AS exp, "
				+ "mb.level AS level "
				+ "FROM monsterbox mb "
				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "
				+ "LEFT JOIN element_master elm "
				+ "ON mm.elementID = elm.elementID "
				+ "LEFT JOIN equipmentbox eb "
				+ "ON mb.equipmentboxID = eb.equipmentboxID "
				+ "LEFT JOIN equipment_master eq "
				+ "ON eb.equipmentID = eq.equipmentID "
				+ "WHERE mb.playerID = ?";

		if (element != null) {
			sql += " AND mm.elementID = ?";
		}

		if (rank != null) {
			sql += " AND mm.rank = ?";
		}

		if ("levelDesc".equals(sort)) {
			sql += " ORDER BY mb.level DESC";
		} else if ("levelAsc".equals(sort)) {
			sql += " ORDER BY mb.level ASC";
		} else if ("rankDesc".equals(sort)) {
			sql += " ORDER BY mm.rank DESC";
		} else if ("rankAsc".equals(sort)) {
			sql += " ORDER BY mm.rank ASC";
		} else {
			sql += " ORDER BY mb.monsterbox_ID";
		}

		sql += " OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			int index = 1;

			pstmt.setInt(index++, playerId);

			if (element != null) {
				pstmt.setInt(index++, element);
			}

			if (rank != null) {
				pstmt.setInt(index++, rank);
			}

			pstmt.setInt(index++, offset);
			pstmt.setInt(index++, limit);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {

					KozinMonster monster = new KozinMonster(
							rs.getInt("monsterBoxId"),
							rs.getInt("monsterId"),
							rs.getString("monsterName"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getString("element"),
							rs.getString("equipmentName"),
							rs.getString("equipmentEffect"),
							rs.getInt("addHp"),
							rs.getInt("addAt"),
							rs.getInt("exp"),
							rs.getInt("level"));

					monsterList.add(monster);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	//ページネーションのけんすうだすだけ
	public int countByPlayerId(int playerId, Integer element, Integer rank) {

		int count = 0;

		String sql = "SELECT COUNT(*) AS count "
				+ "FROM monsterbox mb "
				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "
				+ "WHERE mb.playerID = ?";

		if (element != null) {
			sql += " AND mm.elementID = ?";
		}

		if (rank != null) {
			sql += " AND mm.rank = ?";
		}

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			int index = 1;

			pstmt.setInt(index++, playerId);

			if (element != null) {
				pstmt.setInt(index++, element);
			}

			if (rank != null) {
				pstmt.setInt(index++, rank);
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					count = rs.getInt("count");
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return count;
	}

	//	装備関連(miyazaki)
	public boolean equipEquipment(
	        int monsterBoxId,
	        int equipmentboxID,
	        int playerId) {

		String sql =
			    "UPDATE monsterbox " +
			    "SET equipmentboxID = ? " +
			    "WHERE monsterbox_ID = ? " +
			    "AND playerID = ?";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, equipmentboxID);
			pstmt.setInt(2, monsterBoxId);
			pstmt.setInt(3, playerId);

			return pstmt.executeUpdate() > 0;

		} catch (SQLException | ClassNotFoundException e) {

			e.printStackTrace();
		}

		return false;
	}

	public boolean removeEquipment(
	        int monsterBoxId,
	        int playerId) {

		try (Connection conn = DBManagerSSS.getConnection()) {

			String sql =
				    "UPDATE monsterbox " +
				    "SET equipmentboxID = NULL " +
				    "WHERE monsterbox_ID = ? " +
				    "AND playerID = ?";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			pStmt.setInt(1, monsterBoxId);
			pStmt.setInt(2, playerId);

			return pStmt.executeUpdate() == 1;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	//寳蔵寺追加、モンスター一覧関連ソート
	public List<KozinMonster> findMonsterListPaging(
			int playerId,
			String monsterName,
			String sort,
			Integer element,
			Integer rank,
			Character gender,
			Integer minLevel,
			int page,
			int limit) {

		List<KozinMonster> monsterList = new ArrayList<>();

		int offset = (page - 1) * limit;

		String sql = "SELECT "
				+ "mb.monsterbox_ID AS monsterBoxId, "
				+ "mm.monsterID AS monsterId, "
				+ "mm.monster_name AS monsterName, "
				+ "mm.rank AS rank, "
				+ "mm.baseHp AS baseHp, "
				+ "mm.baseAt AS baseAt, "
				+ "elm.elementID AS elementId, "
				+ "elm.element_name AS element, "
				+ "mb.gender AS gender, "
				+ "mb.exp AS exp, "
				+ "mb.level AS level, "
				+ "mb.max_exp AS maxExp, "
				+ "mb.max_level AS maxLevel, "
				+ "eq.equipment_name AS equipment_name, "
				+ "eq.addHp AS addHp, "
				+ "eq.addAt AS addAt "
				+ "FROM monsterbox mb "
				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "
				+ "LEFT JOIN element_master elm "
				+ "ON mm.elementID = elm.elementID "
				+ "LEFT JOIN equipmentbox eb "
				+ "ON mb.equipmentboxID = eb.equipmentboxID "
				+ "LEFT JOIN equipment_master eq "
				+ "ON eb.equipmentID = eq.equipmentID "
				+ "WHERE mb.playerID = ?";

		if (monsterName != null
				&& !monsterName.isBlank()) {

			sql += " AND mm.monster_name LIKE ?";
		}

		if (element != null) {
			sql += " AND mm.elementID = ?";
		}

		if (rank != null) {
			sql += " AND mm.rank = ?";
		}

		if (gender != null) {
			sql += " AND mb.gender = ?";
		}

		if (minLevel != null) {
			sql += " AND mb.level >= ?";
		}

		if ("newest".equals(sort)) {
			sql += " ORDER BY mb.monsterbox_ID DESC";

		} else if ("oldest".equals(sort)) {
			sql += " ORDER BY mb.monsterbox_ID ASC";

		} else if ("levelDesc".equals(sort)) {
			sql += " ORDER BY mb.level DESC";

		} else if ("levelAsc".equals(sort)) {
			sql += " ORDER BY mb.level ASC";

		} else if ("rankDesc".equals(sort)) {
			sql += " ORDER BY mm.rank DESC";

		} else if ("rankAsc".equals(sort)) {
			sql += " ORDER BY mm.rank ASC";

		} else if ("nameAsc".equals(sort)) {
			sql += " ORDER BY mm.monster_name ASC";

		} else if ("nameDesc".equals(sort)) {
			sql += " ORDER BY mm.monster_name DESC";

		} else {
			sql += " ORDER BY mb.monsterbox_ID";
		}

		sql += " OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			int index = 1;

			pstmt.setInt(index++, playerId);

			if (monsterName != null
					&& !monsterName.isBlank()) {

				pstmt.setString(
						index++,
						"%" + monsterName + "%");
			}

			if (element != null) {
				pstmt.setInt(index++, element);
			}

			if (rank != null) {
				pstmt.setInt(index++, rank);
			}

			if (gender != null) {
				pstmt.setString(
						index++,
						String.valueOf(gender));
			}

			if (minLevel != null) {
				pstmt.setInt(index++, minLevel);
			}

			pstmt.setInt(index++, offset);
			pstmt.setInt(index++, limit);

			try (ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					KozinMonster monster = new KozinMonster(
							rs.getInt("monsterBoxId"),
							rs.getInt("monsterId"),
							rs.getString("monsterName"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getString("element"),
							rs.getInt("exp"),
							rs.getInt("level"));

					monster.setElementId(
							rs.getInt("elementId"));

					monster.setGender(
							rs.getString("gender").charAt(0));

					monster.setMaxExp(
							rs.getInt("maxExp"));

					monster.setMaxLevel(
							rs.getInt("maxLevel"));

					monster.setEquipment_name(
							rs.getString("equipment_name"));

					monster.setAddHp(
							rs.getInt("addHp"));

					monster.setAddAt(
							rs.getInt("addAt"));

					monsterList.add(monster);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	//モンスター一覧ページネーション件数取得用DAO
	public int getMonsterListCount(
			int playerId,
			String monsterName,
			Integer element,
			Integer rank,
			Character gender,
			Integer minLevel) {

		int count = 0;

		String sql = "SELECT COUNT(*) "
				+ "FROM monsterbox mb "
				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "
				+ "WHERE mb.playerID = ?";

		if (monsterName != null
				&& !monsterName.isBlank()) {

			sql += " AND mm.monster_name LIKE ?";
		}

		if (element != null) {

			sql += " AND mm.elementID = ?";
		}

		if (rank != null) {

			sql += " AND mm.rank = ?";
		}

		if (gender != null) {

			sql += " AND mb.gender = ?";
		}

		if (minLevel != null) {

			sql += " AND mb.level >= ?";
		}

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			int index = 1;

			pstmt.setInt(
					index++,
					playerId);

			if (monsterName != null
					&& !monsterName.isBlank()) {

				pstmt.setString(
						index++,
						"%" + monsterName + "%");
			}

			if (element != null) {

				pstmt.setInt(
						index++,
						element);
			}

			if (rank != null) {

				pstmt.setInt(
						index++,
						rank);
			}

			if (gender != null) {

				pstmt.setString(
						index++,
						String.valueOf(gender));
			}

			if (minLevel != null) {

				pstmt.setInt(
						index++,
						minLevel);
			}

			try (ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {

					count = rs.getInt(1);
				}
			}

		} catch (SQLException
				| ClassNotFoundException e) {

			e.printStackTrace();
		}

		return count;

	}

	//寳蔵寺追加相手のプレイヤーを選ぶ
	public List<KozinMonster> findByTargetPlayerId(
			int playerId) {

		List<KozinMonster> monsterList = new ArrayList<>();

		String sql = """
				SELECT
					mb.monsterbox_ID AS monsterBoxId,
					mm.monsterID AS monsterId,
					mm.monster_name AS monsterName,
					mm.rank AS rank,
					mm.baseHp AS baseHp,
					mm.baseAt AS baseAt,
					elm.element_name AS element,
					mb.exp AS exp,
					mb.level AS level
				FROM monsterbox mb
				INNER JOIN monster_master mm
					ON mb.monsterID = mm.monsterID
				LEFT JOIN element_master elm
					ON mm.elementID = elm.elementID
				WHERE mb.playerID = ?
				ORDER BY mb.level DESC
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(
					1,
					playerId);

			try (
					ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					monsterList.add(
							new KozinMonster(
									rs.getInt("monsterBoxId"),
									rs.getInt("monsterId"),
									rs.getString("monsterName"),
									rs.getInt("rank"),
									rs.getInt("baseHp"),
									rs.getInt("baseAt"),
									rs.getString("element"),
									rs.getInt("exp"),
									rs.getInt("level")));
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	public List<KozinMonster> findAllMonsters(
			int loginPlayerId) {

		List<KozinMonster> monsterList = new ArrayList<>();

		String sql = """
				     SELECT
				         mb.monsterbox_ID AS monsterBoxId,
				         mm.monsterID AS monsterId,
				         mm.monster_name AS monsterName,
				         mm.rank AS rank,
				         mm.baseHp AS baseHp,
				         mm.baseAt AS baseAt,
				         elm.element_name AS element,
				         mb.exp AS exp,
				         mb.level AS level,
				eq.equipment_name AS equipment_name
				     FROM monsterbox mb
				     INNER JOIN monster_master mm
				         ON mb.monsterID = mm.monsterID
				     LEFT JOIN element_master elm
				         ON mm.elementID = elm.elementID
				         LEFT JOIN equipmentbox eb
				ON mb.equipmentboxID = eb.equipmentboxID

				LEFT JOIN equipment_master eq
				ON eb.equipmentID = eq.equipmentID
				     WHERE mb.playerID <> ?
				     ORDER BY mm.rank DESC,
				              mb.level DESC,
				              mm.monster_name
				     """;

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(
					1,
					loginPlayerId);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				KozinMonster monster = new KozinMonster(
						rs.getInt("monsterBoxId"),
						rs.getInt("monsterId"),
						rs.getString("monsterName"),
						rs.getInt("rank"),
						rs.getInt("baseHp"),
						rs.getInt("baseAt"),
						rs.getString("element"),
						rs.getInt("exp"),
						rs.getInt("level"));

				monster.setEquipment_name(
						rs.getString(
								"equipment_name"));

				monsterList.add(
						monster);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	public List<KozinMonster> findForPlayerProfile(
			int playerId) {

		List<KozinMonster> monsterList = new ArrayList<>();

		String sql = """
				SELECT
					mb.monsterbox_ID AS monsterBoxId,
					mm.monsterID AS monsterId,
					mm.monster_name AS monsterName,
					mm.rank AS rank,
					mm.baseHp AS baseHp,
					mm.baseAt AS baseAt,
					mm.elementID AS elementId,
					elm.element_name AS element,
					mb.exp AS exp,
					mb.level AS level
				FROM monsterbox mb
				INNER JOIN monster_master mm
					ON mb.monsterID = mm.monsterID
				LEFT JOIN element_master elm
					ON mm.elementID = elm.elementID
				WHERE mb.playerID = ?
				""";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(
					1,
					playerId);

			try (
					ResultSet rs = pstmt.executeQuery()) {

				while (rs.next()) {

					KozinMonster monster = new KozinMonster(
							rs.getInt("monsterBoxId"),
							rs.getInt("monsterId"),
							rs.getString("monsterName"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getString("element"),
							rs.getInt("exp"),
							rs.getInt("level"));

					monster.setElementId(
							rs.getInt("elementId"));

					monsterList.add(
							monster);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return monsterList;

	}

	public int getLatestMonsterBoxId(
			int playerId,
			int monsterId) {

		String sql = "SELECT TOP 1 monsterbox_ID "
				+ "FROM monsterbox "
				+ "WHERE playerID = ? "
				+ "AND monsterID = ? "
				+ "ORDER BY monsterbox_ID DESC";

		try (
				Connection conn = DBManagerSSS.getConnection();

				PreparedStatement pstmt = conn.prepareStatement(
						sql)) {

			pstmt.setInt(
					1,
					playerId);

			pstmt.setInt(
					2,
					monsterId);

			try (ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {

					return rs.getInt(
							"monsterbox_ID");
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return 0;

	}

	public List<KozinMonster> findByPlayerIdPaging(
			int playerId,
			String sort,
			Integer element,
			Integer rank,
			String keyword,
			int page,
			int limit) {

		List<KozinMonster> monsterList = new ArrayList<>();

		int offset = (page - 1) * limit;

		String sql = "SELECT "
				+ "mb.monsterbox_ID AS monsterBoxId, "
				+ "mm.monsterID AS monsterId, "
				+ "mm.monster_name AS monsterName, "
				+ "mm.rank AS rank, "
				+ "mm.baseHp AS baseHp, "
				+ "mm.baseAt AS baseAt, "
				+ "elm.element_name AS element, "
				+ "eq.equipment_name AS equipmentName, "
				+ "eq.equipment_effect AS equipmentEffect, "
				+ "eq.addHp AS addHp, "
				+ "eq.addAt AS addAt, "
				+ "mb.exp AS exp, "
				+ "mb.level AS level "
				+ "FROM monsterbox mb "
				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "
				+ "LEFT JOIN element_master elm "
				+ "ON mm.elementID = elm.elementID "
				+ "LEFT JOIN equipmentbox eb "
				+ "ON mb.equipmentboxID = eb.equipmentboxID "
				+ "LEFT JOIN equipment_master eq "
				+ "ON eb.equipmentID = eq.equipmentID "
				+ "WHERE mb.playerID = ?";

		if (element != null) {
			sql += " AND mm.elementID = ?";
		}

		if (rank != null) {
			sql += " AND mm.rank = ?";
		}

		if (keyword != null && !keyword.trim().isEmpty()) {
			sql += " AND mm.monster_name LIKE ?";
		}

		if ("levelDesc".equals(sort)) {
			sql += " ORDER BY mb.level DESC";
		} else if ("levelAsc".equals(sort)) {
			sql += " ORDER BY mb.level ASC";
		} else if ("rankDesc".equals(sort)) {
			sql += " ORDER BY mm.rank DESC";
		} else if ("rankAsc".equals(sort)) {
			sql += " ORDER BY mm.rank ASC";
		} else {
			sql += " ORDER BY mb.monsterbox_ID";
		}

		sql += " OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			int index = 1;

			pstmt.setInt(index++, playerId);

			if (element != null) {
				pstmt.setInt(index++, element);
			}

			if (rank != null) {
				pstmt.setInt(index++, rank);
			}

			if (keyword != null && !keyword.trim().isEmpty()) {
				pstmt.setString(index++, "%" + keyword.trim() + "%");
			}

			pstmt.setInt(index++, offset);
			pstmt.setInt(index++, limit);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {

					KozinMonster monster = new KozinMonster(
							rs.getInt("monsterBoxId"),
							rs.getInt("monsterId"),
							rs.getString("monsterName"),
							rs.getInt("rank"),
							rs.getInt("baseHp"),
							rs.getInt("baseAt"),
							rs.getString("element"),
							rs.getString("equipmentName"),
							rs.getString("equipmentEffect"),
							rs.getInt("addHp"),
							rs.getInt("addAt"),
							rs.getInt("exp"),
							rs.getInt("level"));

					monsterList.add(monster);
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return monsterList;
	}

	public int countByPlayerId(
			int playerId,
			Integer element,
			Integer rank,
			String keyword) {

		int count = 0;

		String sql = "SELECT COUNT(*) AS count "
				+ "FROM monsterbox mb "
				+ "INNER JOIN monster_master mm "
				+ "ON mb.monsterID = mm.monsterID "
				+ "WHERE mb.playerID = ?";

		if (element != null) {
			sql += " AND mm.elementID = ?";
		}

		if (rank != null) {
			sql += " AND mm.rank = ?";
		}

		if (keyword != null && !keyword.trim().isEmpty()) {
			sql += " AND mm.monster_name LIKE ?";
		}

		try (
				Connection conn = DBManagerSSS.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			int index = 1;

			pstmt.setInt(index++, playerId);

			if (element != null) {
				pstmt.setInt(index++, element);
			}

			if (rank != null) {
				pstmt.setInt(index++, rank);
			}

			if (keyword != null && !keyword.trim().isEmpty()) {
				pstmt.setString(index++, "%" + keyword.trim() + "%");
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					count = rs.getInt("count");
				}
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return count;
	}
}
