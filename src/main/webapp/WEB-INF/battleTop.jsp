<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>バトルモンスター選択</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">
</head>
<body>

	<c:if test="${not empty errorMessage}">
		<div class="error-message"><c:out value="${errorMessage}"/></div>
	</c:if>

	<h1>バトルモンスター選択</h1>

	<div class="menu">
		<a href="${pageContext.request.contextPath}/TopServlet">トップへ戻る</a>
	</div>

	<div class="search-area">
		<form action="${pageContext.request.contextPath}/BattleTopServlet"
			method="get">

			<input type="text"
				name="keyword"
				value="${keyword}"
				placeholder="モンスター名で検索">

			<select name="element">
				<option value="" ${empty element ? 'selected':''}>全属性</option>
				<option value="1" ${element == 1 ? 'selected' : ''}>無属性</option>
				<option value="2" ${element == 2 ? 'selected' : ''}>火</option>
				<option value="3" ${element == 3 ? 'selected' : ''}>水</option>
				<option value="4" ${element == 4 ? 'selected' : ''}>木</option>
			</select>

			<select name="rank">
				<option value="" ${empty rank ? 'selected' : ''}>全ランク</option>
				<option value="1" ${rank == 1 ? 'selected' : ''}>★1</option>
				<option value="2" ${rank == 2 ? 'selected' : ''}>★2</option>
				<option value="3" ${rank == 3 ? 'selected' : ''}>★3</option>
				<option value="4" ${rank == 4 ? 'selected' : ''}>★4</option>
				<option value="5" ${rank == 5 ? 'selected' : ''}>★5</option>
			</select>

			<select name="sort">
				<option value="levelDesc" ${sort == 'levelDesc' ? 'selected' : ''}>レベル高い順</option>
				<option value="levelAsc" ${sort == 'levelAsc' ? 'selected' : ''}>レベル低い順</option>
				<option value="rankDesc" ${sort == 'rankDesc' ? 'selected' : ''}>ランク高い順</option>
				<option value="rankAsc" ${sort == 'rankAsc' ? 'selected' : ''}>ランク低い順</option>
			</select>

			<button type="submit">絞り込み</button>
		</form>
	</div>

	<c:choose>
		<c:when test="${empty monsterList}">
			<div class="message">表示できるモンスターがいません</div>
		</c:when>

		<c:otherwise>
			<div class="monster-container">
				<c:forEach var="monster" items="${monsterList}">
					<div class="monster-card">
						<img
							src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
							alt="${monster.monsterName}">

						<div class="monster-name"><c:out value="${monster.monsterName}"/></div>
						<div class="monster-rank">★<c:out value="${monster.rank}"/></div>

						<div class="status">
							<p>属性：<c:out value="${monster.element}"/></p>
							<p>レベル：<c:out value="${monster.level}"/></p>
							<p>HP：<c:out value="${monster.displayHp}"/></p>
							<p>AT：<c:out value="${monster.displayAt}"/></p>

							<c:if test="${not empty monster.equipment_name}">
								<p>装備：<c:out value="${monster.equipment_name}"/></p>
								<p>効果：<c:out value="${monster.equipment_effect}"/></p>
								<p>HP補正：+<c:out value="${monster.addHp}"/></p>
								<p>AT補正：+<c:out value="${monster.addAt}"/></p>
							</c:if>
						</div>

						<form
							action="${pageContext.request.contextPath}/BattleConfirmServlet"
							method="post">
							<input type="hidden"
								name="monsterBoxId"
								value="${monster.monsterBoxId}">
							<button type="submit">このモンスターで戦う</button>
						</form>
					</div>
				</c:forEach>
			</div>
		</c:otherwise>
	</c:choose>

	<c:if test="${totalPage > 1}">
		<div class="page-area">

			<c:if test="${currentPage > 1}">
				<a
					href="${pageContext.request.contextPath}/BattleTopServlet?page=${currentPage - 1}&element=${element}&rank=${rank}&sort=${sort}&keyword=${keyword}">前へ</a>
			</c:if>

			<c:forEach var="i" begin="1" end="${totalPage}">
				<c:choose>
					<c:when test="${i == currentPage}">
						<span><c:out value="${i}"/></span>
					</c:when>

					<c:otherwise>
						<a
							href="${pageContext.request.contextPath}/BattleTopServlet?page=${i}&element=${element}&rank=${rank}&sort=${sort}&keyword=${keyword}">${i}</a>
					</c:otherwise>
				</c:choose>
			</c:forEach>

			<c:if test="${currentPage < totalPage}">
				<a
					href="${pageContext.request.contextPath}/BattleTopServlet?page=${currentPage + 1}&element=${element}&rank=${rank}&sort=${sort}&keyword=${keyword}">次へ</a>
			</c:if>

		</div>
	</c:if>

</body>
</html>