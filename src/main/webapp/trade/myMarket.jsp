<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>自分の出品一覧</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/market.css">

</head>

<body>

<h1>自分の出品一覧</h1>

<div class="market-box">

<table class="market-table">

<tr>

<th>アイテム名</th>
<th>価格</th>
<th>数量</th>
<th>操作</th>

</tr>

<c:forEach var="market"
items="${marketList}">

<tr>


<td>

<c:out value="${market.itemName}" />

</td>

<td class="price">

<c:out value="${market.price}" />
G

</td>

<td>

<c:out value="${market.itemAmount}" />

</td>

<td>

<form action="MarketDeleteServlet"
      method="post">

<input type="hidden"
       name="itemTradeId"
       value="${market.itemTradeId}">

<input type="submit"
       value="出品取消"
       class="game-btn"
       onclick="return confirm('出品を取り消しますか？');">

</form>

</td>

</tr>

</c:forEach>

</table>

</div>

<div class="menu-area">

<form action="MarketServlet"
      method="get">

<button type="submit"
     class="game-btn">

マーケットへ戻る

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
