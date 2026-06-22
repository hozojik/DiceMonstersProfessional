package model;

import java.io.Serializable;

public class ItemBox implements Serializable {

    private int itemboxID;
    private int playerID;
    private int itemAmount;
    private int itemID;
    
    private int itemExp;

// item_masterから取得する情報
private String itemName;
private String itemType;
private String itemEffect;
private int rarity;
private int sellPrice;

public ItemBox() {
}

public ItemBox(
        int itemboxID,
        int playerID,
        int itemAmount,
        int itemID,
        String itemName,
        String itemType,
        String itemEffect,
        int itemExp,
        int rarity,
        int sellPrice) {

    this.itemboxID = itemboxID;
    this.playerID = playerID;
    this.itemAmount = itemAmount;
    this.itemID = itemID;
    this.itemName = itemName;
    this.itemType = itemType;
    this.itemEffect = itemEffect;
    this.itemExp = itemExp;
    this.rarity = rarity;
    this.sellPrice = sellPrice;
}

public int getItemboxID() {
    return itemboxID;
}

public void setItemboxID(int itemboxID) {
    this.itemboxID = itemboxID;
}

//追加：JSPの ${item.itemBoxId} に対応するため
public int getItemBoxId() {
 return itemboxID;
}

public void setItemBoxId(int itemBoxId) {
 this.itemboxID = itemBoxId;
}

public int getPlayerID() {
    return playerID;
}

public void setPlayerID(int playerID) {
    this.playerID = playerID;
}

public int getItemAmount() {
    return itemAmount;
}

public void setItemAmount(int itemAmount) {
    this.itemAmount = itemAmount;
}

public int getItemID() {
    return itemID;
}

public void setItemID(int itemID) {
    this.itemID = itemID;
}

public String getItemName() {
    return itemName;
}

public void setItemName(String itemName) {
    this.itemName = itemName;
}

public String getItemType() {
    return itemType;
}

public void setItemType(String itemType) {
    this.itemType = itemType;
}

public String getItemEffect() {
    return itemEffect;
}

public void setItemEffect(String itemEffect) {
    this.itemEffect = itemEffect;
}

public int getItemExp() {
    return itemExp;
}

public void setItemExp(int itemExp) {
    this.itemExp = itemExp;
}

public int getRarity() {
    return rarity;
}

public void setRarity(int rarity) {
    this.rarity = rarity;
}

public int getSellPrice() {
    return sellPrice;
}

public void setSellPrice(int sellPrice) {
    this.sellPrice = sellPrice;
}

}
