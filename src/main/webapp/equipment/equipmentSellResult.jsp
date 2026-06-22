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

<title>装備売却結果</title>

</head>

<body>

<h1>装備売却結果</h1>

<div class="result-box">

<c:choose>

<c:when test="${result}">

<div class="success">
売却成功！
</div>

<br>

<p>

<c:choose>

<c:when test="${rarity == 1}"> <span class="n">
${equipmentName} </span>
</c:when>

<c:when test="${rarity == 2}"> <span class="r">
${equipmentName} </span>
</c:when>

<c:when test="${rarity == 3}"> <span class="sr">
${equipmentName} </span>
</c:when>

<c:when test="${rarity == 4}"> <span class="ssr">
${equipmentName} </span>
</c:when>

<c:otherwise> <span class="ur">
${equipmentName} </span>
</c:otherwise>

</c:choose>

を売却しました。

</p>

<br>

<h2 class="success">
+${sellPrice} G
</h2>

<br>

<p>
現在所持金：
${currentGold} G
</p>

<p>
ゴールドを獲得しました！
</p>

</c:when>

<c:otherwise>

<div class="fail">
売却失敗
</div>

<br>

<p>

<c:choose>

<c:when test="${not empty error}">
${error}
</c:when>

<c:otherwise>
装備を売却できませんでした。
</c:otherwise>

</c:choose>

</p>

</c:otherwise>

</c:choose>

</div>

<div class="bottom-menu">

<a href="EquipmentInventoryServlet?sellMode=true"
class="game-link">

装備売却画面へ戻る

</a>

<a href="ShopServlet"
class="game-link">

ショップへ戻る

</a>

<a href="TopServlet"
class="game-link">

トップへ戻る

</a>

</div>

</body>

</html>
