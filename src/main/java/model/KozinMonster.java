package model;

import java.io.Serializable;

public class KozinMonster implements Serializable {

	private int monsterBoxId;
	//プレイヤーの情報
	private int playerId;
	private String playerName;
	private int gold;
	private int skillId;
	private String skillName;
	private String skillEffect;
	//モンスターの情報
	private int monsterId;
	private String monsterName;
	private int rank;
	private int baseHp;
	private int baseAt;
	private int elementId;
	private String element;
	private int exp;
	private int level;
	private int maxExp;
	private int maxLevel;
	private char gender;
	//装備の情報
	private int equipmentId;
	private int equipmentboxId;
	private String equipment_name;

	private String equipment_effect;
	
	private int addHp;
	private int addAt;
	private int required_count;
	private int tagID;
	private double effect_value;

	public KozinMonster() {
	}

	public KozinMonster(int monsterBoxId, int playerId, String playerName, int gold, int skillId,
			String skillName, String skillEffect, int monsterId, String monsterName, int rank,
			int baseHp, int baseAt, int elementId, String element, int exp, int level, int equipmentboxId,
			String equipment_name, int addHp, int addAt, String equipment_effect,
			int required_count, int tagID, double effect_value) {
	
		this.monsterBoxId = monsterBoxId;
		this.playerId = playerId;
		this.playerName = playerName;
		this.gold = gold;

		this.skillId = skillId;
		this.skillName = skillName;
		this.skillEffect = skillEffect;

		this.monsterId = monsterId;
		this.monsterName = monsterName;
		this.rank = rank;
		this.baseHp = baseHp;
		this.baseAt = baseAt;
		this.elementId = elementId;
		this.element = element;
		this.exp = exp;
		this.level = level;
		
		this.equipmentboxId = equipmentboxId;
		this.equipment_name = equipment_name;
		this.addHp = addHp;
		this.addAt = addAt;
		
		this.equipment_effect = equipment_effect;
		this.required_count = required_count;
		this.tagID = tagID;
		this.effect_value = effect_value;

	}

	//ほうぞうじ作成、モンスター一覧表示用コンストラクタ
	public KozinMonster(
			int monsterBoxId,
			int monsterId,
			String monsterName,
			int rank,
			int baseHp,
			int baseAt,
			String element,
			int exp,
			int level) {

		this.monsterBoxId = monsterBoxId;
		this.monsterId = monsterId;
		this.monsterName = monsterName;
		this.rank = rank;
		this.baseHp = baseHp;
		this.baseAt = baseAt;
		this.element = element;
		this.exp = exp;
		this.level = level;
	}

	//育成用コンストラクタ（KojinMonsterにmaxLevelとmaxExpを追加しただけ）

	public KozinMonster(
			int monsterBoxId,
			int monsterId,
			String monsterName,
			int rank,
			int baseHp,
			int baseAt,
			String element,
			int exp,
			int level,
			int maxExp,
			int maxLevel) {

		this.monsterBoxId = monsterBoxId;
		this.monsterId = monsterId;
		this.monsterName = monsterName;
		this.rank = rank;
		this.baseHp = baseHp;
		this.baseAt = baseAt;
		this.element = element;
		this.exp = exp;
		this.level = level;
		this.maxExp = maxExp;
		this.maxLevel = maxLevel;
	}
	
	//ホウゾウジ作成進化・育成用コンストラクタ
	public KozinMonster(
			int monsterBoxId,
			int monsterId,
			String monsterName,
			int rank,
			int baseHp,
			int baseAt,
			int elementId,
			String element,
			char gender,
			int exp,
			int level,
			int maxExp,
			int maxLevel) {

		this.monsterBoxId = monsterBoxId;
		this.monsterId = monsterId;
		this.monsterName = monsterName;
		this.rank = rank;
		this.baseHp = baseHp;
		this.baseAt = baseAt;

		this.elementId = elementId;
		this.element = element;
		this.gender = gender;

		this.exp = exp;
		this.level = level;
		this.maxExp = maxExp;
		this.maxLevel = maxLevel;
	}

	//寳蔵寺ここまで
	
