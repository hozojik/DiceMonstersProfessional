package model;

import java.io.Serializable;

public class ActMaster implements Serializable {

	private static final long serialVersionUID = 1L;

	private int actId;
	private String actName;
	private double attackRate;
	private double statusRate;
	private double attackMultiplier;
	private int elementId;
	private String actInfo;

	public ActMaster() {
	}

	public ActMaster(int actId, String actName, double attackRate,
			double statusRate, double attackMultiplier,
			int elementId, String actInfo) {

		this.actId = actId;
		this.actName = actName;
		this.attackRate = attackRate;
		this.statusRate = statusRate;
		this.attackMultiplier = attackMultiplier;
		this.elementId = elementId;
		this.actInfo = actInfo;
	}

	public int getActId() {
		return actId;
	}

	public void setActId(int actId) {
		this.actId = actId;
	}

	public String getActName() {
		return actName;
	}

	public void setActName(String actName) {
		this.actName = actName;
	}

	public double getAttackRate() {
		return attackRate;
	}

	public void setAttackRate(double attackRate) {
		this.attackRate = attackRate;
	}

	public double getStatusRate() {
		return statusRate;
	}

	public void setStatusRate(double statusRate) {
		this.statusRate = statusRate;
	}

	public double getAttackMultiplier() {
		return attackMultiplier;
	}

	public void setAttackMultiplier(double attackMultiplier) {
		this.attackMultiplier = attackMultiplier;
	}

	public int getElementId() {
		return elementId;
	}

	public void setElementId(int elementId) {
		this.elementId = elementId;
	}

	public String getActInfo() {
		return actInfo;
	}

	public void setActInfo(String actInfo) {
		this.actInfo = actInfo;
	}
}