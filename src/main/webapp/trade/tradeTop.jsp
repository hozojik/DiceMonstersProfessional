<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>トレード一覧</title>

<link rel="stylesheet" href="<c:url value='/css/monsterList.css' />">

</head>

<body>

	<h1>トレード一覧</h1>

	<c:if test="${not empty error}">

		<div
			style="max-width: 1000px; margin: 20px auto; padding: 15px; background: #ffdddd; border: 2px solid #ff6666; border-radius: 10px; color: #cc0000; font-weight: bold; text-align: center;">

			${error}</div>

		<c:remove var="error" scope="session" />

	</c:if>

	<div class="trade-menu">

		<a href="TradeCreateServlet"> トレード作成 </a> <a href="MyTradeServlet">
			自分の出品一覧 </a>

	</div>

	<div class="trade-list">

		<c:forEach var="trade" items="${monsterTradeList}">

			<div class="trade-card">

				<div class="trade-player">出品者：${trade.createPlayerName}</div>

				<div class="trade-monsters">

					<div class="trade-receive">

						<div class="trade-title">あなたが受け取るモンスター</div>

						<div class="trade-monster-name">${trade.outMonsterName}</div>

						<div>Lv.?</div>

						<div>★${trade.outMonsterRank}</div>

						<div>属性：${trade.outElement}</div>

					</div>

					<div class="trade-arrow">⇄</div>

					<div class="trade-give">

						<div class="trade-title">あなたが渡すモンスター</div>

						<div class="trade-monster-name">${trade.inMonsterName}</div>

						<div>Lv.${trade.inMonsterLevel}</div>

						<div>★${trade.inMonsterRank}</div>

						<div>属性：${trade.inElement}</div>

					</div>

				</div>

				<div class="trade-detail">

					<form action="TradeDetailServlet" method="get">

						<input type="hidden" name="monsterTradeId"
							value="${trade.monsterTradeId}"> <input type="submit"
							value="交換内容を見る">

					</form>

				</div>

			</div>

		</c:forEach>

	</div>

	<div class="page-area">

		<a href="TopServlet"> トップへ戻る </a>

	</div>

</body>
</html>