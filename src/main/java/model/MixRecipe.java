package model;

import java.io.Serializable;

public class MixRecipe implements Serializable {

	private static final long serialVersionUID = 1L;

	private int mixNumber;

	private int parent1Id;

	private String parent1Name;

	private int parent2Id;

	private String parent2Name;

	private int resultId;

	private String resultName;

	private int rank;

	private int elementId;

	private boolean discovered;

	public MixRecipe() {

	}

	public int getMixNumber() {

		return mixNumber;
	}

	public void setMixNumber(
			int mixNumber) {

		this.mixNumber = mixNumber;
	}

	public int getParent1Id() {

		return parent1Id;
	}

	public void setParent1Id(
			int parent1Id) {

		this.parent1Id = parent1Id;
	}

	public String getParent1Name() {

		return parent1Name;
	}

	public void setParent1Name(
			String parent1Name) {

		this.parent1Name = parent1Name;
	}

	public int getParent2Id() {

		return parent2Id;
	}

	public void setParent2Id(
			int parent2Id) {

		this.parent2Id = parent2Id;
	}

	public String getParent2Name() {

		return parent2Name;
	}

	public void setParent2Name(
			String parent2Name) {

		this.parent2Name = parent2Name;
	}

	public int getResultId() {

		return resultId;
	}

	public void setResultId(
			int resultId) {

		this.resultId = resultId;
	}

	public String getResultName() {

		return resultName;
	}

	public void setResultName(
			String resultName) {

		this.resultName = resultName;
	}

	public int getRank() {

		return rank;
	}

	public void setRank(
			int rank) {

		this.rank = rank;
	}

	public int getElementId() {

		return elementId;
	}

	public void setElementId(
			int elementId) {

		this.elementId = elementId;
	}

	public boolean isDiscovered() {

		return discovered;
	}

	public void setDiscovered(
			boolean discovered) {

		this.discovered = discovered;
	}

}
