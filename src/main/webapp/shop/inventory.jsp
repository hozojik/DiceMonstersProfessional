<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
uri="jakarta.tags.core"%>


<!DOCTYPE html>

<html>
<head>

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/inventory.css">

<meta charset="UTF-8">
<title>所持アイテム・装備一覧</title>
</head>

<body>

<c:if test="${not empty sessionScope.error}">
    <p style="color:red;font-weight:bold;">
        ${sessionScope.error}
    </p>

    <c:remove var="error"
              scope="session" />
</c:if>

<c:set var="rarityClass"
       value="${['n','r','sr','ssr','ur']}" />

<c:set var="rarityLabel"
       value="${['N','R','SR','SSR','UR']}" />

<c:choose>

<c:when test="${sellMode}">
    <h1>アイテム売却</h1>
</c:when>

<c:otherwise>
    <h1>所持アイテム一覧</h1>
</c:otherwise>

</c:choose>

<div class="gold-area">
所持金：${loginPlayer.gold} G
</div>

<hr>

<div class="inventory-box">

<table class="game-table">

<tr>
    <th>画像</th>
<th>アイテム名</th>
    <th>個数</th>
    <th>レア度</th>
    <th>売却価格</th>
    <c:if test="${sellMode}">
        <th>売却</th>
    </c:if>

</tr>

<c:forEach var="item"
           items="${itemList}">

<c:if test="${item.itemAmount > 0}">

<c:set var="idx"
       value="${item.rarity - 1}" />

<tr>

<td>

<img
    src="${pageContext.request.contextPath}/images/item/${item.itemID}.png"
    style="width:70px;height:70px;vertical-align:middle;"
    alt="${item.itemName}">

<td>

<span class="${rarityClass[idx]}">
    ${item.itemName}
</span>

</td>

<td>
    ${item.itemAmount}
</td>

<td>
<span class="${rarityClass[idx]}">
${rarityLabel[idx]}
</span>
</td>

<td>
${item.sellPrice} G
</td>

<c:if test="${sellMode}">

<td>

<form action="SellItemServlet"
      method="post"
      onsubmit="return confirm('${item.itemName} を売却しますか？');">

<input type="hidden"
       name="itemId"
       value="${item.itemID}">

<input type="number"
       name="quantity"
       min="1"
       max="${item.itemAmount}"
       value="1"
       required
       style="width:70px;">

<input type="submit"
       value="売却する"
       class="game-btn">

</form>
</td>

</c:if>

</tr>

</c:if>

</c:forEach>

</table>

</div>

<c:if test="${not sellMode}">

    <br>

    <hr>

    <h1>所持装備一覧</h1>

    <div class="inventory-box">

        <table class="game-table">

            <tr>

                <th>装備名</th>
                <th>レア度</th>
                <th>HP補正</th>
                <th>AT補正</th>
                <th>効果</th>
                <th>装備中モンスター</th>
                <th>売却価格</th>

            </tr>

            <c:forEach var="equipment"
                       items="${equipmentList}">

                <c:set var="equippedMonster"
       value="${equippedMonsterMap[equipment.equipmentboxID]}" />
       
                <tr>

                    <td>
                        <c:out value="${equipment.equipmentName}" />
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
                        <c:out value="${equipment.equipmentEffect}" />
                    </td>

                    <td>

                        <c:choose>

                            <c:when test="${not empty equippedMonster}">

                                <a class="equip-monster-card"
                                   href="MonsterDetailServlet?monsterBoxId=${equippedMonster.monsterBoxId}&source=inventory">

                                    <div class="equip-monster-frame">

                                        <img
                                            class="equip-monster-img"
                                            src="${pageContext.request.contextPath}/images/monster/${equippedMonster.monsterId}.png"
                                            alt="${equippedMonster.monsterName}"
                                            onerror="this.src='${pageContext.request.contextPath}/images/monster/1.png'">

                                    </div>

                                    <div class="equip-monster-info">

                                        <span class="equip-monster-name">
                                            <c:out value="${equippedMonster.monsterName}" />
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

                </tr>

            </c:forEach>

        </table>

    </div>

</c:if>


<br><br>

<hr>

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