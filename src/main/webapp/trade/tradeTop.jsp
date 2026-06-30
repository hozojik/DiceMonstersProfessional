<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="monsterListCssUrl" value="/css/monsterList.css" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>トレード一覧</title>
<link rel="stylesheet" href="<c:out value='${monsterListCssUrl}' />">
</head>

<body>

	<h1>トレード一覧</h1>

	<c:if test="${not empty error}">
		<div
			style="max-width: 1000px; margin: 20px auto; padding: 15px; background: #ffdddd; border: 2px solid #ff6666; border-radius: 10px; color: #cc0000; font-weight: bold; text-align: center;">
			<c:out value="${error}" />
		</div>
	</c:if>

	<div class="trade-menu">
		<a href="TradeCreateServlet"> トレード作成 </a> <a href="MyTradeServlet">
			自分の出品一覧 </a>
	</div>

	<div class="trade-list">

		<c:forEach var="monsterTrade" items="${monsterTradeList}">

			<div class="trade-card">

				<div class="trade-player">
					出品者：
					<c:out value="${monsterTrade.createPlayerName}" />
				</div>

				<div class="trade-monsters">

					<div class="trade-receive">

						<div class="trade-title">あなたが受け取るモンスター</div>

						<div class="trade-monster-name">
							<c:out value="${monsterTrade.outMonsterName}" />
						</div>

						<div>Lv.?</div>

						<div>
							★
							<c:out value="${monsterTrade.outMonsterRank}" />
						</div>

						<div>
							属性：
							<c:out value="${monsterTrade.outElement}" />
						</div>

					</div>

					<div class="trade-arrow">⇄</div>

					<div class="trade-give">

						<div class="trade-title">あなたが渡すモンスター</div>

						<div class="trade-monster-name">
							<c:out value="${monsterTrade.inMonsterName}" />
						</div>

						<div>
							Lv.
							<c:out value="${monsterTrade.inMonsterLevel}" />
						</div>

						<div>
							★
							<c:out value="${monsterTrade.inMonsterRank}" />
						</div>

						<div>
							属性：
							<c:out value="${monsterTrade.inElement}" />
						</div>

					</div>

				</div>

				<div class="trade-detail">

					<form action="TradeDetailServlet" method="get">

						<input type="hidden" name="monsterTradeId"
							value="<c:out value='${monsterTrade.monsterTradeId}' />">

						<input type="submit" value="交換内容を見る">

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
