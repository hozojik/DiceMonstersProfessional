package model;

import java.io.Serializable;

public class ItemMaster implements Serializable {

private int itemID;
private String itemName;
private String itemType;
private String itemEffect;
private int rarity;
private int sellPrice;

public ItemMaster() {
}

public ItemMaster(
        int itemID,
        String itemName,
        String itemType,
        String itemEffect,
        int rarity,
        int sellPrice) {

    this.itemID = itemID;
    this.itemName = itemName;
    this.itemType = itemType;
    this.itemEffect = itemEffect;
    this.rarity = rarity;
    this.sellPrice = sellPrice;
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
