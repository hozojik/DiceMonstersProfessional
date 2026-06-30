<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>装備ガチャ結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaResult.css">

</head>

<body>

	<h1>装備ガチャ結果</h1>

	<c:choose>

		<c:when test="${not empty equipment}">

			<div class="result-box">

				<c:if test="${equipment.rarity >= 4}">

					<div class="rare-message">
						★${equipment.rarity} 装備獲得！
					</div>

				</c:if>

				<div class="result-name">
					${equipment.equipmentName}
				</div>

				<div class="equipment-image-box">

					<img class="equipment-image"
						src="${pageContext.request.contextPath}/images/equipment/0${equipment.equipmentID}.png"
						alt="${equipment.equipmentName}"
						onerror="this.src='${pageContext.request.contextPath}/images/equipment/noimage.png'">

				</div>

				<div class="status-grid">

					<div class="status-row">
						<span class="status-label">レア度</span>
						<span>★${equipment.rarity}</span>
					</div>

					<div class="status-row">
						<span class="status-label">HP補正</span>
						<span>+${equipment.addHp}</span>
					</div>

					<div class="status-row">
						<span class="status-label">攻撃補正</span>
						<span>+${equipment.addAt}</span>
					</div>

					<div class="status-row">
						<span class="status-label">効果</span>
						<span>${equipment.equipmentEffect}</span>
					</div>

				</div>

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