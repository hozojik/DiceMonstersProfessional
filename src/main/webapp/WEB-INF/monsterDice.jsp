<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ダイス構成</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/dice.css">
</head>
<body>

	<div class="container">
		<c:choose>
			<c:when test="${empty monster}">
				<h2>モンスター情報を取得できませんでした</h2>
			</c:when>
			<c:otherwise>
				<div class="monster-header">
					<img class="monster-image"
						src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
						alt="${monster.monsterName}">

					<div class="monster-status-card">
						<h1>${monster.monsterName}</h1>
						<div class="status-grid">
							<div>ランク：★${monster.rank}</div>
							<div>属性：${monster.element}</div>
							<div>レベル：${monster.level}</div>
							<div>HP：${monster.displayHp}</div>
							<div>AT：${monster.displayAt}</div>
						</div>
						<c:if test="${not empty monster.equipment_name}">
							<div class="equipment-box">
								装備：${monster.equipment_name}<br>
								効果：${monster.equipment_effect}
							</div>
						</c:if>
					</div>
				</div>

				<h2 class="dice-title">現在のダイス構成 （ダイスクリックで技変更！）</h2>
				<div class="dice-area">
					<c:forEach var="act" items="${actList}">
						<form
							action="${pageContext.request.contextPath}/MonsterDiceEditServlet"
							method="get">
							<input type="hidden" name="monsterBoxId"
								value="${monster.monsterBoxId}"> <input type="hidden"
								name="dicePosition" value="${act.dicePosition}">
							<button type="submit" class="dice-card">
								<div class="dice-face face${act.dicePosition}">
									<div class="act-overlay">
										<div class="act-name">${act.actName}</div>
									</div>
								</div>
							</button>
						</form>
					</c:forEach>
				</div>

				<div class="button-area">
					<a
						href="${pageContext.request.contextPath}/MonsterDetailServlet?monsterBoxId=${monster.monsterBoxId}">モンスター詳細</a>
					<a href="${pageContext.request.contextPath}/MonsterListServlet">モンスター一覧</a>
				</div>
			</c:otherwise>
		</c:choose>
	</div>

</body>
</html>