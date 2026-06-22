package model;

import java.io.Serializable;

public class MonsterBox implements Serializable {
	private static final long serialVersionUID = 1L;

	private int monsterBoxId;
	private int playerId;
	private int monsterId;
	private String gender;
	private int exp;
	private int level;
	private int equipmentId;

	public MonsterBox() {
	}

	public MonsterBox(int monsterBoxId, int playerId, int monsterId, String gender, int exp, int level, int equipmentId) {
		this.monsterBoxId = monsterBoxId;
		this.playerId = playerId;
		this.monsterId = monsterId;
		this.gender = gender;
		this.exp = exp;
		this.level = level;
		this.setEquipmentId(equipmentId);
	}

	public int getMonsterBoxId() {
		return monsterBoxId;
	}

	public void setMonsterBoxId(int monsterBoxId) {
		this.monsterBoxId = monsterBoxId;
	}

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}

	public int getMonsterId() {
		return monsterId;
	}

	public void setMonsterId(int monsterId) {
		this.monsterId = monsterId;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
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

	public int getEquipmentId() {
		return equipmentId;
	}

	public void setEquipmentId(int equipmentId) {
		this.equipmentId = equipmentId;
	}
}