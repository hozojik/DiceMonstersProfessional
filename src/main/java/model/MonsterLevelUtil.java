package model;

public class MonsterLevelUtil {

	public static final int MAX_LEVEL = 100;

	public static int calcMaxExp(int rank, int level) {
		return rank * 20 + level * level * rank;
	}

	public static MonsterLevelResult addExp(int rank, int level,
			int exp, int gainedExp) {

		int currentLevel = level;
		int currentExp = exp + gainedExp;
		int beforeLevel = level;
		int maxExp = calcMaxExp(rank, currentLevel);

		while (currentLevel < MAX_LEVEL && currentExp >= maxExp) {
			currentExp -= maxExp;
			currentLevel++;

			if (currentLevel < MAX_LEVEL) {
				maxExp = calcMaxExp(rank, currentLevel);
			}
		}

		if (currentLevel >= MAX_LEVEL) {
			currentLevel = MAX_LEVEL;
			currentExp = 0;
			maxExp = 0;
		} else {
			maxExp = calcMaxExp(rank, currentLevel);
		}

		return new MonsterLevelResult(
				currentExp,
				currentLevel,
				maxExp,
				currentLevel > beforeLevel,
				beforeLevel);
	}
}