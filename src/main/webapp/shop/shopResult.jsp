<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/shop.css">

<meta charset="UTF-8">
<title>購入結果</title>

</head>

<body>

<h1>購入結果</h1>

<div class="result-box">

<c:choose>

<c:when test="${result}">

<div class="success">
購入成功！
</div>

<br>

<p>

<c:choose>

<c:when test="${item.rarity == 1}"> <span class="n">${item.itemName}</span>
</c:when>

<c:when test="${item.rarity == 2}"> <span class="r">${item.itemName}</span>
</c:when>

<c:when test="${item.rarity == 3}"> <span class="sr">${item.itemName}</span>
</c:when>

<c:when test="${item.rarity == 4}"> <span class="ssr">${item.itemName}</span>
</c:when>

<c:otherwise> <span class="ur">${item.itemName}</span>
</c:otherwise>

</c:choose>

を

<strong>${quantity}個</strong>

購入しました。

</p>

<br>

<p>

レア度：

<c:choose>

<c:when test="${item.rarity == 1}"> <span class="n">N</span>
</c:when>

<c:when test="${item.rarity == 2}"> <span class="r">R</span>
</c:when>

<c:when test="${item.rarity == 3}"> <span class="sr">SR</span>
</c:when>

<c:when test="${item.rarity == 4}"> <span class="ssr">SSR</span>
</c:when>

<c:otherwise> <span class="ur">UR</span>
</c:otherwise>

</c:choose>

</p>

<br>

<p>
効果：
${item.itemEffect}
</p>

<br>

<h2 style="color:#ff7777;">
-${totalPrice} G
</h2>

<br>

<p>
現在所持数：
${currentAmount} 個
</p>

<p>
現在所持金：
${loginPlayer.gold} G
</p>

<br>

<p>
所持数が増えました！
</p>

</c:when>

<c:otherwise>

<div class="fail">
購入失敗
</div>

<br>

<p>
ゴールド不足、
または購入できないアイテムです。
</p>

</c:otherwise>

</c:choose>

</div>

<div class="bottom-menu">

<a href="${pageContext.request.contextPath}/ShopServlet"
class="game-link">
ショップへ戻る </a>

<a href="${pageContext.request.contextPath}/TopServlet"
class="game-link">
トップへ戻る </a>

</div>

</body>
</html>
