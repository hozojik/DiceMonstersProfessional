<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>${targetMonster.monsterName}の配合方法</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>

<body>

	<h1>${targetMonster.monsterName}の配合方法</h1>

	<div class="menu">

		<a href="${pageContext.request.contextPath}/MonsterBookServlet">
			図鑑へ戻る </a> <a href="${pageContext.request.contextPath}/MixRecipeServlet">
			配合レシピ一覧 </a>

	</div>

	<div class="monster-recipe-target">

		<div class="monster-no">No.${targetMonster.monsterId}</div>

		<c:choose>

			<c:when test="${targetDiscovered}">

				<img
					src="${pageContext.request.contextPath}/images/monster/${targetMonster.monsterId}.png"
					alt="${targetMonster.monsterName}">

			</c:when>

			<c:otherwise>

				<img
					src="${pageContext.request.contextPath}/images/monster/question.png"
					alt="未発見モンスター">

			</c:otherwise>

		</c:choose>

		<div class="monster-name">${targetMonster.monsterName}</div>

		<c:choose>

			<c:when test="${targetDiscovered}">

				<div class="monster-rank">★${targetMonster.rank}</div>

				<div class="status">
					<p>属性：${targetMonster.element}</p>
				</div>

			</c:when>

			<c:otherwise>

				<div class="monster-rank">★？</div>

				<div class="status">
					<p>属性：？？？</p>
				</div>

			</c:otherwise>

		</c:choose>

	</div>

	<h2 class="section-title">配合方法</h2>

	<c:choose>

		<c:when test="${empty recipeList}">

			<p class="message">このモンスターを結果とする配合方法はありません</p>

		</c:when>

		<c:otherwise>

			<div class="monster-recipe-list">

				<c:forEach var="recipe" items="${recipeList}">

					<c:url var="parent1Url" value="/MonsterRecipeServlet">

						<c:param name="monsterId" value="${recipe.parent1Id}" />

					</c:url>

					<c:url var="parent2Url" value="/MonsterRecipeServlet">

						<c:param name="monsterId" value="${recipe.parent2Id}" />

					</c:url>

					<div class="monster-recipe-row">

						<div class="monster-recipe-card">

							<a href="${parent1Url}" class="book-image-link"> <c:choose>

									<c:when test="${discoveredIds.contains(recipe.parent1Id)}">

										<img
											src="${pageContext.request.contextPath}/images/monster/${recipe.parent1Id}.png"
											alt="${recipe.parent1Name}">

									</c:when>

									<c:otherwise>

										<img
											src="${pageContext.request.contextPath}/images/monster/question.png"
											alt="未発見モンスター">

									</c:otherwise>

								</c:choose>

							</a>

							<div class="monster-name">${recipe.parent1Name}</div>

						</div>

						<div class="monster-recipe-symbol">＋</div>

						<div class="monster-recipe-card">

							<a href="${parent2Url}" class="book-image-link"> <c:choose>

									<c:when test="${discoveredIds.contains(recipe.parent2Id)}">

										<img
											src="${pageContext.request.contextPath}/images/monster/${recipe.parent2Id}.png"
											alt="${recipe.parent2Name}">

									</c:when>

									<c:otherwise>

										<img
											src="${pageContext.request.contextPath}/images/monster/question.png"
											alt="未発見モンスター">

									</c:otherwise>

								</c:choose>

							</a>

							<div class="monster-name">${recipe.parent2Name}</div>

						</div>

						<div class="monster-recipe-symbol">→</div>

						<div class="monster-recipe-card">

							<c:choose>

								<c:when test="${targetDiscovered}">

									<img
										src="${pageContext.request.contextPath}/images/monster/${targetMonster.monsterId}.png"
										alt="${targetMonster.monsterName}">

								</c:when>

								<c:otherwise>

									<img
										src="${pageContext.request.contextPath}/images/monster/question.png"
										alt="未発見モンスター">

								</c:otherwise>

							</c:choose>

							<div class="monster-name">${targetMonster.monsterName}</div>

						</div>

					</div>

				</c:forEach>

			</div>

		</c:otherwise>

	</c:choose>

</body>

</html>

