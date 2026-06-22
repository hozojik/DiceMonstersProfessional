<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>マーケット一覧</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/market.css">

</head>

<body>

<h1>マーケット一覧</h1>

<div class="gold-area">
	所持金：${loginPlayer.gold} G
</div>

<div class="market-box">

<table class="market-table">

<tr>
	<th>出品者</th>
	<th>アイテム名</th>
	<th>数量</th>
	<th>価格</th>
	<th>購入</th>
</tr>

<c:forEach var="market"
items="${marketList}">

<tr>

<td>
    <c:out value="${market.playerName}" />
</td>

<td>
	<c:out value="${market.itemName}" />
</td>

<td>
	<c:out value="${market.itemAmount}" />
</td>

<td class="price">
	<c:out value="${market.price}" />
	G
</td>

<td>

<form action="MarketBuyServlet"
	  method="get">

<input type="hidden"
    name="itemTradeId"
    value="${market.itemTradeId}">

<input type="submit"
    value="購入"
    class="game-btn">

</form>

</td>

</tr>

</c:forEach>

</table>

</div>

<div class="menu-area">

<form action="MarketCreateServlet"
	  method="get">

<button type="submit"
 	class="game-btn">

出品する

</button>

</form>

<form action="<c:url value='/MyMarketServlet' />"
      method="get">

<button type="submit"
 	class="game-btn">

自分の出品

</button>

</form>

<form action="TopServlet"
	  method="get">

<button type="submit"
 	class="game-btn">

トップへ戻る

</button>

</form>

</div>

</body>
</html>
