<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="monsterListCssUrl" value="/css/monsterList.css" />
<c:url var="tradeServletUrl" value="/TradeServlet" />
<c:url var="topServletUrl" value="/TopServlet" />
<c:url var="receivedMonsterImageUrl"
	value="/images/monster/${outMonster.monsterId}.png" />
<c:url var="givenMonsterImageUrl"
	value="/images/monster/${inMonster.monsterId}.png" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>トレード成立</title>
<link rel="stylesheet" href="<c:out value='${monsterListCssUrl}' />">
</head>

<body>

	<h1>トレード成立！</h1>

	<div class="common-container">

		<div class="trade-complete-area">

			<div class="monster-card trade-complete-card">

				<h3>受け取ったモンスター</h3>

				<img src="<c:out value='${receivedMonsterImageUrl}' />"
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
				</div>

			</div>

			<div class="trade-complete-arrow">⇄</div>

			<div class="monster-card trade-complete-card">

				<h3>渡したモンスター</h3>

				<img src="<c:out value='${givenMonsterImageUrl}' />"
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
				</div>

			</div>

		</div>

		<div class="trade-complete-buttons">
			<a class="page-btn" href="<c:out value='${tradeServletUrl}' />">トレード一覧へ戻る</a>
			<a class="page-btn" href="<c:out value='${topServletUrl}' />">トップへ戻る</a>
		</div>

	</div>

</body>

</html>
