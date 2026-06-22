<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>購入完了</title>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/market.css">

</head>

<body>

<h1>購入完了！</h1>

<div class="market-box">

<div class="success-message">

購入が完了しました！

</div>

<div class="confirm-row">

<span>アイテム名</span>

<span>
    ${item.itemName}
</span>

</div>

<div class="confirm-row">

<span>購入数</span>

<span>
    ${market.itemAmount} 個
</span>

</div>

<div class="confirm-row">

<span>現在所持数</span>

<span>
    ${itemCount} 個
</span>

</div>

<div class="confirm-row">

<span>現在所持金</span>

<span class="price">
    ${remainGold} G
</span>

</div>

<br><br>

<div class="menu-area">

<a href="MarketServlet"
   class="game-link">

買い物を続ける

</a>

<a href="ShopServlet"
   class="game-link">

ショップへ行く

</a>

<a href="TopServlet"
   class="game-link">

トップへ戻る

</a>

</div>

</div>

</body>

</html>
