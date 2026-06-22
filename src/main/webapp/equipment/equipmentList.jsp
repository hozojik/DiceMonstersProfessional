<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="model.EquipmentMaster" %>
<%@ page import="dao.EquipmentBoxDAO" %>
<%@ page import="model.KozinMonster" %>

<%
List<EquipmentMaster> list =
(List<EquipmentMaster>)
request.getAttribute(
"equipmentList");

EquipmentBoxDAO equipmentDao =
(EquipmentBoxDAO)
request.getAttribute(
"equipmentDao");

Boolean sellMode =
(Boolean)request.getAttribute(
"sellMode");

if(sellMode == null){
sellMode = false;
}
%>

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

<%
String message =
(String)request.getAttribute(
"message");

if(message != null){
%>

<div class="error-message">

<%= message %>

</div>

<%
}
%>

<div class="filter-area">

<form action="EquipmentInventoryServlet"
      method="get">

<select name="sort">

<option value="rarity">
レア度順
</option>

<option value="atk">
攻撃力順
</option>

<option value="hp">
HP順
</option>

</select>

<%
if(sellMode){
%>

<input type="hidden"
    name="sellMode"
    value="true">

<%
}
%>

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

<%
if(sellMode){
%>

<th>売却</th>

<%
}
%>

</tr>

<%
for(EquipmentMaster equipment : list){

KozinMonster equippedMonster =
        equipmentDao.findEquippedMonster(
                equipment.getEquipmentboxID());

%>

<tr>

<td>

<%= equipment.getEquipmentName() %>


</td>

<td>

<%
switch(equipment.getRarity()){

case 1:
%> <span class="n">N</span>
<%
break;

case 2:
%> <span class="r">R</span>
<%
break;

case 3:
%> <span class="sr">SR</span>
<%
break;

case 4:
%> <span class="ssr">SSR</span>
<%
break;

default:
%> <span class="ur">UR</span>
<%
}
%>

</td>

<td>
+<%= equipment.getAddHp() %>
</td>

<td>
+<%= equipment.getAddAt() %>
</td>

<td>
<%= equipment.getEquipmentEffect() %>
</td>

<td>

<%
if(equippedMonster != null){
%>

<a class="equip-monster-card"
   href="MonsterDetailServlet?monsterBoxId=<%= equippedMonster.getMonsterBoxId() %>&source=<%= sellMode ? "equipmentSell" : "equipmentInventory" %>">
   
    <div class="equip-monster-frame">

        <img
            class="equip-monster-img"
            src="${pageContext.request.contextPath}/images/monster/<%= equippedMonster.getMonsterId() %>.png"
            alt="<%= equippedMonster.getMonsterName() %>"
            onerror="this.src='${pageContext.request.contextPath}/images/monster/1.png'">

    </div>

    <div class="equip-monster-info">

        <span class="equip-monster-name">
            <%= equippedMonster.getMonsterName() %>
        </span>

        <span class="equip-monster-view">
            ▶ 詳細を見る
        </span>

    </div>

</a>

<%
}else{
%>

<span class="not-equipped">
未装備
</span>

<%
}
%>

</td>

<td>
<%= equipment.getSellPrice() %> G
</td>

<%
if(sellMode){
%>

<td>

<%
if(equippedMonster == null){
%>

<form action="EquipmentSellServlet"
      method="post"
      onsubmit="return confirm('この装備を売却しますか？');">

<input type="hidden"
    name="equipmentboxID"
    value="<%= equipment.getEquipmentboxID() %>">

<input type="submit"
    value="売却"
    class="game-btn">

</form>

<%
}else{
%>

<span class="equipped-label">
装備中
</span>

<%
}
%>

</td>

<%
}
%>

</tr>

<%
}
%>

</table>


</div>

<%
Integer currentPage =
(Integer)request.getAttribute(
"currentPage");

Integer totalPage =
(Integer)request.getAttribute(
"totalPage");

String sort =
request.getParameter(
"sort");

if(sort == null){
sort = "";
}

if(currentPage != null &&
totalPage != null &&
totalPage > 1){
%>

<div class="page-wrapper">

<div class="page-area">

<%
if(currentPage > 1){
%>

<a href="EquipmentInventoryServlet?page=<%= currentPage - 1 %>&sort=<%= sort %><%= sellMode ? "&sellMode=true" : "" %>">
← 前へ
</a>

<%
}
%>

<span>
<%= currentPage %> / <%= totalPage %>
</span>

<%
if(currentPage < totalPage){
%>

<a href="EquipmentInventoryServlet?page=<%= currentPage + 1 %>&sort=<%= sort %><%= sellMode ? "&sellMode=true" : "" %>">
次へ →
</a>

<%
}
%>

</div>

</div>

<%
}
%>

<div class="bottom-menu">

<%
if(sellMode){
%>

<a href="ShopServlet"
class="game-link">
ショップへ戻る </a>

<%
}
%>

<a href="TopServlet"
class="game-link">
トップへ戻る </a>

</div>

</body>

</html>
