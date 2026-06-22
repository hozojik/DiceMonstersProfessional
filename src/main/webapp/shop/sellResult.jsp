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
<title>売却結果</title>

</head>

<body>

<h1>売却結果</h1>

<div class="result-box">

<c:choose>

<c:when test="${result}">

<div class="success">
売却成功！
</div>

<br>

<p>

<strong>
${quantity}
</strong>

個売却しました。

</p>

<br>

<h2 style="color:#7dff7d;">
+${totalGold} G
</h2>

<br>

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
アイテムを所持していない可能性があります。
</p>

</c:otherwise>

</c:choose>

</div>

<div class="bottom-menu">

<a href="InventoryServlet?sellMode=true"
class="game-link">
アイテム売却画面へ戻る </a>

<a href="ShopServlet"
class="game-link">
ショップへ戻る </a>

<a href="TopServlet"
class="game-link">
トップへ戻る </a>

</div>

</body>
</html>
