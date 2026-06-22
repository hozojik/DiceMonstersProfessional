<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>購入確認</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/market.css">

</head>

<body>

<h1>購入確認</h1>

<div class="market-box">

<div class="confirm-row">

<span>出品者</span>

<span>
    ${market.playerName}
</span>

</div>

<div class="confirm-row">

<span>アイテム名</span>

<span>
    ${item.itemName}
</span>

</div>

<div class="confirm-row">

<span>数量</span>

<span>
    ${market.itemAmount} 個
</span>

</div>

<div class="confirm-row">

<span>商品価格</span>

<span class="price">
    ${market.price} G
</span>

</div>

<div class="confirm-row">

<span>現在所持金</span>

<span>
    ${currentGold} G
</span>

</div>

<div class="confirm-row">


<span>購入後残高</span>

<span class="price">
    ${remainGold} G
</span>


</div>

<br><br>

<div class="menu-area">

<form action="MarketServlet"
      method="get">

    <input type="submit"
           value="マーケットへ戻る"
           class="game-btn">

</form>

<form action="MarketBuyServlet"
      method="post">

    <input type="hidden"
           name="itemTradeId"
           value="${market.itemTradeId}">

    <input type="submit"
           value="購入する"
           class="game-btn">

</form>

</div>

</div>

</body>
</html>
