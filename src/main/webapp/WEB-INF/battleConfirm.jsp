<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>バトル確認</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/battleConfirm.css">

</head>
<body>

	<c:if test="${not empty errorMessage}">
		<div class="error-box">
			${errorMessage}

			<form action="BattleTopServlet" method="get">
				<input type="submit" value="戻る">
			</form>
		</div>
	</c:if>

	<div class="title-box">
		<h1>⚔ バトル確認 ⚔</h1>
		<p>モンスターの情報を確認してバトルを開始しよう！</p>
	</div>

	<div class="battle-area">

		<!-- 自分 -->
		<div class="monster-card player-card">

			<h2>自分のモンスター</h2>

			<img class="monster-img"
				src="${pageContext.request.contextPath}/images/monster/${battleSession.playerMonster.monster.monsterId}.png"
				alt="player">

			名前：${battleSession.playerMonster.monster.monsterName}<br>
			レベル：${battleSession.playerMonster.monster.level}<br>
			ランク：${battleSession.playerMonster.monster.rank}<br>
			HP：${battleSession.playerMonster.maxHp}<br>
			AT：${battleSession.playerMonster.attack}<br>

			<c:choose>
				<c:when
					test="${empty battleSession.playerMonster.monster.equipment_name}">
                装備：なし
            </c:when>
				<c:otherwise>
                装備：${battleSession.playerMonster.monster.equipment_name}<br>
                効果：${battleSession.playerMonster.monster.equipment_effect}
            </c:otherwise>
			</c:choose>

			<hr>

			プレイヤースキル：${battleSession.playerMonster.monster.skillName}<br>
			効果：${battleSession.playerMonster.monster.skillEffect}<br>


		</div>

		<div class="vs-box">VS</div>

		<!-- 敵 -->
		<div class="monster-card enemy-card">

			<h2>敵モンスター</h2>

			<img class="monster-img"
				src="${pageContext.request.contextPath}/images/monster/${battleSession.enemyMonster.monster.monsterId}.png"
				alt="enemy">

			名前：${battleSession.enemyMonster.monster.monsterName}<br>
			レベル：${battleSession.enemyMonster.monster.level}<br>
			ランク：${battleSession.enemyMonster.monster.rank}<br>
			HP：${battleSession.enemyMonster.maxHp}<br>
			AT：${battleSession.enemyMonster.attack}<br>

			<c:choose>
				<c:when
					test="${empty battleSession.enemyMonster.monster.equipment_name}">
                装備：なし
            </c:when>
				<c:otherwise>
                装備：${battleSession.enemyMonster.monster.equipment_name}<br>
                効果：${battleSession.enemyMonster.monster.equipment_effect}
            </c:otherwise>
			</c:choose>

		</div>

	</div>

	<div class="button-area">

		<form action="BattleServlet" method="post">
			<input type="hidden" name="action" value="start"> <input
				class="start-btn" type="submit" value="⚔ バトル開始">
		</form>

		<form action="BattleTopServlet" method="get">

			<input class="back-btn" type="submit" value="戻る">

		</form>

	</div>

</body>
</html>