<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>装備10連ガチャ結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaResult.css">

</head>

<body>

	<h1>装備10連ガチャ結果</h1>

	<c:if test="${hasUltraRare}">
		<div class="rare-message">★5装備獲得！</div>
	</c:if>

	<c:choose>

		<c:when test="${not empty equipmentList}">

			<div class="result-grid">

				<c:forEach var="equipment"
					items="${equipmentList}"
					varStatus="status">

					<div class="monster-card-result">

						<div class="card-rank">

							<c:choose>

								<c:when test="${equipment.rarity == 5}">
									<span class="card-rank-star3">★5</span>
								</c:when>

								<c:otherwise>
									★${equipment.rarity}
								</c:otherwise>

							</c:choose>

						</div>

						<div class="card-name">
							${equipment.equipmentName}
						</div>

						<div class="equipment-card-image-box">

							<img class="equipment-card-image"
								src="${pageContext.request.contextPath}/images/equipment/0${equipment.equipmentID}.png"
								alt="${equipment.equipmentName}"
								onerror="this.src='${pageContext.request.contextPath}/images/equipment/noimage.png'">

						</div>

						<div>
							HP +${equipment.addHp}
						</div>

						<div>
							攻撃 +${equipment.addAt}
						</div>

						<div style="margin-top: 10px;">
							${equipment.equipmentEffect}
						</div>

						<c:if test="${status.last}">
							<div class="guarantee-slot">
								★3以上確定枠
							</div>
						</c:if>

					</div>

				</c:forEach>

			</div>

		</c:when>

		<c:otherwise>

			<div class="result-box">
				<p>装備を取得できませんでした。</p>
			</div>

		</c:otherwise>

	</c:choose>

	<div class="gacha-links">

		<a href="EquipmentGachaServlet">もう一度引く</a>
		<a href="TopServlet">TOPへ戻る</a>

	</div>

</body>

</html>