package model.battle;

import java.io.Serializable;

public class DropItem implements Serializable {

    private int itemId;
    private String itemName;
    private int amount;

    public DropItem() {}

    public DropItem(int itemId, String itemName, int amount) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.amount = amount;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getAmount() {
        return amount;
    }

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}
}