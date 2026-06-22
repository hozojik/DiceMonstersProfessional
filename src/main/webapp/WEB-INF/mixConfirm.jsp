<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>配合確認</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>

<body>

	<h1>配合確認</h1>

	<div class="menu">

		<a href="${pageContext.request.contextPath}/MixMonsterServlet">

			配合画面へ戻る </a>

	</div>

	<div class="mix-confirm-container">
		<div class="monster-card">

			<img
				src="${pageContext.request.contextPath}/images/monster/${monster1.monsterId}.png"
				alt="${monster1.monsterName}">

			<div class="monster-name">${monster1.monsterName}</div>

			<div class="monster-rank">★${monster1.rank}</div>

			<div class="status">

				<p>性別：${monster1.genderMark}</p>

				<p>Lv：${monster1.level}</p>

			</div>

		</div>

		<div class="mix-arrow">＋</div>

		<div class="monster-card">

			<img
				src="${pageContext.request.contextPath}/images/monster/${monster2.monsterId}.png"
				alt="${monster2.monsterName}">

			<div class="monster-name">${monster2.monsterName}</div>

			<div class="monster-rank">★${monster2.rank}</div>

			<div class="status">

				<p>性別：${monster2.genderMark}</p>

				<p>Lv：${monster2.level}</p>

			</div>

		</div>

		<div class="mix-arrow">→</div>

		<div class="monster-card">

			<img
				src="${pageContext.request.contextPath}/images/monster/${resultMonster.monsterId}.png"
				alt="${resultMonster.monsterName}">

			<div class="monster-name">${resultMonster.monsterName}</div>

			<div class="monster-rank">★${resultMonster.rank}</div>

			<div class="status">

				<p>性別：?</p>

				<p>Lv：1</p>

			</div>

		</div>

	</div>

	<div class="button-area">

		<form action="${pageContext.request.contextPath}/MixExecuteServlet"
			method="post">

			<input type="hidden" name="monsterBoxId1"
				value="${monster1.monsterBoxId}"> <input type="hidden"
				name="monsterBoxId2" value="${monster2.monsterBoxId}"> <input
				type="hidden" name="resultMonsterId" value="${resultMonsterId}">

			<button type="submit">配合する</button>

		</form>

		<form action="${pageContext.request.contextPath}/MixMonsterServlet"
			method="get">

			<button type="submit">戻る</button>

		</form>

	</div>

</body>

</html>
