<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="monsterListCssUrl" value="/css/monsterList.css" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>自分の出品一覧</title>
<link rel="stylesheet" href="<c:out value='${monsterListCssUrl}' />">
</head>

<body>

	<h1>自分の出品一覧</h1>

	<c:choose>

		<c:when test="${empty myTradeList}">
			<p class="message">出品中のトレードはありません</p>
		</c:when>

		<c:otherwise>

			<div class="trade-list">

				<c:forEach var="myTrade" items="${myTradeList}">

					<div class="trade-card">

						<div class="trade-monsters">

							<div class="trade-give">

								<div class="trade-title">出品モンスター</div>

								<div class="trade-monster-name">
									<c:out value="${myTrade.outMonsterName}" />
								</div>

								<div>
									★
									<c:out value="${myTrade.outMonsterRank}" />
								</div>

								<div>
									属性：
									<c:out value="${myTrade.outElement}" />
								</div>

								<div>
									Lv.
									<c:out value="${myTrade.outMonsterLevel}" />
								</div>

							</div>

							<div class="trade-arrow">⇄</div>

							<div class="trade-receive">

								<div class="trade-title">希望モンスター</div>

								<div class="trade-monster-name">
									<c:out value="${myTrade.inMonsterName}" />
								</div>

								<div>
									★
									<c:out value="${myTrade.inMonsterRank}" />
								</div>

								<div>
									属性：
									<c:out value="${myTrade.inElement}" />
								</div>

								<div>Lv.？</div>

							</div>

						</div>

						<div class="mytrade-delete">

							<form action="TradeDeleteServlet" method="post">

								<input type="hidden" name="tradeCsrfToken"
									value="<c:out value='${tradeCsrfToken}' />"> <input
									type="hidden" name="monsterTradeId"
									value="<c:out value='${myTrade.monsterTradeId}' />"> <input
									type="submit" value="出品を取り消す">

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
