package model;

public class Ranking {

	private int playerId;

	private String playerName;

	private int winCount;

	private int battleCount;
	private double winRate;

	public Ranking() {
	}

	public Ranking(
			int playerId,
			String playerName,
			int winCount) {

		this.playerId = playerId;
		this.playerName = playerName;
		this.winCount = winCount;
	}

	public int getPlayerId() {
		return playerId;
	}

	public void setPlayerId(
			int playerId) {

		this.playerId = playerId;
	}

	public String getPlayerName() {
		return playerName;
	}

	public void setPlayerName(
			String playerName) {

		this.playerName = playerName;
	}

	public int getWinCount() {
		return winCount;
	}

	public void setWinCount(
			int winCount) {

		this.winCount = winCount;
	}

	public int getBattleCount() {
		return battleCount;
	}

	public void setBattleCount(int battleCount) {
		this.battleCount = battleCount;
	}

	public double getWinRate() {
		return winRate;
	}

	public void setWinRate(double winRate) {
		this.winRate = winRate;
	}
}