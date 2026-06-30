<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:set var="contextPath" value="${pageContext.request.contextPath}" />
<c:set var="setMixMonsterAction"
	value="${contextPath}/SetMixMonsterServlet" />
<c:set var="mixConfirmAction" value="${contextPath}/MixConfirmServlet" />
<c:set var="maximumLevel" value="100" />
<c:set var="searchAction" value="MixMonsterServlet" />

<c:url var="paginationPageUrl" value="/MixMonsterServlet">
	<c:param name="monsterName" value="${param.monsterName}" />
	<c:param name="sort" value="${param.sort}" />
	<c:param name="element" value="${param.element}" />
	<c:param name="rank" value="${param.rank}" />
	<c:param name="gender" value="${param.gender}" />
</c:url>

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>モンスター配合</title>

<link rel="stylesheet" href="${contextPath}/css/monsterList.css">
</head>

<body>

	<h1>ダイモン配合</h1>

	<c:if test="${not empty errorMessage}">
		<div class="error-message">
			<c:out value="${errorMessage}" />
		</div>
	</c:if>

	<div class="menu-bar">

		<div class="menu-left">
			<a href="${contextPath}/TopServlet">TOPへ戻る</a>
		</div>

		<div class="menu-right">
			<a href="${contextPath}/MonsterBookServlet">図鑑へ</a>
		</div>

	</div>

	<div class="mix-selected">

		<c:forEach var="slotNumber" begin="1" end="2">

			<c:choose>

				<c:when test="${slotNumber == 1}">
					<c:set var="selectedMonster" value="${mix1}" />
					<c:set var="emptyMessage" value="素材①未選択" />
					<c:set var="clearSlotNumber" value="-1" />
				</c:when>

				<c:otherwise>
					<c:set var="selectedMonster" value="${mix2}" />
					<c:set var="emptyMessage" value="素材②未選択" />
					<c:set var="clearSlotNumber" value="-2" />
				</c:otherwise>

			</c:choose>

			<div class="mix-monster">

				<div class="mix-monster-name">

					<c:choose>

						<c:when test="${not empty selectedMonster}">
							<c:out value="${selectedMonster.monsterName}" />
						</c:when>

						<c:otherwise>
							<span class="mix-empty"> <c:out value="${emptyMessage}" />
							</span>
						</c:otherwise>

					</c:choose>

				</div>

				<form action="${setMixMonsterAction}" method="post">

					<input type="hidden" name="monsterBoxId" value="0"> <input
						type="hidden" name="slot"
						value="<c:out value='${clearSlotNumber}' />"> <input
						type="hidden" name="monsterName"
						value="<c:out value='${param.monsterName}' />"> <input
						type="hidden" name="sort" value="<c:out value='${param.sort}' />">

					<input type="hidden" name="element"
						value="<c:out value='${param.element}' />"> <input
						type="hidden" name="rank" value="<c:out value='${param.rank}' />">

					<input type="hidden" name="gender"
						value="<c:out value='${param.gender}' />">

					<button type="submit">解除</button>

				</form>

			</div>

			<c:if test="${slotNumber == 1}">
				<div class="mix-arrow">＋</div>
			</c:if>

		</c:forEach>

		<c:if test="${not empty mix1 and not empty mix2}">

			<div class="mix-arrow">→</div>

			<form action="${mixConfirmAction}" method="post">

				<input type="hidden" name="monster1"
					value="<c:out value='${mixMonster1}' />"> <input
					type="hidden" name="monster2"
					value="<c:out value='${mixMonster2}' />">

				<button type="submit" class="mix-confirm-btn">配合確認</button>

			</form>

		</c:if>

	</div>

	<%@ include file="/WEB-INF/common/monsterSearch.jsp"%>

	<c:choose>

		<c:when test="${empty monsterList}">

			<c:choose>

				<c:when test="${totalOwnedMonsterCount == 0}">
					<p class="message">所持モンスターがいません</p>
				</c:when>

				<c:when test="${totalMixEligibleMonsterCount == 0}">
					<p class="message">レベル10以上のモンスターがいません</p>
				</c:when>

				<c:otherwise>
					<p class="message">条件に一致するモンスターがいません</p>
				</c:otherwise>

			</c:choose>

		</c:when>

		<c:otherwise>

			<div class="monster-container">

				<c:forEach var="monster" items="${monsterList}">

					<c:url var="monsterImageUrl"
						value="/images/monster/${monster.monsterId}.png" />

					<div class="monster-card">

						<img src="${monsterImageUrl}"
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
								性別：
								<c:out value="${monster.genderMark}" />
							</p>

							<p>
								Lv：
								<c:out value="${monster.level}" />
								/
								<c:out value="${maximumLevel}" />
							</p>

							<p>
								HP：
								<c:out value="${monster.maxHp}" />
							</p>

							<p>
								攻撃力：
								<c:out value="${monster.attack}" />
							</p>

							<c:if test="${not empty monster.equipment_name}">
								<p>
									装備：
									<c:out value="${monster.equipment_name}" />
								</p>
							</c:if>

							<c:choose>

								<c:when test="${monster.level >= maximumLevel}">
									<p>次Lvまで：MAX</p>
								</c:when>

								<c:otherwise>
									<p>
										次Lvまで：
										<c:out
											value="${(monster.maxExp - monster.exp) < 0
												? 0
												: (monster.maxExp - monster.exp)}" />
									</p>
								</c:otherwise>

							</c:choose>

						</div>

						<c:forEach var="slotNumber" begin="1" end="2">

							<form action="${setMixMonsterAction}" method="post">

								<input type="hidden" name="monsterBoxId"
									value="<c:out value='${monster.monsterBoxId}' />"> <input
									type="hidden" name="slot"
									value="<c:out value='${slotNumber}' />"> <input
									type="hidden" name="monsterName"
									value="<c:out value='${param.monsterName}' />"> <input
									type="hidden" name="sort"
									value="<c:out value='${param.sort}' />"> <input
									type="hidden" name="element"
									value="<c:out value='${param.element}' />"> <input
									type="hidden" name="rank"
									value="<c:out value='${param.rank}' />"> <input
									type="hidden" name="gender"
									value="<c:out value='${param.gender}' />">

								<button type="submit">

									<c:choose>

										<c:when test="${slotNumber == 1}">
											素材①に設定
										</c:when>

										<c:otherwise>
											素材②に設定
										</c:otherwise>

									</c:choose>

								</button>

							</form>

						</c:forEach>

					</div>

				</c:forEach>

			</div>

		</c:otherwise>

	</c:choose>

	<jsp:include page="/WEB-INF/common/pagination.jsp">
		<jsp:param name="pageUrl" value="${paginationPageUrl}" />
	</jsp:include>

</body>

</html>
