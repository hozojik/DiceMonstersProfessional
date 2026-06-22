<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>対人戦モンスター選択</title>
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
	min-height: 100vh;
}

.common-container {
	width: 900px;
	margin: 0 auto;
	background: rgba(255, 255, 255, 0.2);
	border: 1px solid rgba(255, 255, 255, 0.3);
	border-radius: 15px;
	padding: 25px;
	box-shadow: 0 4px 15px rgba(0, 0, 0, 0.3);
}

h1 {
	text-align: center;
	margin-top: 0;
}

.top-back {
	margin-bottom: 20px;
	text-align: center;
}

.filter-box {
	margin: 20px auto;
	padding: 15px;
	background: rgba(255, 255, 255, 0.1);
	border-radius: 10px;
	text-align: center;
}

.filter-box select, .filter-box input {
	padding: 8px;
	margin: 5px;
	border-radius: 5px;
	border: none;
}

.monster-list {
	display: grid;
	grid-template-columns: 1fr 1fr;
	gap: 20px;
	margin-top: 25px;
}

.monster-card {
	border: 1px solid rgba(255, 255, 255, 0.3);
	border-radius: 15px;
	padding: 20px;
	background: rgba(255, 255, 255, 0.1);
	text-align: center;
}

.monster-image {
	width: 150px;
	height: 150px;
	object-fit: contain;
}

.monster-name {
	font-size: 24px;
	font-weight: bold;
	margin-top: 10px;
}

.rank {
	font-size: 20px;
	font-weight: bold;
	color: #ffcc00;
	margin-bottom: 15px;
}

.status-box {
	margin: 15px auto;
	border-radius: 10px;
	padding: 10px;
	background: rgba(0, 0, 0, 0.2);
	text-align: left;
}

