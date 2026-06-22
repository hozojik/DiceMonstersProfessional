package model;

import java.io.Serializable;

public class DropMonster implements Serializable {
	private static final long serialVersionUID = 1L;

	private Integer dropId;
	private Integer elementId;
	private Integer rank;
	private String dropType; // drop_type ('GOLD' または 'ITEM')
	private Integer itemId;
	private Integer minAmount;
	private Integer maxAmount;
	private Float dropRate;

	public DropMonster() {
	}

	public DropMonster(Integer dropId, Integer elementId, Integer rank, String dropType,
			Integer itemId, Integer minAmount, Integer maxAmount, Float dropRate) {
		this.dropId = dropId;
		this.elementId = elementId;
		this.rank = rank;
		this.dropType = dropType;
		this.itemId = itemId;
		this.minAmount = minAmount;
		this.maxAmount = maxAmount;
		this.dropRate = dropRate;
	}

	public Integer getDropId() {
		return dropId;
	}

	public void setDropId(Integer dropId) {
		this.dropId = dropId;
	}

	public Integer getElementId() {
		return elementId;
	}

	public void setElementId(Integer elementId) {
		this.elementId = elementId;
	}

	public Integer getRank() {
		return rank;
	}

	public void setRank(Integer rank) {
		this.rank = rank;
	}

	public String getDropType() {
		return dropType;
	}

	public void setDropType(String dropType) {
		this.dropType = dropType;
	}

	public Integer getItemId() {
		return itemId;
	}

	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}

	public Integer getMinAmount() {
		return minAmount;
	}

	public void setMinAmount(Integer minAmount) {
		this.minAmount = minAmount;
	}

	public Integer getMaxAmount() {
		return maxAmount;
	}

	public void setMaxAmount(Integer maxAmount) {
		this.maxAmount = maxAmount;
	}

	public Float getDropRate() {
		return dropRate;
	}

	public void setDropRate(Float dropRate) {
		this.dropRate = dropRate;
	}
}