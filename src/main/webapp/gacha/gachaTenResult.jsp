<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="model.MonsterMaster"%>

<%
List<MonsterMaster> list = (List<MonsterMaster>) request.getAttribute("monsterList");

List<Character> genderList = (List<Character>) request.getAttribute("genderList");

boolean hasRare = false;

if (list != null) {

	for (MonsterMaster monster : list) {

		if (monster.getRank() == 3) {

	hasRare = true;
	break;

		}

	}

}
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>10連ガチャ結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaResult.css">

</head>

<body>

	<h1>10連ガチャ結果</h1>

	<%
	if (hasRare) {
	%>

	<div class="rare-message">★3モンスター獲得！</div>

	<%
	}
	%>

	<%
	if (list != null && !list.isEmpty()) {
	%>

	<div class="result-grid">

		<%
		for (int i = 0; i < list.size(); i++) {

			MonsterMaster monster = list.get(i);

			char gender = genderList.get(i);
		%>

		<div class="monster-card-result">

			<%
			if (monster.getRank() == 3) {
			%>

			<div class="card-rank-star3">★3</div>

			<%
			} else {
			%>

			<div class="card-rank">

				★<%=monster.getRank()%>

			</div>

			<%
			}
			%>

			<img
				src="${pageContext.request.contextPath}/images/monster/<%= monster.getMonsterId() %>.png"
				alt="<%= monster.getMonsterName() %>">

			<div class="card-name">

				<%=monster.getMonsterName()%>

			</div>

			<div class="card-gender">

				<%
				if (gender == 'M') {
				%>

				<span class="gender-male"> ♂ オス </span>

				<%
				} else {
				%>

				<span class="gender-female"> ♀ メス </span>

				<%
				}
				%>

			</div>

			<%
			if (i == 9) {
			%>

			<div class="guarantee-slot">★2以上確定枠</div>

			<%
			}
			%>

		</div>

		<%
		}
		%>

	</div>

	<%
	} else {
	%>

	<div class="result-box">

		<p>ガチャ結果を取得できませんでした。</p>

	</div>

	<%
	}
	%>

	<div class="gacha-links">

		<a href="GachaServlet"> もう一度ガチャを引く </a> <a href="TopServlet">

			TOPへ戻る </a>

	</div>

</body>

</html>
