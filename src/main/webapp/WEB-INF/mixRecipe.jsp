<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>配合レシピ一覧</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>

<body>

	<h1>配合レシピ一覧</h1>

	<div class="recipe-info">

		<h2>配合ルール</h2>

		<ul>

			<li>同ランク同士のモンスターのみ配合可能</li>

			<li>両方ともLv10以上である必要があります</li>

			<li>♂と♀の異性同士で配合可能です</li>

			<li>配合結果は図鑑登録後に公開されます。</li>
			<li>未登録モンスターは？？？と表示されますが、</li>
			<li>実際の配合確認画面では結果を確認できます。。</li>

		</ul>

	</div>

	<div class="menu">

		<a href="${pageContext.request.contextPath}/MixMonsterServlet">

			配合画面へ戻る </a>

	</div>

	<div class="recipe-header">配合結果は図鑑登録後に表示されます</div>

	<c:set var="searchAction" value="MixRecipeServlet" />

	<%@ include file="/WEB-INF/common/monsterSearch.jsp"%>

	<c:choose>

		<c:when test="${empty recipeList}">

			<p class="message">レシピが存在しません</p>

		</c:when>

		<c:otherwise>

			<div class="recipe-container">

				<c:forEach var="recipe" items="${recipeList}">

					<div class="recipe-row">

						<div class="recipe-rank">★${recipe.rank}</div>

						<div class="recipe-materials">

							<span>${recipe.parent1Name}</span> <span class="recipe-plus">＋</span>

							<span>${recipe.parent2Name}</span>

						</div>

						<div class="recipe-arrow">→</div>

						<div class="recipe-result">

							<div class="recipe-result">${recipe.resultName}</div>

						</div>

					</div>

				</c:forEach>

			</div>

			<jsp:include page="/WEB-INF/common/pagination.jsp">

				<jsp:param name="pageUrl"
					value="${pageContext.request.contextPath}/MixRecipeServlet?monsterName=${param.monsterName}&sort=${param.sort}&element=${param.element}&rank=${param.rank}" />

			</jsp:include>

		</c:otherwise>

	</c:choose>

</body>

</html>
