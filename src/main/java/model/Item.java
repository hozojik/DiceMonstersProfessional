package model;

import java.io.Serializable;

//アイテムの情報をもつモデル
public class Item implements Serializable{

	//フィールド
	private int itemBoxId;
	private int itemId;
	private String itemName;
	private String itemType;
	private String itemEffect;
	private int playerId;
	private String playerName;
	
	//コンストラクタ
	public Item() {}
	
	public Item(int itemBoxId, int itemId, String itemName, String itemType, String itemEffect, int playerId, String playerName) {
		this.itemBoxId = itemBoxId;
		this.itemId = itemId;
		this.itemName = itemName;
		this.itemType = itemType;
		this.itemEffect = itemEffect;
		this.playerId = playerId;
		this.playerName = playerName;
	}

	//アイテムの情報を取得

	public int getItemBoxId() {
		return itemBoxId;
	}
	
	public void setItemBoxId(int itemBoxId) {
		this.itemBoxId = itemBoxId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public void setItemType(String itemType) {
		this.itemType = itemType;
	}

	public void setItemEffect(String itemEffect) {
		this.itemEffect = itemEffect;
	}

	public int getItemId() {
		return itemId;
	}
	public String getItemName() {
		return itemName;
	}
	public String getItemType() {
		return itemType;
	}
	public String getItemEffect() {
		return itemEffect;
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
	
}