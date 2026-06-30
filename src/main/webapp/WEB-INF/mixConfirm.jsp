<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<c:set var="mixMonsterServletPath"
	value="${contextPath}/MixMonsterServlet" />

<c:set var="mixExecuteServletPath"
	value="${contextPath}/MixExecuteServlet" />

<c:set var="resultMonsterGender" value="?" />

<c:set var="resultMonsterInitialLevel" value="1" />

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>配合確認</title>

<link rel="stylesheet" href="${contextPath}/css/monsterList.css">

</head>

<body>

	<h1>配合確認</h1>

	<div class="menu">

		<a href="${mixMonsterServletPath}"> 配合画面へ戻る </a>

	</div>

	<div class="mix-confirm-container">

		<c:forEach var="cardPosition" begin="1" end="3">

			<c:choose>

				<c:when test="${cardPosition == 1}">

					<c:set var="displayMonster" value="${monster1}" />

					<c:set var="displayGender" value="${monster1.genderMark}" />

					<c:set var="displayLevel" value="${monster1.level}" />

				</c:when>

				<c:when test="${cardPosition == 2}">

					<c:set var="displayMonster" value="${monster2}" />

					<c:set var="displayGender" value="${monster2.genderMark}" />

					<c:set var="displayLevel" value="${monster2.level}" />

				</c:when>

				<c:otherwise>

					<c:set var="displayMonster" value="${resultMonster}" />

					<c:set var="displayGender" value="${resultMonsterGender}" />

					<c:set var="displayLevel" value="${resultMonsterInitialLevel}" />

				</c:otherwise>

			</c:choose>

			<div class="monster-card">

				<img
					src="${contextPath}/images/monster/${displayMonster.monsterId}.png"
					alt="${displayMonster.monsterName}">

				<div class="monster-name">${displayMonster.monsterName}</div>

				<div class="monster-rank">★${displayMonster.rank}</div>

				<div class="status">

					<p>性別：${displayGender}</p>

					<p>Lv：${displayLevel}</p>

				</div>

			</div>

			<c:choose>

				<c:when test="${cardPosition == 1}">

					<div class="mix-arrow">＋</div>

				</c:when>

				<c:when test="${cardPosition == 2}">

					<div class="mix-arrow">→</div>

				</c:when>

			</c:choose>

		</c:forEach>

	</div>

	<div class="button-area">

		<form action="${mixExecuteServletPath}" method="post">

			<input type="hidden" name="monsterBoxId1"
				value="${monster1.monsterBoxId}"> <input type="hidden"
				name="monsterBoxId2" value="${monster2.monsterBoxId}">

			<button type="submit">配合する</button>

		</form>

		<form action="${mixMonsterServletPath}" method="get">

			<button type="submit">戻る</button>

		</form>

	</div>

</body>

</html>
