package model.battle;

import java.util.ArrayList;
import java.util.List;

public class BattleResult {

    private boolean win;
    private int exp;
    private int gold;
    
    private boolean levelUp;
    private int beforeLevel;
    private int afterLevel;
    
    private List<DropItem> dropItemList = new ArrayList<>();

    public BattleResult() {}

    public BattleResult(boolean win, int exp, int gold) {
        this.win = win;
        this.exp = exp;
        this.gold = gold;
       
    }

    public void addDropItem(DropItem item) {
        this.dropItemList.add(item);
    }
    
	public boolean isWin() {
		return win;
	}

	public int getExp() {
		return exp;
	}

	public int getGold() {
		return gold;
	}

	public List<DropItem> getDropItemList() {
		return dropItemList;
	}

	public void setWin(boolean win) {
		this.win = win;
	}

	public void setExp(int exp) {
		this.exp = exp;
	}

	public void setGold(int gold) {
		this.gold = gold;
	}

	public void setDropItemList(List<DropItem> dropItemList) {
		this.dropItemList = dropItemList;
	}

	public boolean isLevelUp() {
		return levelUp;
	}

	public void setLevelUp(boolean levelUp) {
		this.levelUp = levelUp;
	}

	public int getBeforeLevel() {
		return beforeLevel;
	}

	public void setBeforeLevel(int beforeLevel) {
		this.beforeLevel = beforeLevel;
	}

	public int getAfterLevel() {
		return afterLevel;
	}

	public void setAfterLevel(int afterLevel) {
		this.afterLevel = afterLevel;
	}
    
    

}