	//addHp,addAtありのコンストラクタ
	public KozinMonster(int monsterBoxId, int playerId, String playerName, int gold, int skillId,
			String skillName, String skillEffect, int monsterId, String monsterName, int rank,
			int baseHp, int baseAt, int elementId, String element, int exp, int level, int equipmentboxId,
			String equipment_name, String equipment_effect,
			int addHp,int addAt,
			int required_count, int tagID, double effect_value) {
	
		this.monsterBoxId = monsterBoxId;
		this.playerId = playerId;
		this.playerName = playerName;
		this.gold = gold;

		this.skillId = skillId;
		this.skillName = skillName;
		this.skillEffect = skillEffect;

		this.monsterId = monsterId;
		this.monsterName = monsterName;
		this.rank = rank;
		this.baseHp = baseHp;
		this.baseAt = baseAt;
		this.elementId = elementId;
		this.element = element;
		this.exp = exp;
		this.level = level;
		this.equipmentboxId = equipmentboxId;
		this.equipment_name = equipment_name;	
		this.equipment_effect = equipment_effect;
		this.addHp = addHp;
		this.addAt = addAt;
		this.required_count = required_count;
		this.tagID = tagID;
		this.effect_value = effect_value;	
	}
	
	
	public KozinMonster(
	        int monsterBoxId,
	        int monsterId,
	        String monsterName,
	        int rank,
	        int baseHp,
	        int baseAt,
	        String element,
	        int exp,
	        int level,
	        String equipment_name,
	        String equipment_effect,
	        int addHp,
	        int addAt) {

	    this.monsterBoxId = monsterBoxId;
	    this.monsterId = monsterId;
	    this.monsterName = monsterName;
	    this.rank = rank;
	    this.baseHp = baseHp;
	    this.baseAt = baseAt;
	    this.element = element;
	    this.exp = exp;
	    this.level = level;

	    this.equipment_name = equipment_name;
	    this.equipment_effect = equipment_effect;
	    this.addHp = addHp;
	    this.addAt = addAt;
	}
	
	//コンストラクタ
	public KozinMonster(
	        int monsterBoxId,
	        int monsterId,
	        String monsterName,
	        int rank,
	        int baseHp,
	        int baseAt,
	        String element,
	        String equipmentName,
	        String equipmentEffect,
	        int addHp,
	        int addAt,
	        int exp,
	        int level) {

	    this.monsterBoxId = monsterBoxId;
	    this.monsterId = monsterId;
	    this.monsterName = monsterName;
	    this.rank = rank;
	    this.baseHp = baseHp;
	    this.baseAt = baseAt;
	    this.element = element;
	    this.equipment_name = equipmentName;
	    this.equipment_effect = equipmentEffect;
	    this.addHp = addHp;
	    this.addAt = addAt;
	    this.exp = exp;
	    this.level = level;
	}
	
	public KozinMonster(
	        int monsterBoxId,
	        int playerId,
	        String playerName,
	        int gold,

	        int skillId,
	        String skillName,
	        String skillEffect,

	        int monsterId,
	        String monsterName,
	        int rank,
	        int baseHp,
	        int baseAt,
	        int elementId,
	        String element,

	        int exp,
	        int level,

	        int equipmentId,
	        int equipmentboxID,
	        String equipment_name,
	        String equipment_effect,

	        int addHp,
	        int addAt,

	        int required_count,
	        int tagID,
	        double effect_value) {

	    this.monsterBoxId = monsterBoxId;
	    this.playerId = playerId;
	    this.playerName = playerName;
	    this.gold = gold;

	    this.skillId = skillId;
	    this.skillName = skillName;
	    this.skillEffect = skillEffect;

	    this.monsterId = monsterId;
	    this.monsterName = monsterName;
	    this.rank = rank;
	    this.baseHp = baseHp;
	    this.baseAt = baseAt;
	    this.elementId = elementId;
	    this.element = element;

	    this.exp = exp;
	    this.level = level;

	    this.equipmentId = equipmentId;
	    this.equipmentboxId = equipmentboxID;
	    this.equipment_name = equipment_name;
	    this.equipment_effect = equipment_effect;

	    this.addHp = addHp;
	    this.addAt = addAt;

	    this.required_count = required_count;
	    this.tagID = tagID;
	    this.effect_value = effect_value;
	}

	
	
