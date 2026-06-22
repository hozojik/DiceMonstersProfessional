<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>トレード成立</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>

<body>

	<h1>トレード成立！</h1>

	<div class="common-container">

		<div class="trade-complete-area">

			<div class="monster-card trade-complete-card">

				<h3>受け取ったモンスター</h3>

				<img
					src="${pageContext.request.contextPath}/images/monster/${outMonster.monsterId}.png"
					alt="${outMonster.monsterName}">

				<div class="monster-name">${outMonster.monsterName}</div>

				<div class="monster-rank">★${outMonster.rank}</div>

				<div class="status">

					<p>属性：${outMonster.element}</p>

					<p>Lv：${outMonster.level}</p>

					<p>HP：${outMonster.displayHp}</p>

					<p>攻撃力：${outMonster.displayAt}</p>

				</div>

			</div>

			<div class="trade-complete-arrow">⇄</div>

			<div class="monster-card trade-complete-card">

				<h3>渡したモンスター</h3>

				<img
					src="${pageContext.request.contextPath}/images/monster/${inMonster.monsterId}.png"
					alt="${inMonster.monsterName}">

				<div class="monster-name">${inMonster.monsterName}</div>

				<div class="monster-rank">★${inMonster.rank}</div>

				<div class="status">

					<p>属性：${inMonster.element}</p>

				</div>

			</div>

		</div>

		<div class="trade-complete-buttons">

			<a class="page-btn"
				href="${pageContext.request.contextPath}/TradeServlet">
				トレード一覧へ戻る </a> <a class="page-btn"
				href="${pageContext.request.contextPath}/TopServlet"> トップへ戻る </a>

		</div>

	</div>

</body>

</html>
