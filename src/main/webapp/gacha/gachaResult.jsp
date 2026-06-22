<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="model.MonsterMaster"%>

<%
MonsterMaster monster = (MonsterMaster) request.getAttribute("monster");

Character gender = (Character) request.getAttribute("gender");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>ガチャ結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaResult.css">

</head>

<body>

	<h1>ガチャ結果</h1>

	<%
	if (monster != null) {
	%>

	<%
	if (monster.getRank() == 3) {
	%>

	<div class="rare-message">★3モンスター獲得！</div>

	<%
	}
	%>

	<div class="result-box">

		<div class="monster-image-area">

			<img
				src="${pageContext.request.contextPath}/images/monster/<%= monster.getMonsterId() %>.png"
				alt="<%= monster.getMonsterName() %>">

		</div>

		<div class="result-name">

			<%=monster.getMonsterName()%>

		</div>

		<div class="status-grid">

			<div class="status-row">

				<span class="status-label"> 性別 </span> <span> <%
 if (gender != null && gender == 'M') {
 %> <span class="gender-male"> ♂ オス </span> <%
 } else {
 %> <span class="gender-female"> ♀ メス </span> <%
 }
 %>

				</span>

			</div>

			<div class="status-row">

				<span class="status-label"> レア度 </span> <span> ★<%=monster.getRank()%>
				</span>

			</div>

			<div class="status-row">

				<span class="status-label"> HP </span> <span> <%=monster.getBaseHp()%>
				</span>

			</div>

			<div class="status-row">

				<span class="status-label"> 攻撃力 </span> <span> <%=monster.getBaseAt()%>
				</span>

			</div>

		</div>

	</div>

	<%
	} else {
	%>

	<div class="result-box">

		<p>モンスター情報を取得できませんでした。</p>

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
