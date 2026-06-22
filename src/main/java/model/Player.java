package model;

//プレイヤーのモデル
public class Player {
	
	private int playerId;
	private String playerName;
	private String password;
	private int skillId;
	private int gold;
	
	public Player() {}
	
	public Player(int playerId, String playerName, String password, int skillId, int gold) {
		super();
		this.playerId = playerId;
		this.playerName = playerName;
		this.password = password;
		this.skillId = skillId;
		this.gold = gold;
	}
	
	public Player(String playerName, String password) {
		this.playerName = playerName;
		this.password = password;
	}
	
	public int getPlayerId() {
		return playerId;
	}
	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}
	public String getPlayerName() {
		return playerName;
	}
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getSkillId() {
		return skillId;
	}
	public void setSkillId(int skillId) {
		this.skillId = skillId;
	}
	public int getGold() {
		return gold;
	}
	public void setGold(int gold) {
		this.gold = gold;
	}
	
}
