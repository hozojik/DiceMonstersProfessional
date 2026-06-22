package model;

import java.io.Serializable;

public class MonsterAct implements Serializable {

	private static final long serialVersionUID = 1L;

	private int actBoxId;
	private int dicePosition;
	private int actId;
	private int monsterBoxId;

	public MonsterAct() {
	}

	public MonsterAct(int actBoxId, int dicePosition, int actId, int monsterBoxId) {
		this.actBoxId = actBoxId;
		this.dicePosition = dicePosition;
		this.actId = actId;
		this.monsterBoxId = monsterBoxId;
	}

	public int getActBoxId() {
		return actBoxId;
	}

	public void setActBoxId(int actBoxId) {
		this.actBoxId = actBoxId;
	}

	public int getDicePosition() {
		return dicePosition;
	}

	public void setDicePosition(int dicePosition) {
		this.dicePosition = dicePosition;
	}

	public int getActId() {
		return actId;
	}

	public void setActId(int actId) {
		this.actId = actId;
	}

	public int getMonsterBoxId() {
		return monsterBoxId;
	}

	public void setMonsterBoxId(int monsterBoxId) {
		this.monsterBoxId = monsterBoxId;
	}
}