<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/inventory.css">

<meta charset="UTF-8">

<title>装備選択</title>

</head>

<body>

	<h1 class="page-title">装備選択</h1>

	<div class="inventory-box">

		<form action="EquipmentSelectServlet" method="get" class="filter-area">

			<input type="hidden" name="monsterBoxId" value="${monsterBoxId}">

			<select name="sort">

				<option value="">レア度順</option>

				<option value="atk">攻撃力順</option>

				<option value="hp">HP順</option>

			</select>

			<input type="submit" value="並び替え" class="game-btn">

		</form>

	</div>

	<div class="inventory-box">

		<table class="game-table">

			<tr>

				<th>画像</th>
				<th>装備名</th>
				<th>レア度</th>
				<th>HP補正</th>
				<th>AT補正</th>
				<th>効果</th>
				<th>装備</th>

			</tr>

			<c:forEach items="${equipmentList}" var="equipment">

				<tr>

					<td class="equipment-image-cell">

						<img
							class="equipment-list-image"
							src="${pageContext.request.contextPath}/images/equipment/0${equipment.equipmentID}.png"
							alt="${equipment.equipmentName}"
							style="width: 50px; height: 50px; object-fit: contain;"
							onerror="this.src='${pageContext.request.contextPath}/images/equipment/noimage.png'">

					</td>

					<td>

						<c:choose>

							<c:when test="${equipment.rarity == 1}">
								<span class="n">${equipment.equipmentName}</span>
							</c:when>

							<c:when test="${equipment.rarity == 2}">
								<span class="r">${equipment.equipmentName}</span>
							</c:when>

							<c:when test="${equipment.rarity == 3}">
								<span class="sr">${equipment.equipmentName}</span>
							</c:when>

							<c:when test="${equipment.rarity == 4}">
								<span class="ssr">${equipment.equipmentName}</span>
							</c:when>

							<c:otherwise>
								<span class="ur">${equipment.equipmentName}</span>
							</c:otherwise>

						</c:choose>

					</td>

					<td>

						<c:choose>

							<c:when test="${equipment.rarity == 1}">
								<span class="n">N</span>
							</c:when>

							<c:when test="${equipment.rarity == 2}">
								<span class="r">R</span>
							</c:when>

							<c:when test="${equipment.rarity == 3}">
								<span class="sr">SR</span>
							</c:when>

							<c:when test="${equipment.rarity == 4}">
								<span class="ssr">SSR</span>
							</c:when>

							<c:otherwise>
								<span class="ur">UR</span>
							</c:otherwise>

						</c:choose>

					</td>

					<td>
						+${equipment.addHp}
					</td>

					<td>
						+${equipment.addAt}
					</td>

					<td class="equipment-effect">
						${equipment.equipmentEffect}
					</td>

					<td>

						<form action="EquipServlet" method="post">

							<input type="hidden"
								name="monsterBoxId"
								value="${monsterBoxId}">

							<input type="hidden"
								name="equipmentboxID"
								value="${equipment.equipmentboxID}">

							<input type="submit"
								value="装備"
								class="game-btn">

						</form>

					</td>

				</tr>

			</c:forEach>

		</table>

	</div>

	<div class="bottom-menu">

		<a href="MonsterDetailServlet?monsterBoxId=${monsterBoxId}"
			class="game-link">

			モンスター詳細へ戻る

		</a>

		<a href="MonsterListServlet"
			class="game-link">

			モンスター一覧へ戻る

		</a>

	</div>

</body>

</html>