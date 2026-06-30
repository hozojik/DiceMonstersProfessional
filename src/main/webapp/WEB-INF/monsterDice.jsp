<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="diceCssUrl" value="/css/dice.css" />
<c:url var="monsterDiceEditServletUrl" value="/MonsterDiceEditServlet" />
<c:url var="monsterListServletUrl" value="/MonsterListServlet" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>ダイス構成</title>

<link rel="stylesheet" href="<c:out value='${diceCssUrl}' />">
</head>

<body>

	<div class="container">

		<c:choose>

			<c:when test="${empty monster}">
				<h2>モンスター情報を取得できませんでした</h2>
			</c:when>

			<c:otherwise>

				<c:url var="monsterImageUrl"
					value="/images/monster/${monster.monsterId}.png" />

				<c:url var="monsterDetailUrl" value="/MonsterDetailServlet">
					<c:param name="monsterBoxId" value="${monster.monsterBoxId}" />
				</c:url>

				<div class="monster-header">

					<img class="monster-image"
						src="<c:out value='${monsterImageUrl}' />"
						alt="<c:out value='${monster.monsterName}' />">

					<div class="monster-status-card">

						<h1>
							<c:out value="${monster.monsterName}" />
						</h1>

						<div class="status-grid">

							<div>
								ランク：★
								<c:out value="${monster.rank}" />
							</div>

							<div>
								属性：
								<c:out value="${monster.element}" />
							</div>

							<div>
								レベル：
								<c:out value="${monster.level}" />
							</div>

							<div>
								HP：
								<c:out value="${monster.displayHp}" />
							</div>

							<div>
								AT：
								<c:out value="${monster.displayAt}" />
							</div>

						</div>

						<c:if test="${not empty monster.equipment_name}">

							<div class="equipment-box">
								装備：
								<c:out value="${monster.equipment_name}" />
								<br> 効果：
								<c:out value="${monster.equipment_effect}" />
							</div>

						</c:if>

					</div>

				</div>

				<h2 class="dice-title">現在のダイス構成 （ダイスクリックで技変更！）</h2>

				<div class="dice-area">

					<c:forEach var="diceAct" items="${actList}">

						<c:set var="diceFaceClass"
							value="dice-face face${diceAct.dicePosition}" />

						<form action="${monsterDiceEditServletUrl}" method="get">

							<input type="hidden" name="monsterBoxId"
								value="<c:out value='${monster.monsterBoxId}' />"> <input
								type="hidden" name="dicePosition"
								value="<c:out value='${diceAct.dicePosition}' />">

							<button type="submit" class="dice-card">

								<div class="<c:out value='${diceFaceClass}' />">

									<div class="act-overlay">

										<div class="act-name">
											<c:out value="${diceAct.actName}" />
										</div>

									</div>

								</div>

							</button>

						</form>

					</c:forEach>

				</div>

				<div class="button-area">

					<a href="<c:out value='${monsterDetailUrl}' />"> モンスター詳細 </a> <a
						href="<c:out value='${monsterListServletUrl}' />"> モンスター一覧 </a>

				</div>

			</c:otherwise>

		</c:choose>

	</div>

</body>

</html>
