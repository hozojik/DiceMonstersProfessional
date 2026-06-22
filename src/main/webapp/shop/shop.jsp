<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
 
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
 
<!DOCTYPE html>
<html>
<head>
 
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
 
<title>ショップ</title>
 
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/shop.css">
 
</head>
<body>
 
	<h1>ショップ</h1>
 
	<c:if test="${not empty error}">
		<div class="error-message">${error}</div>
 
		<c:remove var="error" scope="session" />
	</c:if>
 
	<div class="gold-area">所持金：${loginPlayer.gold} G</div>
 
	<div class="result-box">
 
		<h3>ガチャ券：${ticketCount} 枚</h3>
 
		<p>総アイテム数：${itemCount}件</p>
 
	</div>
 
	<div class="shop-box">
 
		<h2 class="section-title">おすすめ商品</h2>
 
		<table class="shop-table">
 
			<tr>
				
				<th>商品名</th>
				<th>説明</th>
			</tr>
 
			<tr>
				<td>ガチャ券</td>
 
				<td>モンスターガチャを1回引けます。<br> 現在所持：${ticketCount} 枚
				</td>
			</tr>
 
		</table>
 
	</div>
 
	<div class="filter-area">
 
		<form action="${pageContext.request.contextPath}/ShopServlet"
      method="get">

    <select name="itemType">

        <option value="all"
            ${itemType == 'all' ? 'selected' : ''}>
            すべて
        </option>

        <option value="exp"
            ${itemType == 'exp' ? 'selected' : ''}>
            育成
        </option>

        <option value="evolution"
            ${itemType == 'evolution' ? 'selected' : ''}>
            素材
        </option>

        <option value="gacha"
            ${itemType == 'gacha' ? 'selected' : ''}>
            ガチャ
        </option>

    </select>

    <input type="submit"
           value="絞り込み"
           class="game-btn">

</form>
 
		<form action="${pageContext.request.contextPath}/ShopServlet"
			method="get">
 
			<input type="hidden" name="sort" value="rarity"> <input
				type="submit" value="レア度順" class="game-btn">
 
		</form>
 
		<form action="${pageContext.request.contextPath}/ShopServlet"
			method="get">
 
			<input type="hidden" name="sort" value="price"> <input
				type="submit" value="価格順" class="game-btn">
 
		</form>
 
	</div>
 
	<div class="shop-box">
 
		<table class="shop-table">
 
			<tr>
				<th>画像</th>
				<th>アイテム名</th>
				<th>種類</th>
				<th>レア度</th>
				<th>効果</th>
				<th>購入価格</th>
				<th>売却価格</th>
				<th>所持数</th>
				<th>購入</th>
			</tr>
 
			<c:forEach var="item" items="${itemList}">
 
				<tr>
 
 <td>
<img
    src="${pageContext.request.contextPath}/images/item/${item.itemID}.png"
    class="item-img"
    alt="${item.itemName}"
    onerror="this.src='${pageContext.request.contextPath}/images/item/default.png'">
</td>
 
 
					<td><c:choose>
 
							<c:when test="${item.rarity == 1}">
								<span class="n">${item.itemName}</span>
							</c:when>
 
							<c:when test="${item.rarity == 2}">
								<span class="r">${item.itemName}</span>
							</c:when>
 
							<c:when test="${item.rarity == 3}">
								<span class="sr">${item.itemName}</span>
							</c:when>
 
							<c:when test="${item.rarity == 4}">
								<span class="ssr">${item.itemName}</span>
							</c:when>
 
							<c:otherwise>
								<span class="ur">${item.itemName}</span>
							</c:otherwise>
 
						</c:choose></td>
 
					<td>${item.itemType}</td>
 
					<td><c:choose>
 
							<c:when test="${item.rarity == 1}">
								<span class="n">N</span>
							</c:when>
 
							<c:when test="${item.rarity == 2}">
								<span class="r">R</span>
							</c:when>
 
							<c:when test="${item.rarity == 3}">
								<span class="sr">SR</span>
							</c:when>
 
							<c:when test="${item.rarity == 4}">
								<span class="ssr">SSR</span>
							</c:when>
 
							<c:otherwise>
								<span class="ur">UR</span>
							</c:otherwise>
 
						</c:choose></td>
 
					<td><c:choose>
 
							<c:when test="${empty item.itemEffect}">
                            -
                        </c:when>
 
							<c:otherwise>
                            ${item.itemEffect}
                        </c:otherwise>
 
						</c:choose></td>
 
					<td>${priceMap[item.itemID]} G</td>
 
					<td>${item.sellPrice} G</td>
 
					<td><c:choose>
 
							<c:when test="${empty amountMap[item.itemID]}">
                            -
                        </c:when>
 
							<c:otherwise>
                            ${amountMap[item.itemID]}
                        </c:otherwise>
 
						</c:choose></td>
 
					<td><c:choose>
 
							<c:when test="${loginPlayer.gold >= priceMap[item.itemID]}">
 
								<form action="${pageContext.request.contextPath}/ShopServlet"
									method="post" class="buy-form"
									onsubmit="return confirm('${item.itemName} を購入しますか？');">
 
									<input type="hidden" name="itemId" value="${item.itemID}">
 
									<input type="number" class="shop-number" name="quantity"
										min="1" max="99" value="1" required> <input
										type="submit" value="購入" class="game-btn">
 
								</form>
 
							</c:when>
 
							<c:otherwise>
 
								<span class="no-gold"> ゴールド不足 </span>
 
							</c:otherwise>
 
						</c:choose></td>
 
				</tr>
 
			</c:forEach>
 
		</table>
 
	</div>
 
	<div class="bottom-menu">
 
		<h2 class="sell-menu-title">売却メニュー</h2>
 
		<a
			href="${pageContext.request.contextPath}/InventoryServlet?sellMode=true"
			class="game-link"> アイテムを売却 </a> <a
			href="${pageContext.request.contextPath}/EquipmentInventoryServlet?sellMode=true"
			class="game-link"> 装備を売却 </a> <br>
		<br> <a href="${pageContext.request.contextPath}/TopServlet"
			class="game-link"> トップへ戻る </a>
 
	</div>
 
</body>
</html>