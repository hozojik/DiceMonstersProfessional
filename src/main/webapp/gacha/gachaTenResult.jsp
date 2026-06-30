<%@ page language="java"
	contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
	uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>10連ガチャ結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaResult.css">

</head>

<body>

	<c:set var="hasRare" value="false" />

	<c:forEach var="monster"
		items="${monsterList}">

		<c:if test="${monster.rank == 3}">
			<c:set var="hasRare"
				value="true" />
		</c:if>

	</c:forEach>

	<h1>10連ガチャ結果</h1>

	<c:if test="${hasRare}">
		<div class="rare-message">
			★3モンスター獲得！
		</div>
	</c:if>

	<c:choose>

		<c:when test="${not empty monsterList}">

			<div class="result-grid">

				<c:forEach var="monster"
					items="${monsterList}"
					varStatus="status">

					<c:set var="gender"
						value="${genderList[status.index]}" />

					<div class="monster-card-result">

						<c:choose>

							<c:when test="${monster.rank == 3}">

								<div class="card-rank-star3">
									★3
								</div>

							</c:when>

							<c:otherwise>

								<div class="card-rank">

									★${monster.rank}

								</div>

							</c:otherwise>

						</c:choose>

						<img
							src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
							alt="${monster.monsterName}">

						<div class="card-name">

							<c:out value="${monster.monsterName}" />

						</div>

						<div class="card-gender">

							<c:choose>

    <c:when test="${gender.toString() eq 'M'}">

        <span class="gender-male">
            ♂ オス
        </span>

    </c:when>

    <c:otherwise>

        <span class="gender-female">
            ♀ メス
        </span>

    </c:otherwise>

</c:choose>

						</div>

						<c:if test="${status.index == 9}">

							<div class="guarantee-slot">

								★2以上確定枠

							</div>

						</c:if>

					</div>

				</c:forEach>

			</div>

		</c:when>

		<c:otherwise>

			<div class="result-box">

				<p>
					ガチャ結果を取得できませんでした。
				</p>

			</div>

		</c:otherwise>

	</c:choose>

	<div class="gacha-links">

		<a href="GachaServlet">

			もう一度ガチャを引く

		</a>

		<a href="TopServlet">

			TOPへ戻る

		</a>

	</div>

</body>

</html>