package model;

import java.io.Serializable;

public class Monster implements Serializable{

	private int monsterId;
	private String monsterName;
	private int baseHp;
	private int baseAt;
	private String element;
	
	public Monster() {}
	
	public Monster(int id,String name,int hp,int at,
			String element) {
		this.monsterId = id;
		this.monsterName = name;
		this.baseHp = hp;
		this.baseAt = at;
		this.element = element;
	}

	public int getMonsterId() {
		return monsterId;
	}

	public String getMonsterName() {
		return monsterName;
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
	
}
