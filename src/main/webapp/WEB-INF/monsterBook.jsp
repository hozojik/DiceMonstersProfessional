<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>モンスター図鑑</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>

<body>

	<h1>モンスター図鑑</h1>

	<div class="menu">

		<a href="${pageContext.request.contextPath}/TopServlet"> TOPへ戻る </a>

	</div>

	<div class="book-info">発見数：${discoveredCount} / ${totalCount}</div>

	<div class="monster-container">

		<c:forEach var="monster" items="${monsterList}">

			<div class="monster-card">

				<div class="monster-no">No.${monster.monsterId}</div>

				<c:choose>

					<c:when test="${discoveredIds.contains(monster.monsterId)}">

						<img
							src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
							alt="${monster.monsterName}">

						<div class="monster-name">${monster.monsterName}</div>

						<div class="monster-rank">★${monster.rank}</div>

						<div class="status">

							<p>属性：${monster.element}</p>

						</div>

					</c:when>

					<c:otherwise>

						<img
							src="${pageContext.request.contextPath}/images/monster/question.png"
							alt="???">

						<div class="monster-name">？？？</div>

						<div class="monster-rank">★？</div>

						<div class="status">

							<p>属性：？？？</p>

						</div>

					</c:otherwise>

				</c:choose>

			</div>

		</c:forEach>

	</div>

</body>

</html>
