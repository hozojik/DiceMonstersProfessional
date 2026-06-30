<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="monsterListCssUrl" value="/css/monsterList.css" />
<c:url var="outMonsterImageUrl"
	value="/images/monster/${outMonster.monsterId}.png" />
<c:url var="inMonsterImageUrl"
	value="/images/monster/${inMonster.monsterId}.png" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>交換確認</title>

<link rel="stylesheet" href="<c:out value='${monsterListCssUrl}' />">
</head>

<body>

	<h1>交換確認</h1>

	<form action="TradeDetailServlet" method="post">

		<input type="hidden" name="tradeCsrfToken"
			value="<c:out value='${tradeCsrfToken}' />"> <input
			type="hidden" name="monsterTradeId"
			value="<c:out value='${monsterTrade.monsterTradeId}' />">

		<div class="trade-confirm-card">

			<div class="trade-monsters">

				<!-- 受け取るモンスター -->

				<div class="monster-card trade-target">

					<img src="<c:out value='${outMonsterImageUrl}' />"
						alt="<c:out value='${outMonster.monsterName}' />">

					<div class="monster-name">
						<c:out value="${outMonster.monsterName}" />
					</div>

					<div class="monster-rank">
						★
						<c:out value="${outMonster.rank}" />
					</div>

					<div class="status">

						<p>
							属性：
							<c:out value="${outMonster.element}" />
						</p>

						<p>
							Lv：
							<c:out value="${outMonster.level}" />
						</p>

						<p>
							HP：
							<c:out value="${outMonster.displayHp}" />
						</p>

						<p>
							攻撃力：
							<c:out value="${outMonster.displayAt}" />
						</p>

						<p>
							装備：

							<c:choose>

								<c:when test="${not empty outMonster.equipment_name}">
									<c:out value="${outMonster.equipment_name}" />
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

					<img src="<c:out value='${inMonsterImageUrl}' />"
						alt="<c:out value='${inMonster.monsterName}' />">

					<div class="monster-name">
						<c:out value="${inMonster.monsterName}" />
					</div>

					<div class="monster-rank">
						★
						<c:out value="${inMonster.rank}" />
					</div>

					<div class="status">

						<p>
							属性：
							<c:out value="${inMonster.element}" />
						</p>

						<p>Lv：指定なし</p>

						<p>
							HP：
							<c:out value="${inMonster.baseHp}" />
						</p>

						<p>
							攻撃力：
							<c:out value="${inMonster.baseAt}" />
						</p>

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

							<c:url var="candidateMonsterImageUrl"
								value="/images/monster/${monster.monsterId}.png" />

							<div class="monster-card">

								<img src="<c:out value='${candidateMonsterImageUrl}' />"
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
									</p>

									<p>
										HP：
										<c:out value="${monster.maxHp}" />
									</p>

									<p>
										攻撃力：
										<c:out value="${monster.attack}" />
									</p>

									<p>
										装備：

										<c:choose>

											<c:when test="${not empty monster.equipment_name}">
												<c:out value="${monster.equipment_name}" />
											</c:when>

											<c:otherwise>
												なし
											</c:otherwise>

										</c:choose>
									</p>

								</div>

								<label> <input type="radio" name="myMonsterBoxId"
									value="<c:out value='${monster.monsterBoxId}' />" required>
									このモンスターを交換に出す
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
