<%@ page language="java"
	contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
	uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>ガチャ結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaResult.css">

</head>

<body>

	<h1>ガチャ結果</h1>

	<c:choose>

		<c:when test="${not empty monster}">

			<c:if test="${monster.rank == 3}">

				<div class="rare-message">

					★3モンスター獲得！

				</div>

			</c:if>

			<div class="result-box">

				<div class="monster-image-area">

					<img
						src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
						alt="${monster.monsterName}">

				</div>

				<div class="result-name">

					<c:out value="${monster.monsterName}" />

				</div>

				<div class="status-grid">

					<div class="status-row">

						<span class="status-label">

							性別

						</span>

						<span>

							<c:choose>

    <c:when test="${gender eq 'M'}">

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

						</span>

					</div>

					<div class="status-row">

						<span class="status-label">

							レア度

						</span>

						<span>

							★${monster.rank}

						</span>

					</div>

					<div class="status-row">

						<span class="status-label">

							HP

						</span>

						<span>

							${monster.baseHp}

						</span>

					</div>

					<div class="status-row">

						<span class="status-label">

							攻撃力

						</span>

						<span>

							${monster.baseAt}

						</span>

					</div>

				</div>

			</div>

		</c:when>

		<c:otherwise>

			<div class="result-box">

				<p>

					モンスター情報を取得できませんでした。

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