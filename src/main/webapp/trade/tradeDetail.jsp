<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>交換確認</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>

<body>

	<h1>交換確認</h1>

	<form action="TradeDetailServlet" method="post">

		<input type="hidden" name="monsterTradeId"
			value="${monsterTrade.monsterTradeId}">

		<div class="trade-confirm-card">

			<div class="trade-monsters">

				<!-- 受け取るモンスター -->

				<div class="monster-card trade-target">

					<img
						src="${pageContext.request.contextPath}/images/monster/${outMonster.monsterId}.png"
						alt="${outMonster.monsterName}">

					<div class="monster-name">${outMonster.monsterName}</div>

					<div class="monster-rank">★${outMonster.rank}</div>

					<div class="status">

						<p>属性： ${outMonster.element}</p>

						<p>Lv： ${outMonster.level}</p>

						<p>HP： ${outMonster.displayHp}</p>

						<p>攻撃力： ${outMonster.displayAt}</p>

						<p>

							装備：

							<c:choose>

								<c:when test="${not empty outMonster.equipment_name}">

								${outMonster.equipment_name}

							</c:when>

								<c:otherwise>

								なし

							</c:otherwise>

							</c:choose>

						</p>

					</div>

				</div>

				<div class="trade-arrow">⇄</div>

				<!-- 求められているモンスター -->

				<div class="monster-card trade-request">

					<img
						src="${pageContext.request.contextPath}/images/monster/${inMonster.monsterId}.png"
						alt="${inMonster.monsterName}">

					<div class="monster-name">${inMonster.monsterName}</div>

					<div class="monster-rank">★${inMonster.rank}</div>

					<div class="status">

						<p>属性： ${inMonster.element}</p>

						<p>Lv：指定なし</p>

						<p>HP： ${inMonster.baseHp}</p>

						<p>攻撃力： ${inMonster.baseAt}</p>

						<p>装備：指定なし</p>

					</div>

				</div>

			</div>

			<hr>

			<h2>交換に出すモンスターを選択</h2>

			<c:choose>

				<c:when test="${empty candidateMonsterList}">

					<p>交換条件を満たすモンスターを所持していません</p>

				</c:when>

				<c:otherwise>

					<div class="monster-container">

						<c:forEach var="monster" items="${candidateMonsterList}">

							<div class="monster-card">

								<img
									src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
									alt="${monster.monsterName}">

								<div class="monster-name">${monster.monsterName}</div>

								<div class="monster-rank">★${monster.rank}</div>

								<div class="status">

									<p>属性： ${monster.element}</p>

									<p>性別： ${monster.genderMark}</p>

									<p>Lv： ${monster.level}</p>

									<p>HP： ${monster.maxHp}</p>

									<p>攻撃力： ${monster.attack}</p>

									<p>

										装備：

										<c:choose>

											<c:when test="${not empty monster.equipment_name}">

											${monster.equipment_name}

										</c:when>

											<c:otherwise>

											なし

										</c:otherwise>

										</c:choose>

									</p>

								</div>

								<label> <input type="radio" name="myMonsterBoxId"
									value="${monster.monsterBoxId}" required> このモンスターを交換に出す

								</label>

							</div>

						</c:forEach>

					</div>

				</c:otherwise>

			</c:choose>

			<div class="trade-confirm-buttons">

				<input type="submit" name="button" value="戻る" class="trade-back-btn">

				<input type="submit" name="button" value="実行"
					class="trade-execute-btn">

			</div>

		</div>

	</form>

</body>

</html>