	public void setMonsterBoxId(int monsterBoxId) {
		this.monsterBoxId = monsterBoxId;
	}

	public void setSkillId(int skillId) {
		this.skillId = skillId;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public void setSkillEffect(String skillEffect) {
		this.skillEffect = skillEffect;
	}

	public void setMonsterId(int monsterId) {
		this.monsterId = monsterId;
	}

	public void setMonsterName(String monsterName) {
		this.monsterName = monsterName;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public void setBaseHp(int baseHp) {
		this.baseHp = baseHp;
	}

	public void setBaseAt(int baseAt) {
		this.baseAt = baseAt;
	}

	public void setElement(String element) {
		this.element = element;
	}

	public void setEquipmentboxId(int equipmentboxId) {
		this.equipmentboxId = equipmentboxId;
	}

	public void setEquipment_effect(String equipment_effect) {
		this.equipment_effect = equipment_effect;
	}

	public void setRequired_count(int required_count) {
		this.required_count = required_count;
	}

	public void setTagID(int tagID) {
		this.tagID = tagID;
	}

	public void setEffect_value(double effect_value) {
		this.effect_value = effect_value;
	}
	
	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public int getGold() {
		return gold;
	}

	public void setGold(int gold) {
		this.gold = gold;
	}

	public int getExp() {
		return exp;
	}

	public void setExp(int exp) {
		this.exp = exp;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public int getMonsterBoxId() {
		return monsterBoxId;
	}

	public String getPlayerName() {
		return playerName;
	}

	//小澤追加（トレードによるプレイヤー情報交換のため）
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	//小澤ここまで
	
	//寳蔵寺追加性別のやつ
	public String getGenderMark() {

		if (gender == 'M') {
			return "♂";
		}

		if (gender == 'F') {
			return "♀";
		}

		return "";
	}

	public int getSkillId() {
		return skillId;
	}

	public String getSkillName() {
		return skillName;
	}

	public String getSkillEffect() {
		return skillEffect;
	}

	public int getMonsterId() {
		return monsterId;
	}

	public String getMonsterName() {
		return monsterName;
	}

	public int getRank() {
		return rank;
	}

	public int getBaseHp() {
		return baseHp;
	}

	public int getBaseAt() {
		return baseAt;
	}

	public String getElement() {
		return element;
	}

	public int getEquipmentboxId() {
		return equipmentboxId;
	}


	public String getEquipment_name() {
		return equipment_name;
	}
	
//	装備補正の反映のため(miyazaki)
	public void setEquipment_name(
	        String equipment_name) {

	    this.equipment_name =
	            equipment_name;
	}

	public int getAddHp() {
	    return addHp;
	}
	
	public void setAddHp(int addHp) {
	    this.addHp = addHp;
	}
	
	
	public int getAddAt() {
	    return addAt;
	}
	
	public void setAddAt(int addAt) {
	    this.addAt = addAt;
	}
//	ここまで(miyazaki)
	
	public String getEquipment_effect() {
		return equipment_effect;
	}

	public int getRequired_count() {
		return required_count;
	}

	public int getTagID() {
		return tagID;
	}

	public double getEffect_value() {
		return effect_value;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public int getMaxExp() {
		return maxExp;
	}

	public int getMaxLevel() {
		return maxLevel;
	}

	public void setMaxExp(int maxExp) {
		this.maxExp = maxExp;
	}

	public void setMaxLevel(int maxLevel) {
		this.maxLevel = maxLevel;
	}
	
	public int getMaxHp() {
		return (int) (baseHp * (1.0 + (level - 1) * 0.04)) + addHp;
	}

	public int getAttack() {
		return (int) (baseAt * (1.0 + (level - 1) * 0.03)) + addAt;
	}

	public int getElementId() {
		return elementId;
	}

	public void setElementId(int elementId) {
		this.elementId = elementId;
	}
		
	public int getDisplayHp() {
		return (int)(baseHp * (1.0 + (level - 1) * 0.04)) + addHp;
	}
	public int getDisplayAt() {
	    return (int)(baseAt * (1.0 + (level - 1) * 0.03))+ addAt;
	}

	public int getEquipmentId() {
		return equipmentId;
	}

	public void setEquipmentId(int equipmentId) {
		this.equipmentId = equipmentId;
	}

	
	

}