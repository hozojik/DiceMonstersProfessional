<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>進化確認</title>

<style>
body {
	font-family: sans-serif;
	background-color: #f5f5f5;
	text-align: center;
	margin: 0;
	padding: 20px;
}

.container {
	width: 700px;
	margin: 0 auto;
	background: white;
	border-radius: 15px;
	padding: 25px;
	box-shadow: 0 0 15px rgba(0, 0, 0, 0.2);
}

.evolution-area {
	display: flex;
	justify-content: space-around;
	align-items: center;
	margin: 20px 0;
}

.monster-card {
	width: 250px;
	padding: 15px;
	border: 1px solid #ddd;
	border-radius: 10px;
	background: #fafafa;
}

.monster-image {
	width: 150px;
	height: 150px;
	object-fit: contain;
}

.arrow {
	font-size: 40px;
	font-weight: bold;
	color: #666;
}

.monster-name {
	font-size: 22px;
	font-weight: bold;
	margin-top: 10px;
}

.rank {
	font-size: 20px;
	font-weight: bold;
	color: orange;
	margin-bottom: 10px;
}

.status-box {
	width: 450px;
	margin: 20px auto;
	border: 1px solid #ddd;
	border-radius: 10px;
	padding: 15px;
	background-color: #fafafa;
}

.status-row {
	display: flex;
	justify-content: space-between;
	padding: 8px 0;
	border-bottom: 1px solid #eee;
}

.status-row:last-child {
	border-bottom: none;
}

.label {
	font-weight: bold;
}

.notice {
	color: #d32f2f;
	font-weight: bold;
	margin: 20px 0;
}

.button-area {
	display: flex;
	justify-content: center;
	gap: 20px;
	margin-top: 30px;
}

button {
	padding: 12px 30px;
	font-size: 18px;
	border: none;
	border-radius: 8px;
	cursor: pointer;
	color: white;
}

.submit-btn {
	background-color: #4CAF50;
}

.back-btn {
	background-color: #757575;
}

button:hover {
	opacity: 0.9;
}
</style>
</head>
<body>

	<div class="container">

		<h1>進化確認</h1>

		<div class="evolution-area">
			<div class="monster-card">
				<img class="monster-image"
					src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
					alt="${monster.monsterName}">
				<div class="monster-name">${monster.monsterName}</div>
				<div class="rank">★${monster.rank}</div>
			</div>

			<div class="arrow">→</div>

			<div class="monster-card">
				<img class="monster-image"
					src="${pageContext.request.contextPath}/images/monster/question.png"
					alt="???">
				<div class="monster-name">？？？</div>
				<div class="rank">★${nextRank}</div>
			</div>
		</div>

		<div class="status-box">
			<div class="status-row">
				<span class="label">属性</span> <span>${monster.element}</span>
			</div>
			<div class="status-row">
				<span class="label">性別</span> <span>？</span>
			</div>
			<div class="status-row">
				<span class="label">レベル</span> <span>1 / 100</span>
			</div>
			<div class="status-row">
				<span class="label">HP</span> <span>？</span>
			</div>
			<div class="status-row">
				<span class="label">攻撃力</span> <span>？</span>
			</div>
		</div>

		<div class="info">
			<p>進化石：${evolutionStoneCount} / ${requiredItemCount}</p>
		</div>

		<p class="notice">※進化するとレベルは1に戻ります</p>

		<div class="button-area">
			<form
				action="${pageContext.request.contextPath}/MonsterEvolutionServlet"
				method="post">
				<input type="hidden" name="monsterBoxId"
					value="${monster.monsterBoxId}">
				<button type="submit" class="submit-btn">進化する</button>
			</form>

			<form
				action="${pageContext.request.contextPath}/MonsterEvolutionServlet"
				method="get">
				<input type="hidden" name="monsterBoxId"
					value="${monster.monsterBoxId}">
				<button type="submit" class="back-btn">戻る</button>
			</form>
		</div>

	</div>

</body>
</html>