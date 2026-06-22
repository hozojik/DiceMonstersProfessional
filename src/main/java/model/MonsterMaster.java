package model;

import java.io.Serializable;

public class MonsterMaster implements Serializable {
	private static final long serialVersionUID = 1L;

	private int monsterId;
	private int rank;
	private String monsterName;
	private int baseHp;
	private int baseAt;
	private int elementId;
	private String element;

	public MonsterMaster() {
	}

	public MonsterMaster(int monsterId, int rank, String monsterName, int baseHp, int baseAt, int elementId) {
		this.monsterId = monsterId;
		this.rank = rank;
		this.monsterName = monsterName;
		this.baseHp = baseHp;
		this.baseAt = baseAt;
		this.elementId = elementId;
	}

	public int getMonsterId() {
		return monsterId;
	}

	public void setMonsterId(int monsterId) {
		this.monsterId = monsterId;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public String getMonsterName() {
		return monsterName;
	}

	public void setMonsterName(String monsterName) {
		this.monsterName = monsterName;
	}

	public int getBaseHp() {
		return baseHp;
	}

	public void setBaseHp(int baseHp) {
		this.baseHp = baseHp;
	}

	public int getBaseAt() {
		return baseAt;
	}

	public void setBaseAt(int baseAt) {
		this.baseAt = baseAt;
	}

	public int getElementId() {
		return elementId;
	}

	public void setElementId(int elementId) {
		this.elementId = elementId;
	}

	public String getElement() {
		return element;
	}

	public void setElement(String element) {
		this.element = element;
	}
}