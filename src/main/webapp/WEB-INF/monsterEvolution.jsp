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
	margin: 0;
	padding: 30px;
	background: linear-gradient(rgba(0, 0, 0, .35), rgba(0, 0, 0, .35)),
		url("${pageContext.request.contextPath}/images/loginRegisterDesign/default.png");
	background-size: cover;
	background-position: center;
	background-repeat: no-repeat;
	background-attachment: fixed;
	font-family: sans-serif;
	color: white;
	text-align: center;
}

.container {
	width: 900px;
	margin: 30px auto;
	background: rgba(20, 20, 20, 0.92);
	border: 2px solid #c89f3d;
	border-radius: 20px;
	padding: 30px;
	box-shadow: 0 0 20px rgba(0, 0, 0, 0.5);
}

h1 {
	color: #ffd54f;
	margin-bottom: 25px;
}

.error {
	color: #ff6b6b;
	font-weight: bold;
	font-size: 20px;
	margin-bottom: 20px;
}

.monster-area {
	display: flex;
	justify-content: space-around;
	align-items: center;
	margin-top: 30px;
}

.monster-card {
	width: 240px;
	padding: 20px;
	border: 2px solid #666;
	border-radius: 15px;
	background: rgba(255, 255, 255, 0.08);
}

.monster-card img {
	width: 180px;
	height: 180px;
	object-fit: contain;
}

.arrow {
	font-size: 60px;
	font-weight: bold;
	color: #ffd54f;
}

.monster-name {
	font-size: 24px;
	font-weight: bold;
	margin-top: 10px;
	color: #ffffff;
}

.rank {
	color: gold;
	font-weight: bold;
	font-size: 20px;
	margin-top: 8px;
	margin-bottom: 10px;
}

.info {
	margin-top: 30px;
	font-size: 22px;
	font-weight: bold;
}

.notice {
	color: #ff8a80;
	font-weight: bold;
	font-size: 18px;
	margin-top: 20px;
}

.button-area {
	margin-top: 40px;
}

.button-area form {
	display: inline-block;
	margin: 0 10px;
}

button {
	padding: 12px 30px;
	font-size: 18px;
	font-weight: bold;
	border: none;
	border-radius: 10px;
	cursor: pointer;
	color: white;
}

.evolution-btn {
	background: #4caf50;
}

.back-btn {
	background: #607d8b;
}

button:hover {
	filter: brightness(1.1);
}
</style>

</head>

<body>

	<div class="container">

		<h1>進化確認</h1>

		<c:if test="${not empty errorMsg}">
			<div class="error">${errorMsg}</div>
		</c:if>

		<div class="monster-area">

			<div class="monster-card">

				<img
					src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
					alt="${monster.monsterName}">

				<div class="monster-name">${monster.monsterName}</div>

				<div class="rank">★${monster.rank}</div>

				<p>属性：${monster.element}</p>

				<p>性別：${monster.genderMark}</p>

				<p>Lv ${monster.level}</p>

			</div>

			<div class="arrow">→</div>

			<div class="monster-card">

				<img
					src="${pageContext.request.contextPath}/images/monster/question.png"
					alt="???">

				<div class="monster-name">？？？</div>

				<div class="rank">★${nextRank}</div>

				<p>属性：${monster.element}</p>

				<p>性別：${monster.genderMark}</p>

				<p>Lv 1</p>

			</div>

		</div>

		<div class="info">
			<p>進化石：${evolutionStoneCount} / ${requiredItemCount}</p>
		</div>

		<p class="notice">進化するとレベルは1に戻ります</p>

		<div class="button-area">

			<form
				action="${pageContext.request.contextPath}/MonsterEvolutionServlet"
				method="post">

				<input type="hidden" name="monsterBoxId"
					value="${monster.monsterBoxId}">

				<button class="evolution-btn" type="submit">進化する</button>

			</form>

			<form
				action="${pageContext.request.contextPath}/MonsterDetailServlet"
				method="get">

				<input type="hidden" name="monsterBoxId"
					value="${monster.monsterBoxId}">

				<button class="back-btn" type="submit">戻る</button>

			</form>

		</div>

	</div>

</body>
</html>