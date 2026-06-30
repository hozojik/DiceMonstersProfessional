<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<c:url var="monsterListCssUrl" value="/css/monsterList.css" />
<c:url var="battlePlayerServletUrl" value="/BattlePlayerServlet" />
<c:url var="battleTopPvPServletUrl" value="/BattleTopPvPServlet" />
<c:url var="battleConfirmPvPServletUrl" value="/BattleConfirmPvPServlet" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>対人戦モンスター選択</title>

<link rel="stylesheet" href="<c:out value='${monsterListCssUrl}' />">
</head>

<body>

	<div class="battle-select-page">

		<h1>使用モンスター選択</h1>

		<div class="battle-back-area">

			<form action="${battlePlayerServletUrl}" method="get">
				<input type="submit" value="対戦相手一覧へ戻る" class="battle-back-button">
			</form>

		</div>

		<div class="search-area battle-search-area">

			<form action="${battleTopPvPServletUrl}" method="get">

				<input type="hidden" name="enemyPlayerId"
					value="<c:out value='${enemyPlayerId}' />"> <input
					type="hidden" name="enemyMonsterBoxId"
					value="<c:out value='${enemyMonsterBoxId}' />"> <label>
					モンスター名： <input type="text" name="monsterName"
					value="<c:out value='${param.monsterName}' />" placeholder="モンスター名">
				</label> <label> 属性： <select name="element">

						<option value="" ${empty element ? 'selected' : ''}>全属性</option>

						<option value="1" ${element == 1 ? 'selected' : ''}>無属性</option>

						<option value="2" ${element == 2 ? 'selected' : ''}>火</option>

						<option value="3" ${element == 3 ? 'selected' : ''}>水</option>

						<option value="4" ${element == 4 ? 'selected' : ''}>木</option>

				</select>
				</label> <label> ランク： <select name="rank">

						<option value="" ${empty rank ? 'selected' : ''}>全ランク</option>

						<option value="1" ${rank == 1 ? 'selected' : ''}>★1</option>

						<option value="2" ${rank == 2 ? 'selected' : ''}>★2</option>

						<option value="3" ${rank == 3 ? 'selected' : ''}>★3</option>

						<option value="4" ${rank == 4 ? 'selected' : ''}>★4</option>

						<option value="5" ${rank == 5 ? 'selected' : ''}>★5</option>

				</select>
				</label> <label> 性別： <select name="gender">

						<option value="" ${empty param.gender ? 'selected' : ''}>
							全性別</option>

						<option value="M" ${param.gender == 'M' ? 'selected' : ''}>
							♂</option>

						<option value="F" ${param.gender == 'F' ? 'selected' : ''}>
							♀</option>

				</select>
				</label> <label> 並び順： <select name="sort">

						<option value="levelDesc" ${sort == 'levelDesc' ? 'selected' : ''}>
							レベル高い順</option>

						<option value="levelAsc" ${sort == 'levelAsc' ? 'selected' : ''}>
							レベル低い順</option>

						<option value="rankDesc" ${sort == 'rankDesc' ? 'selected' : ''}>
							ランク高い順</option>

						<option value="rankAsc" ${sort == 'rankAsc' ? 'selected' : ''}>
							ランク低い順</option>

				</select>
				</label> <input type="submit" value="絞り込み" class="battle-filter-button">

			</form>

		</div>

		<c:choose>

			<c:when test="${empty monsterList}">
				<p class="message">表示できるモンスターがいません</p>
			</c:when>

			<c:otherwise>

				<div class="monster-container">

					<c:forEach var="monster" items="${monsterList}">

						<c:url var="monsterImageUrl"
							value="/images/monster/${monster.monsterId}.png" />

						<div class="monster-card battle-monster-card">

							<img src="<c:out value='${monsterImageUrl}' />"
								alt="<c:out value='${monster.monsterName}' />">

							<div class="monster-name">
								<c:out value="${monster.monsterName}" />
							</div>

							<div class="monster-rank">
								★
								<c:out value="${monster.rank}" />
							</div>

							<div class="status">

								<p>
									属性：
									<c:out value="${monster.element}" />
								</p>

								<p>
									レベル：
									<c:out value="${monster.level}" />
								</p>

								<p>
									HP：
									<c:out value="${monster.displayHp}" />
								</p>

								<p>
									AT：
									<c:out value="${monster.displayAt}" />
								</p>

								<c:if test="${not empty monster.equipment_name}">
									<p>
										装備：
										<c:out value="${monster.equipment_name}" />
									</p>
								</c:if>

							</div>

							<form action="${battleConfirmPvPServletUrl}" method="post">

								<input type="hidden" name="myMonsterBoxId"
									value="<c:out value='${monster.monsterBoxId}' />"> <input
									type="hidden" name="enemyPlayerId"
									value="<c:out value='${enemyPlayerId}' />"> <input
									type="hidden" name="enemyMonsterBoxId"
									value="<c:out value='${enemyMonsterBoxId}' />">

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

					<c:url var="previousPageUrl" value="/BattleTopPvPServlet">

						<c:param name="page" value="${currentPage - 1}" />

						<c:param name="monsterName" value="${param.monsterName}" />

						<c:param name="element" value="${element}" />

						<c:param name="rank" value="${rank}" />

						<c:param name="gender" value="${param.gender}" />

						<c:param name="sort" value="${sort}" />

						<c:param name="enemyPlayerId" value="${enemyPlayerId}" />

						<c:param name="enemyMonsterBoxId" value="${enemyMonsterBoxId}" />

					</c:url>

					<a class="page-btn" href="<c:out value='${previousPageUrl}' />">
						前へ </a>

				</c:if>

				<c:forEach var="pageNumber" begin="1" end="${totalPage}">

					<c:choose>

						<c:when test="${pageNumber == currentPage}">

							<span class="page-current"> <c:out value="${pageNumber}" />
							</span>

						</c:when>

						<c:otherwise>

							<c:url var="pageUrl" value="/BattleTopPvPServlet">

								<c:param name="page" value="${pageNumber}" />

								<c:param name="monsterName" value="${param.monsterName}" />

								<c:param name="element" value="${element}" />

								<c:param name="rank" value="${rank}" />

								<c:param name="gender" value="${param.gender}" />

								<c:param name="sort" value="${sort}" />

								<c:param name="enemyPlayerId" value="${enemyPlayerId}" />

								<c:param name="enemyMonsterBoxId" value="${enemyMonsterBoxId}" />

							</c:url>

							<a class="page-btn" href="<c:out value='${pageUrl}' />"> <c:out
									value="${pageNumber}" />
							</a>

						</c:otherwise>

					</c:choose>

				</c:forEach>

				<c:if test="${currentPage < totalPage}">

					<c:url var="nextPageUrl" value="/BattleTopPvPServlet">

						<c:param name="page" value="${currentPage + 1}" />

						<c:param name="monsterName" value="${param.monsterName}" />

						<c:param name="element" value="${element}" />

						<c:param name="rank" value="${rank}" />

						<c:param name="gender" value="${param.gender}" />

						<c:param name="sort" value="${sort}" />

						<c:param name="enemyPlayerId" value="${enemyPlayerId}" />

						<c:param name="enemyMonsterBoxId" value="${enemyMonsterBoxId}" />

					</c:url>

					<a class="page-btn" href="<c:out value='${nextPageUrl}' />"> 次へ
					</a>

				</c:if>

			</div>

		</c:if>

	</div>

</body>

</html>
