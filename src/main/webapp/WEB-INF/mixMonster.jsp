<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>モンスター配合</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>
<body>

	<h1>ダイモン配合</h1>

	<c:if test="${not empty errorMessage}">
		<div class="error-message">${errorMessage}</div>
	</c:if>

	<div class="menu">
		<a href="${pageContext.request.contextPath}/TopServlet"> TOPへ戻る </a>
	</div>

	<div class="menu-right">

		<a href="${pageContext.request.contextPath}/MixRecipeServlet">

			配合レシピ </a>

	</div>

	<div class="mix-selected">

		<div class="mix-monster">

			<div class="mix-monster-name">
				<c:choose>
					<c:when test="${not empty mix1}">
				${mix1.monsterName}
			</c:when>
					<c:otherwise>
						<span class="mix-empty"> 素材①未選択 </span>
					</c:otherwise>
				</c:choose>
			</div>

			<form
				action="${pageContext.request.contextPath}/SetMixMonsterServlet"
				method="post">

				<input type="hidden" name="monsterBoxId" value="0"> <input
					type="hidden" name="slot" value="-1"> <input type="hidden"
					name="monsterName" value="${param.monsterName}"> <input
					type="hidden" name="sort" value="${param.sort}"> <input
					type="hidden" name="element" value="${param.element}"> <input
					type="hidden" name="rank" value="${param.rank}"> <input
					type="hidden" name="gender" value="${param.gender}">

				<button type="submit">解除</button>

			</form>

		</div>

		<div class="mix-arrow">＋</div>

		<div class="mix-monster">

			<div class="mix-monster-name">
				<c:choose>
					<c:when test="${not empty mix2}">
				${mix2.monsterName}
			</c:when>
					<c:otherwise>
						<span class="mix-empty"> 素材②未選択 </span>
					</c:otherwise>
				</c:choose>
			</div>

			<form
				action="${pageContext.request.contextPath}/SetMixMonsterServlet"
				method="post">

				<input type="hidden" name="monsterBoxId" value="0"> <input
					type="hidden" name="slot" value="-2"> <input type="hidden"
					name="monsterName" value="${param.monsterName}"> <input
					type="hidden" name="sort" value="${param.sort}"> <input
					type="hidden" name="element" value="${param.element}"> <input
					type="hidden" name="rank" value="${param.rank}"> <input
					type="hidden" name="gender" value="${param.gender}">

				<button type="submit">解除</button>

			</form>

		</div>

		<c:if test="${not empty mix1 and not empty mix2}">

			<div class="mix-arrow">→</div>

			<form action="${pageContext.request.contextPath}/MixConfirmServlet"
				method="post">

				<input type="hidden" name="monster1" value="${mixMonster1}">

				<input type="hidden" name="monster2" value="${mixMonster2}">

				<button type="submit" class="mix-confirm-btn">配合確認</button>

			</form>

		</c:if>

	</div>



	<c:set var="searchAction" value="MixMonsterServlet" />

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
									<p>次Lvまで： ${(monster.maxExp - monster.exp) < 0 ? 0 : (monster.maxExp - monster.exp)}
									</p>
								</c:otherwise>

							</c:choose>

						</div>

						<form
							action="${pageContext.request.contextPath}/SetMixMonsterServlet"
							method="post">

							<input type="hidden" name="monsterBoxId"
								value="${monster.monsterBoxId}"> <input type="hidden"
								name="slot" value="1"> <input type="hidden"
								name="monsterName" value="${param.monsterName}"> <input
								type="hidden" name="sort" value="${param.sort}"> <input
								type="hidden" name="element" value="${param.element}"> <input
								type="hidden" name="rank" value="${param.rank}"> <input
								type="hidden" name="gender" value="${param.gender}">

							<button type="submit">素材①に設定</button>

						</form>

						<form
							action="${pageContext.request.contextPath}/SetMixMonsterServlet"
							method="post">

							<input type="hidden" name="monsterBoxId"
								value="${monster.monsterBoxId}"> <input type="hidden"
								name="slot" value="2"> <input type="hidden"
								name="monsterName" value="${param.monsterName}"> <input
								type="hidden" name="sort" value="${param.sort}"> <input
								type="hidden" name="element" value="${param.element}"> <input
								type="hidden" name="rank" value="${param.rank}"> <input
								type="hidden" name="gender" value="${param.gender}">

							<button type="submit">素材②に設定</button>

						</form>

					</div>

				</c:forEach>

			</div>

		</c:otherwise>

	</c:choose>

	<jsp:include page="/WEB-INF/common/pagination.jsp">

		<jsp:param name="pageUrl"
			value="${pageContext.request.contextPath}/MixMonsterServlet?monsterName=${param.monsterName}&sort=${param.sort}&element=${param.element}&rank=${param.rank}&gender=${param.gender}" />

	</jsp:include>

</body>
</html>

</body>
</html>
