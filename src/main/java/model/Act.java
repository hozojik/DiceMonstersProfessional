package model;

import java.io.Serializable;

public class Act implements Serializable{

	private int actId;
    private String actName;
    private double attackRate;
    private double statusRate;
    private double attackMultiplier;
    private int elementId;
    private String actInfo;
    private int tagId;
    private int learnLevel;
    private int statusId;
    private int dicePosition;
    private int rarity;
    private int requiredRank;
 

	public Act() {}
    
    public Act(int actId, String actName, double attackRate, double statusRate,
            double attackMultiplier, int elementId, String actInfo,
            int tagId, int learnLevel, int statusId) {

	     this.actId = actId;
	     this.actName = actName;
	     this.attackRate = attackRate;
	     this.statusRate = statusRate;
	     this.attackMultiplier = attackMultiplier;
	     this.elementId = elementId;
	     this.actInfo = actInfo;
	     this.tagId = tagId;
	     this.learnLevel = learnLevel;
	     this.statusId = statusId;
    }
    
    //寳蔵寺追加、技変更タグ獲得
    public String getTagName() {

    	switch(tagId) {
    	case 1: return "攻撃";
    	case 2: return "回復";
    	case 3: return "状態異常";
    	case 4: return "失敗";
    	case 5: return "自爆";
    	default: return "";
    	}
    }

	public int getActId() {
		return actId;
	}

	public String getActName() {
		return actName;
	}

	public double getAttackRate() {
		return attackRate;
	}

	public double getStatusRate() {
		return statusRate;
	}

	public double getAttackMultiplier() {
		return attackMultiplier;
	}

	public int getElementId() {
		return elementId;
	}

	public String getActInfo() {
		return actInfo;
	}

	public int getTagId() {
		return tagId;
	}

	public int getLearnLevel() {
		return learnLevel;
	}

	public int getStatusId() {
		return statusId;
	}
	
	public int getDicePosition() {
		return dicePosition;
	}

	public void setDicePosition(int dicePosition) {
		this.dicePosition = dicePosition;
	}

	public int getRarity() {
		return rarity;
	}

	public void setRarity(int rarity) {
		this.rarity = rarity;
	}

	public int getRequiredRank() {
		return requiredRank;
	}

	public void setRequiredRank(int requiredRank) {
		this.requiredRank = requiredRank;
	}


}
