package model;

import java.io.Serializable;
import java.sql.Timestamp;

public class GachaHistory
		implements Serializable {

	private int historyId;

	private int playerId;

	private int monsterMasterId;

	private String monsterName;

	private String gachaName;

	private Timestamp gachaDate;

	private int rank;

	public GachaHistory() {
	}

	public int getHistoryId() {
		return historyId;
	}

	public void setHistoryId(
			int historyId) {

		this.historyId = historyId;
	}

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(
			int playerId) {

		this.playerId = playerId;
	}

	public int getMonsterMasterId() {
		return monsterMasterId;
	}

	public void setMonsterMasterId(
			int monsterMasterId) {

		this.monsterMasterId = monsterMasterId;
	}

	public String getMonsterName() {
		return monsterName;
	}

	public void setMonsterName(
			String monsterName) {

		this.monsterName = monsterName;
	}

	public String getGachaName() {
		return gachaName;
	}

	public void setGachaName(
			String gachaName) {

		this.gachaName = gachaName;
	}

	public Timestamp getGachaDate() {
		return gachaDate;
	}

	public void setGachaDate(
			Timestamp gachaDate) {

		this.gachaDate = gachaDate;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}
}