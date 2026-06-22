package model;

import java.io.Serializable;

//アイテムトレードのモデル
public class ItemTrade implements Serializable{

	//フィールド
	private int itemTradeId;
	private int outItemId;
	private int inItemId;
	
	//コンストラクタ
	public ItemTrade() {}

	public ItemTrade(int itemTradeId, int outItemId, int inItemId) {
		this.itemTradeId = itemTradeId;
		this.outItemId = outItemId;
		this.inItemId = inItemId;
	}

	public int getItemTradeId() {
		return itemTradeId;
	}

	public void setItemTradeId(int itemTradeId) {
		this.itemTradeId = itemTradeId;
	}

	public int getOutItemId() {
		return outItemId;
	}

	public void setOutItemId(int outItemId) {
		this.outItemId = outItemId;
	}

	public int getInItemId() {
		return inItemId;
	}

	public void setInItemId(int inItemId) {
		this.inItemId = inItemId;
	}
	
	
	
}