.status-row {
	display: flex;
	justify-content: space-between;
	padding: 5px 0;
	border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.status-row:last-child {
	border-bottom: none;
}

.label {
	font-weight: bold;
}

button, input[type="submit"] {
	padding: 10px 20px;
	border: none;
	border-radius: 5px;
	background: #4CAF50;
	color: white;
	cursor: pointer;
	font-weight: bold;
}

button:hover {
	opacity: 0.9;
}

.pagination {
	margin-top: 30px;
	text-align: center;
	font-size: 18px;
}

.pagination a {
	color: white;
	text-decoration: none;
	margin: 0 10px;
}

.current-page {
	font-weight: bold;
	background: #4CAF50;
	padding: 2px 10px;
	border-radius: 5px;
}
</style>
</head>
<body>

	<div class="common-container">
		<h1>使用モンスター選択</h1>
		<div class="top-back">
			<form action="${pageContext.request.contextPath}/BattlePlayerServlet"
				method="get">
				<input type="submit" value="対戦相手一覧へ戻る">
			</form>
		</div>

		<form action="${pageContext.request.contextPath}/BattleTopPvPServlet"
			method="get" class="filter-box">
			<input type="hidden" name="enemyPlayerId" value="${enemyPlayerId}">
			<input type="hidden" name="enemyMonsterBoxId"
				value="${enemyMonsterBoxId}"> 属性： <select name="element">
				<option value="" ${empty element ? 'selected' : ''}>全属性</option>
				<option value="1" ${element == 1 ? 'selected' : ''}>無属性</option>
				<option value="2" ${element == 2 ? 'selected' : ''}>火</option>
				<option value="3" ${element == 3 ? 'selected' : ''}>水</option>
				<option value="4" ${element == 4 ? 'selected' : ''}>木</option>
			</select> ランク： <select name="rank">
				<option value="" ${empty rank ? 'selected' : ''}>全ランク</option>
				<option value="1" ${rank == 1 ? 'selected' : ''}>★1</option>
				<option value="2" ${rank == 2 ? 'selected' : ''}>★2</option>
				<option value="3" ${rank == 3 ? 'selected' : ''}>★3</option>
				<option value="4" ${rank == 4 ? 'selected' : ''}>★4</option>
				<option value="5" ${rank == 5 ? 'selected' : ''}>★5</option>
			</select> 並び順： <select name="sort">
				<option value="levelDesc" ${sort == 'levelDesc' ? 'selected' : ''}>レベル高い順</option>
				<option value="levelAsc" ${sort == 'levelAsc' ? 'selected' : ''}>レベル低い順</option>
				<option value="rankDesc" ${sort == 'rankDesc' ? 'selected' : ''}>ランク高い順</option>
				<option value="rankAsc" ${sort == 'rankAsc' ? 'selected' : ''}>ランク低い順</option>
			</select> <input type="submit" value="絞り込み">
		</form>

		<c:choose>
			<c:when test="${empty monsterList}">
				<h2 style="text-align: center;">表示できるモンスターがいません</h2>
			</c:when>
			<c:otherwise>
				<div class="monster-list">
					<c:forEach var="monster" items="${monsterList}">
						<div class="monster-card">
							<img class="monster-image"
								src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
								alt="${monster.monsterName}">
							<div class="monster-name">${monster.monsterName}</div>
							<div class="rank">★${monster.rank}</div>
							<div class="status-box">
								<div class="status-row">
									<span class="label">属性</span> <span>${monster.element}</span>
								</div>
								<div class="status-row">
									<span class="label">レベル</span> <span>${monster.level}</span>
								</div>
								<div class="status-row">
									<span class="label">HP</span> <span>${monster.displayHp}</span>
								</div>
								<div class="status-row">
									<span class="label">AT</span> <span>${monster.displayAt}</span>
								</div>
								<c:if test="${not empty monster.equipment_name}">
									<div class="status-row">
										<span class="label">装備</span> <span>${monster.equipment_name}</span>
									</div>
								</c:if>
							</div>
							<form
								action="${pageContext.request.contextPath}/BattleConfirmPvPServlet"
								method="post">
								<input type="hidden" name="myMonsterBoxId"
									value="${monster.monsterBoxId}"> <input type="hidden"
									name="enemyPlayerId" value="${enemyPlayerId}"> <input
									type="hidden" name="enemyMonsterBoxId"
									value="${enemyMonsterBoxId}">
								<button type="submit">このモンスターで戦う</button>
							</form>
						</div>
					</c:forEach>
				</div>
			</c:otherwise>
		</c:choose>

		<c:if test="${totalPage > 1}">
			<div class="pagination">
				<c:if test="${currentPage > 1}">
					<a
						href="${pageContext.request.contextPath}/BattleTopPvPServlet?page=${currentPage - 1}&element=${element}&rank=${rank}&sort=${sort}&enemyPlayerId=${enemyPlayerId}&enemyMonsterBoxId=${enemyMonsterBoxId}">前へ</a>
				</c:if>
				<c:forEach var="i" begin="1" end="${totalPage}">
					<c:choose>
						<c:when test="${i == currentPage}">
							<span class="current-page">${i}</span>
						</c:when>
						<c:otherwise>
							<a
								href="${pageContext.request.contextPath}/BattleTopPvPServlet?page=${i}&element=${element}&rank=${rank}&sort=${sort}&enemyPlayerId=${enemyPlayerId}&enemyMonsterBoxId=${enemyMonsterBoxId}">${i}</a>
						</c:otherwise>
					</c:choose>
				</c:forEach>
				<c:if test="${currentPage < totalPage}">
					<a
						href="${pageContext.request.contextPath}/BattleTopPvPServlet?page=${currentPage + 1}&element=${element}&rank=${rank}&sort=${sort}&enemyPlayerId=${enemyPlayerId}&enemyMonsterBoxId=${enemyMonsterBoxId}">次へ</a>
				</c:if>
			</div>
		</c:if>
	</div>
</body>
</html>