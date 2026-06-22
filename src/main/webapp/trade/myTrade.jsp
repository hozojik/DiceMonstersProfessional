<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>自分の出品一覧</title>

<link rel="stylesheet" href="<c:url value='/css/monsterList.css' />">

</head>

<body>

	<h1>自分の出品一覧</h1>

	<c:choose>

		<c:when test="${empty myTradeList}">

			<p class="message">出品中のトレードはありません</p>

		</c:when>

		<c:otherwise>

			<div class="trade-list">

				<c:forEach var="trade" items="${myTradeList}">

					<div class="trade-card">

						<div class="trade-monsters">

							<div class="trade-give">

								<div class="trade-title">出品モンスター</div>

								<div class="trade-monster-name">${trade.outMonsterName}</div>

								<div>★${trade.outMonsterRank}</div>

								<div>属性：${trade.outElement}</div>

								<div>Lv.${trade.outMonsterLevel}</div>

							</div>

							<div class="trade-arrow">⇄</div>

							<div class="trade-receive">

								<div class="trade-title">希望モンスター</div>

								<div class="trade-monster-name">${trade.inMonsterName}</div>

								<div>★${trade.inMonsterRank}</div>

								<div>属性：${trade.inElement}</div>

								<div>Lv.？</div>

							</div>

						</div>

						<div class="mytrade-delete">

							<form action="TradeDeleteServlet" method="post">

								<input type="hidden" name="monsterTradeId"
									value="${trade.monsterTradeId}"> <input type="submit"
									value="出品を取り消す">

							</form>

						</div>

					</div>

				</c:forEach>

			</div>

		</c:otherwise>

	</c:choose>

	<div class="page-area">

		<a href="TradeServlet"> トレード一覧へ戻る </a>

	</div>

</body>

</html>
