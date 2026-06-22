<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>マーケット出品</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/market.css">

</head>

<body>

<h1>アイテム出品</h1>

<c:if test="${not empty error}">

<div class="error-message">

    ${error}

</div>

</c:if>

<div class="market-box">

<form action="MarketCreateServlet"
      method="post">

<table class="market-table">

<tr>

<th>選択</th>
<th>アイテム名</th>
<th>所持数</th>

</tr>

<c:forEach var="item"
items="${itemList}">

<tr>

<td>

<input type="radio"
       name="itemBoxId"
       value="${item.itemboxID}"
       required>

</td>

<td>

<c:out value="${item.itemName}" />

</td>

<td>

<c:out value="${item.itemAmount}" />

</td>

</tr>

</c:forEach>

</table>

<br><br>

<h2>出品数量</h2>

<input type="number"
    class="market-input"
    name="itemAmount"
    min="1"
    required>

<br><br>

<h2>販売価格</h2>

<input type="number"
    class="market-input"
    name="price"
    min="1"
    required>

<br><br><br>

<div class="menu-area">


<input type="submit"
    name="button"
    value="出品"
    class="game-btn">

</div>

</form>

</div>

<div class="menu-area">

<form action="MarketServlet"
      method="get">

<button type="submit"
     class="game-btn">

マーケットへ戻る

</button>

</form>

</div>

</body>

</html>
