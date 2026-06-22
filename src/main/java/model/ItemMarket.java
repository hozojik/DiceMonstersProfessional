package model;

import java.io.Serializable;

public class ItemMarket implements Serializable {

    private int itemTradeId;
    private int itemBoxId;
    private int price;
    private int itemAmount;
    private int sellerPlayerId;

    // アイテム名
    private String itemName;

    // 出品者名
    private String playerName;

    public ItemMarket() {
    }

    public ItemMarket(
            int itemTradeId,
            int itemBoxId,
            int price,
            int itemAmount,
            int sellerPlayerId) {

        this.itemTradeId = itemTradeId;
        this.itemBoxId = itemBoxId;
        this.price = price;
        this.itemAmount = itemAmount;
        this.sellerPlayerId = sellerPlayerId;
    }

    public int getItemTradeId() {
        return itemTradeId;
    }

    public void setItemTradeId(
            int itemTradeId) {

        this.itemTradeId = itemTradeId;
    }

    public int getItemBoxId() {
        return itemBoxId;
    }

    public void setItemBoxId(
            int itemBoxId) {

        this.itemBoxId = itemBoxId;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(
            int price) {

        this.price = price;
    }

    public int getItemAmount() {
        return itemAmount;
    }

    public void setItemAmount(
            int itemAmount) {

        this.itemAmount = itemAmount;
    }

    public int getSellerPlayerId() {
        return sellerPlayerId;
    }

    public void setSellerPlayerId(
            int sellerPlayerId) {

        this.sellerPlayerId = sellerPlayerId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(
            String itemName) {

        this.itemName = itemName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(
            String playerName) {

        this.playerName = playerName;
    }
}