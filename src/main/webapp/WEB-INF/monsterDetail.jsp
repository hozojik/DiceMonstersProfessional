<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>モンスター詳細</title>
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
	width: 600px;
	margin: 0 auto;
	background: rgba(255, 255, 255, 0.2);
	border: 1px solid rgba(255, 255, 255, 0.3);
	border-radius: 15px;
	padding: 25px;
	box-shadow: 0 4px 15px rgba(0, 0, 0, 0.3);
	color: white;
	text-align: center;
}

.monster-image {
	width: 200px;
	height: 200px;
	object-fit: contain;
}

.monster-name {
	font-size: 30px;
	font-weight: bold;
	margin: 10px 0;
}

.rank {
	font-size: 22px;
	color: #ffcc00;
	margin-bottom: 20px;
}

.status-box {
	background-color: rgba(0, 0, 0, 0.2);
	border-radius: 10px;
	padding: 15px;
	margin-bottom: 20px;
}

.status-row {
	display: flex;
	justify-content: space-between;
	padding: 6px 0;
	border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.menu-title {
	font-size: 20px;
	font-weight: bold;
	margin-bottom: 15px;
}

.menu-grid {
	display: grid;
	grid-template-columns: 1fr 1fr;
	gap: 10px;
}

.menu-grid button {
	width: 100%;
	padding: 10px;
	border: none;
	border-radius: 5px;
	background-color: #4CAF50;
	color: white;
	cursor: pointer;
	font-weight: bold;
}

.menu-grid button:hover {
	opacity: 0.9;
}

.back {
	margin-top: 20px;
}

.back a {
	color: white;
	text-decoration: none;
	font-size: 16px;
}

.success-message {
	background: #4CAF50;
	color: white;
	padding: 12px;
	border-radius: 8px;
	margin-bottom: 20px;
	font-weight: bold;
}
</style>
</head>
<body>

	<c:choose>
		<c:when test="${empty monster}">
			<div class="common-container">
				<h2>モンスター情報を取得できませんでした</h2>
			</div>
		</c:when>
		<c:otherwise>
			<div class="common-container">

				<c:choose>

					<c:when test="${source == 'mix'}">

						<div class="success-message">配合に成功しました！</div>

					</c:when>

					<c:when test="${source == 'evolution'}">

						<div class="success-message">進化に成功しました！</div>

					</c:when>

				</c:choose>


				<img class="monster-image"
					src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
					alt="${monster.monsterName}">
				<div class="monster-name">${monster.monsterName}</div>
				<div class="rank">★${monster.rank}</div>

				<div class="status-box">
					<div class="status-row">
						<span>属性</span> <span>${monster.element}</span>
					</div>
					<div class="status-row">
						<span>性別</span> <span>${monster.genderMark}</span>
					</div>
					<div class="status-row">
						<span>レベル</span> <span>${monster.level} / 100</span>
					</div>
					<div class="status-row">
						<span>HP</span> <span>${monster.maxHp}</span>
					</div>
					<div class="status-row">
						<span>攻撃力</span> <span>${monster.attack}</span>
					</div>
					<div class="status-row">
						<span>次Lvまで</span> <span><c:choose>
								<c:when test="${monster.level >= 100}">MAX</c:when>
								<c:otherwise>${monster.maxExp - monster.exp}</c:otherwise>
							</c:choose></span>
					</div>
					<c:if test="${not empty monster.equipment_name}">
						<div class="status-row">
							<span>装備</span> <span>${monster.equipment_name}</span>
						</div>
						<div class="status-row">
							<span>HP補正</span> <span>+${monster.addHp}</span>
						</div>
						<div class="status-row">
							<span>攻撃補正</span> <span>+${monster.addAt}</span>
						</div>
					</c:if>
				</div>

				<div class="menu-title">モンスター管理</div>
				<div class="menu-grid">
					<form
						action="${pageContext.request.contextPath}/MonsterTrainingServlet"
						method="get">
						<input type="hidden" name="monsterBoxId"
							value="${monster.monsterBoxId}">
						<button type="submit">育成</button>
					</form>
					<c:if test="${monster.rank < 4}">
						<form
							action="${pageContext.request.contextPath}/MonsterEvolutionServlet"
							method="get">
							<input type="hidden" name="monsterBoxId"
								value="${monster.monsterBoxId}">
							<button type="submit">進化</button>
						</form>
					</c:if>
					<form
						action="${pageContext.request.contextPath}/EquipmentSelectServlet"
						method="get">
						<input type="hidden" name="monsterBoxId"
							value="${monster.monsterBoxId}">
						<button type="submit">装備変更</button>
					</form>
					<c:if test="${not empty monster.equipment_name}">
						<form
							action="${pageContext.request.contextPath}/EquipmentRemoveServlet"
							method="post">
							<input type="hidden" name="monsterBoxId"
								value="${monster.monsterBoxId}">
							<button type="submit">装備解除</button>
						</form>
					</c:if>
					<form
						action="${pageContext.request.contextPath}/MonsterDiceServlet"
						method="get">
						<input type="hidden" name="monsterBoxId"
							value="${monster.monsterBoxId}">
						<button type="submit">ダイス変更</button>
					</form>
				</div>

				<div class="back">

					<c:choose>

						<c:when test="${source == 'equipmentSell'}">

							<a
								href="${pageContext.request.contextPath}/EquipmentInventoryServlet?sellMode=true">
								← 装備売却画面へ戻る </a>

						</c:when>

						<c:when test="${source == 'inventory'}">

							<a href="${pageContext.request.contextPath}/InventoryServlet">
								← インベントリへ戻る </a>

						</c:when>

						<c:otherwise>

							<a href="${pageContext.request.contextPath}/MonsterListServlet">
								← モンスター一覧へ戻る </a>

						</c:otherwise>

					</c:choose>

				</div>
			</div>
		</c:otherwise>
	</c:choose>

</body>
</html>