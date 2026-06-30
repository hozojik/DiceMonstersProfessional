<%@ page language="java"
	contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
	uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>所持装備一覧</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/inventory.css">

</head>

<body>

<h1>所持装備一覧</h1>

<div class="gold-area">
	所持金：${loginPlayer.gold} G
</div>

<c:if test="${not empty message}">

	<div class="error-message">

		${message}

	</div>

</c:if>

<div class="filter-area">

<form action="EquipmentInventoryServlet"
	method="get">

<select name="sort">

<option value="rarity"
    ${empty sort || sort == 'rarity' ? 'selected' : ''}>
    レア度順
</option>

<option value="atk"
    ${sort == 'atk' ? 'selected' : ''}>
    攻撃力順
</option>

<option value="hp"
    ${sort == 'hp' ? 'selected' : ''}>
    HP順
</option>

</select>

<c:if test="${sellMode}">

<input type="hidden"
	name="sellMode"
	value="true">

</c:if>

<input type="submit"
	value="並べ替え"
	class="game-btn">

</form>

</div>

<div class="inventory-box">

<table class="game-table">

<tr>

<th>装備名</th>
<th>レア度</th>
<th>HP</th>
<th>AT</th>
<th>効果</th>
<th>装備中モンスター</th>
<th>売却価格</th>

<c:if test="${sellMode}">
	<th>売却</th>
</c:if>

</tr>

<c:forEach items="${equipmentList}"
	var="equipment">

<tr>

<td>

${equipment.equipmentName}

</td>

<td>

<c:choose>

<c:when test="${equipment.rarity == 1}">
<span class="n">N</span>
</c:when>

<c:when test="${equipment.rarity == 2}">
<span class="r">R</span>
</c:when>

<c:when test="${equipment.rarity == 3}">
<span class="sr">SR</span>
</c:when>

<c:when test="${equipment.rarity == 4}">
<span class="ssr">SSR</span>
</c:when>

<c:otherwise>
<span class="ur">UR</span>
</c:otherwise>

</c:choose>

</td>

<td>
+${equipment.addHp}
</td>

<td>
+${equipment.addAt}
</td>

<td>

${equipment.equipmentEffect}

</td>

<td>

<c:choose>

<c:when test="${not empty equipment.equippedMonster}">

<a class="equip-monster-card"
	href="MonsterDetailServlet?monsterBoxId=${equipment.equippedMonster.monsterBoxId}&source=${sellMode ? 'equipmentSell' : 'equipmentInventory'}">

<div class="equip-monster-frame">

<img
	class="equip-monster-img"
	src="${pageContext.request.contextPath}/images/monster/${equipment.equippedMonster.monsterId}.png"
	alt="${equipment.equippedMonster.monsterName}"
	onerror="this.src='${pageContext.request.contextPath}/images/monster/1.png'">

</div>

<div class="equip-monster-info">

<span class="equip-monster-name">

${equipment.equippedMonster.monsterName}

</span>

<span class="equip-monster-view">

▶ 詳細を見る

</span>

</div>

</a>

</c:when>

<c:otherwise>

<span class="not-equipped">

未装備

</span>

</c:otherwise>

</c:choose>

</td>

<td>

${equipment.sellPrice} G

</td>

<c:if test="${sellMode}">

<td>

<c:choose>

<c:when test="${empty equipment.equippedMonster}">

<form action="EquipmentSellServlet"
	method="post"
	onsubmit="return confirm('この装備を売却しますか？');">

<input type="hidden"
	name="equipmentboxID"
	value="${equipment.equipmentboxID}">

<input type="submit"
	value="売却"
	class="game-btn">

</form>

</c:when>

<c:otherwise>

<span class="equipped-label">

装備中

</span>

</c:otherwise>

</c:choose>

</td>

</c:if>

</tr>

</c:forEach>

</table>

</div>

<c:if test="${totalPage > 1}">

<div class="page-wrapper">

<div class="page-area">

<c:if test="${currentPage > 1}">
    <c:choose>
        <c:when test="${sellMode}">
            <a href="EquipmentInventoryServlet?page=${currentPage - 1}&sort=${sort}&sellMode=true">
                ← 前へ
            </a>
        </c:when>
        <c:otherwise>
            <a href="EquipmentInventoryServlet?page=${currentPage - 1}&sort=${sort}">
                ← 前へ
            </a>
        </c:otherwise>
    </c:choose>
</c:if>

<span>

${currentPage} / ${totalPage}

</span>

<c:if test="${currentPage < totalPage}">
    <c:choose>
        <c:when test="${sellMode}">
            <a href="EquipmentInventoryServlet?page=${currentPage + 1}&sort=${sort}&sellMode=true">
                次へ →
            </a>
        </c:when>
        <c:otherwise>
            <a href="EquipmentInventoryServlet?page=${currentPage + 1}&sort=${sort}">
                次へ →
            </a>
        </c:otherwise>
    </c:choose>
</c:if>

</div>

</div>

</c:if>

<div class="bottom-menu">

<c:if test="${sellMode}">

<a href="ShopServlet"
	class="game-link">

ショップへ戻る

</a>

</c:if>

<a href="TopServlet"
	class="game-link">

トップへ戻る

</a>

</div>

</body>

</html>
