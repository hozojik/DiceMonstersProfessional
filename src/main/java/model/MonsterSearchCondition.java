package model;

import jakarta.servlet.http.HttpServletRequest;

public class MonsterSearchCondition {

	private String monsterName;

	private String sort;

	private Integer element;

	private Integer rank;

	private Character gender;

	public MonsterSearchCondition(
			HttpServletRequest request) {

		this.monsterName = request.getParameter(
				"monsterName");

		this.sort = request.getParameter(
				"sort");

		try {

			String elementParam = request.getParameter(
					"element");

			if (elementParam != null
					&& !elementParam.isEmpty()) {

				this.element = Integer.parseInt(
						elementParam);
			}

		} catch (Exception e) {
		}

		try {

			String rankParam = request.getParameter(
					"rank");

			if (rankParam != null
					&& !rankParam.isEmpty()) {

				this.rank = Integer.parseInt(
						rankParam);
			}

		} catch (Exception e) {
		}

		String genderParam = request.getParameter(
				"gender");

		if (genderParam != null
				&& !genderParam.isEmpty()) {

			this.gender = genderParam.charAt(
					0);
		}
	}

	public String getMonsterName() {

		return monsterName;
	}

	public String getSort() {

		return sort;
	}

	public Integer getElement() {

		return element;
	}

	public Integer getRank() {

		return rank;
	}

	public Character getGender() {

		return gender;
	}

}
