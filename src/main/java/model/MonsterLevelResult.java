package model;

public class MonsterLevelResult {

	private int exp;
	private int level;
	private int maxExp;
	private boolean levelUp;
	private int beforeLevel;

	public MonsterLevelResult(int exp, int level, int maxExp,
			boolean levelUp, int beforeLevel) {
		this.exp = exp;
		this.level = level;
		this.maxExp = maxExp;
		this.levelUp = levelUp;
		this.beforeLevel = beforeLevel;
	}

	public int getExp() {
		return exp;
	}

	public int getLevel() {
		return level;
	}

	public int getMaxExp() {
		return maxExp;
	}

	public boolean isLevelUp() {
		return levelUp;
	}

	public int getBeforeLevel() {
		return beforeLevel;
	}
}
