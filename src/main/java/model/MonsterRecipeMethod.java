package model;

public class MonsterRecipeMethod {
	private final int parent1Id;
	private final String parent1Name;
	private final int parent2Id;
	private final String parent2Name;

	public MonsterRecipeMethod(int parent1Id, String parent1Name, int parent2Id, String parent2Name) {
		this.parent1Id = parent1Id;
		this.parent1Name = parent1Name;
		this.parent2Id = parent2Id;
		this.parent2Name = parent2Name;
	}

	public int getParent1Id() {
		return parent1Id;
	}

	public String getParent1Name() {
		return parent1Name;
	}

	public int getParent2Id() {
		return parent2Id;
	}

	public String getParent2Name() {
		return parent2Name;
	}
}