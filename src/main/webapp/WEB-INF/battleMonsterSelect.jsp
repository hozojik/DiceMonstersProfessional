<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>対戦モンスター選択</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>

<body>

	<h1>${enemyPlayer.playerName}のモンスター</h1>

	<div class="menu">

		<a href="${pageContext.request.contextPath}/BattlePlayerServlet">

			対戦相手一覧へ戻る </a>

	</div>

	<c:set var="searchAction" value="BattleMonsterSelectServlet" />

	<%@ include file="/WEB-INF/common/monsterSearch.jsp"%>

	<c:choose>

		<c:when test="${empty monsterList}">

			<p class="message">モンスターが存在しません</p>

		</c:when>

		<c:otherwise>

			<div class="monster-container">

				<c:forEach var="monster" items="${monsterList}">

					<div class="monster-card">

						<img
							src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
							alt="${monster.monsterName}">

						<div class="monster-name">${monster.monsterName}</div>

						<div class="monster-rank">★${monster.rank}</div>

						<div class="status">

							<p>属性：${monster.element}</p>

							<p>性別：${monster.genderMark}</p>

							<p>Lv：${monster.level}/100</p>

							<p>HP：${monster.maxHp}</p>

							<p>攻撃力：${monster.attack}</p>

						</div>

						<form
							action="${pageContext.request.contextPath}/BattleTopPvPServlet"
							method="get">

							<input type="hidden" name="enemyPlayerId"
								value="${enemyPlayer.playerId}"> <input type="hidden"
								name="enemyMonsterBoxId" value="${monster.monsterBoxId}">

							<button type="submit">このモンスターと戦う</button>

						</form>

					</div>

				</c:forEach>

			</div>

			<jsp:include page="/WEB-INF/common/pagination.jsp">

				<jsp:param name="pageUrl"
					value="${pageContext.request.contextPath}/BattleMonsterSelectServlet?enemyPlayerId=${enemyPlayer.playerId}&monsterName=${param.monsterName}&sort=${param.sort}&element=${param.element}&rank=${param.rank}&gender=${param.gender}" />

			</jsp:include>

		</c:otherwise>

	</c:choose>

</body>

</html>