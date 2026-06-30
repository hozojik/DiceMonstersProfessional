<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>モンスター図鑑</title>

<link rel="stylesheet" href="${contextPath}/css/monsterList.css">
</head>

<body>

	<h1>モンスター図鑑</h1>

	<c:if test="${not empty errorMessage}">
		<div class="error-message">
			<c:out value="${errorMessage}" />
		</div>
	</c:if>

	<div class="menu-bar">

		<div class="menu-left">

			<a href="${contextPath}/TopServlet"> TOPへ戻る </a>

		</div>

		<div class="menu-right">

			<a href="${contextPath}/MixMonsterServlet"> 配合へ </a>

		</div>

	</div>


	<div class="book-info">
		発見数：${discoveredCount} / ${totalCount} <br>
		検索結果：${filteredCount}件
	</div>

	<div class="search-area">

		<form action="${contextPath}/MonsterBookServlet" method="get">

			<input type="text" name="monsterName" value="${param.monsterName}"
				placeholder="モンスター名"> <select name="sort">

				<option value="">並び順</option>

				<option value="idAsc" ${param.sort == 'idAsc' ? 'selected' : ''}>
					図鑑番号昇順</option>

				<option value="idDesc" ${param.sort == 'idDesc' ? 'selected' : ''}>
					図鑑番号降順</option>

				<option value="rankAsc" ${param.sort == 'rankAsc' ? 'selected' : ''}>
					ランク低い順</option>

				<option value="rankDesc"
					${param.sort == 'rankDesc' ? 'selected' : ''}>ランク高い順</option>

				<option value="nameAsc" ${param.sort == 'nameAsc' ? 'selected' : ''}>
					名前昇順</option>

				<option value="nameDesc"
					${param.sort == 'nameDesc' ? 'selected' : ''}>名前降順</option>

			</select> <select name="element">

				<option value="">全属性</option>

				<option value="1" ${param.element == '1' ? 'selected' : ''}>
					無</option>

				<option value="2" ${param.element == '2' ? 'selected' : ''}>
					火</option>

				<option value="3" ${param.element == '3' ? 'selected' : ''}>
					水</option>

				<option value="4" ${param.element == '4' ? 'selected' : ''}>
					草</option>

			</select> <select name="rank">

				<option value="">全ランク</option>

				<option value="1" ${param.rank == '1' ? 'selected' : ''}>
					★1</option>

				<option value="2" ${param.rank == '2' ? 'selected' : ''}>
					★2</option>

				<option value="3" ${param.rank == '3' ? 'selected' : ''}>
					★3</option>

				<option value="4" ${param.rank == '4' ? 'selected' : ''}>
					★4</option>

				<option value="5" ${param.rank == '5' ? 'selected' : ''}>
					★5</option>

			</select>

			<button type="submit">検索</button>

			<a href="${contextPath}/MonsterBookServlet" class="page-btn">
				リセット </a>

		</form>

	</div>

	<c:choose>

		<c:when test="${empty monsterList}">

			<p class="message">条件に一致するモンスターはいません</p>

		</c:when>

		<c:otherwise>

			<div class="monster-container">

				<c:forEach var="monster" items="${monsterList}">

					<c:url var="treeUrl" value="/MonsterMixTreeServlet">

						<c:param name="monsterId" value="${monster.monsterId}" />

					</c:url>

					<div class="monster-card">

						<div class="monster-no">No.${monster.monsterId}</div>

						<a href="${treeUrl}" class="book-image-link"
							title="${monster.monsterName}の配合樹形図を見る"> <c:choose>

								<c:when test="${discoveredIds.contains(monster.monsterId)}">

									<img
										src="${contextPath}/images/monster/${monster.monsterId}.png"
										alt="${monster.monsterName}"
										onerror="this.onerror=null; this.src='${contextPath}/images/monster/question.png';">

								</c:when>

								<c:otherwise>

									<img src="${contextPath}/images/monster/question.png"
										alt="${monster.monsterName}">

								</c:otherwise>

							</c:choose>

						</a>

						<div class="monster-name">
							<c:out value="${monster.monsterName}" />
						</div>

						<c:choose>

							<c:when test="${discoveredIds.contains(monster.monsterId)}">

								<div class="monster-rank">★${monster.rank}</div>

								<div class="status">
									<p>属性：${monster.element}</p>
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

				</c:forEach>

			</div>

		</c:otherwise>

	</c:choose>

</body>

</html>
