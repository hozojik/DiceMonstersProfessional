<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>モンスター一覧</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>
<body>

	<h1>モンスターボックス</h1>

	<div class="menu">

		<a href="${pageContext.request.contextPath}/TopServlet"> TOPへ戻る </a>

	</div>

	<c:set var="searchAction" value="MonsterListServlet" />

	<%@ include file="/WEB-INF/common/monsterSearch.jsp"%>

	<c:choose>

		<c:when test="${empty monsterList}">

			<p class="message">所持モンスターがいません</p>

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

							<c:if test="${not empty monster.equipment_name}">

								<p>装備：${monster.equipment_name}</p>

							</c:if>

							<c:choose>

								<c:when test="${monster.level >= 100}">

									<p>次Lvまで：MAX</p>

								</c:when>

								<c:otherwise>

									<p>次Lvまで： ${monster.maxExp - monster.exp}</p>

								</c:otherwise>

							</c:choose>

						</div>

						<form
							action="${pageContext.request.contextPath}/MonsterDetailServlet"
							method="get">

							<input type="hidden" name="monsterBoxId"
								value="${monster.monsterBoxId}">

							<button type="submit">詳細</button>

						</form>

						<form
							action="${pageContext.request.contextPath}/EquipmentSelectServlet"
							method="get">

							<input type="hidden" name="monsterBoxId"
								value="${monster.monsterBoxId}">


						</form>

					</div>

				</c:forEach>

			</div>

			<jsp:include page="/WEB-INF/common/pagination.jsp">

				<jsp:param name="pageUrl"
					value="${pageContext.request.contextPath}/MonsterListServlet?monsterName=${param.monsterName}&sort=${param.sort}&element=${param.element}&rank=${param.rank}&gender=${param.gender}" />

			</jsp:include>

		</c:otherwise>

	</c:choose>

</body>
</html>
