<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="model.Player"%>
<%@ page import="dao.PlayerDAO"%>
<%@ page import="dao.ItemBoxDAO"%>

<!DOCTYPE html>

<html lang="ja">

<head>
<meta charset="UTF-8">
<title>装備ガチャ</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gacha.css">
</head>

<body>

	<h1>装備ガチャ</h1>

	<%
String message =
(String)request.getAttribute("message");

if(message != null){
%>

	<div class="error-msg">
		<%=message%>
	</div>

	<%
}
%>

	<div class="gacha-container">

		<%
Player player =
(Player)session.getAttribute("loginPlayer");

if(player != null){

PlayerDAO playerDAO =
    new PlayerDAO();

ItemBoxDAO itemBoxDAO =
    new ItemBoxDAO();

int currentGold =
    playerDAO.getGold(
        player.getPlayerId());

int ticketCount =
    itemBoxDAO.getEquipmentTicketCount(
        player.getPlayerId());

%>

		<div class="gacha-panel">

			<h2>現在の所持状況</h2>

			<div class="player-info">

				<div>
					所持ゴールド：
					<%=currentGold%>G
				</div>

				<div>
					装備ガチャ券：
					<%=ticketCount%>枚
				</div>

			</div>

		</div>

		<%
}
%>

		<div class="gacha-panel">

			<h2>装備を獲得しよう！</h2>

			<div class="player-info">レアな装備ほど強力な効果を持っています。</div>

		</div>

		<div class="gacha-panel">

			<h2>排出率</h2>

			<ul class="rate-list">

				<li class="rate-star5">★5 ： 1%</li>

				<li class="rate-star4">★4 ： 4%</li>

				<li class="rate-star3">★3 ： 10%</li>

				<li class="rate-star2">★2 ： 25%</li>

				<li class="rate-star1">★1 ： 60%</li>

			</ul>

			<div class="guarantee">※10連ガチャは★3以上が1個確定！</div>

		</div>

		<div class="gacha-panel">

			<p class="ticket-info">※装備ガチャ券所持時は装備ガチャ券が消費されます。</p>

			<div class="gacha-button-area">

				<form
					action="${pageContext.request.contextPath}/EquipmentGachaServlet"
					method="post" class="gacha-form">

					<input type="hidden" name="mode" value="single">

					<button type="submit" class="gacha-btn gacha-btn-single">

						1回ガチャ<br> (1,000G または 券1枚)

					</button>

				</form>

				<form
					action="${pageContext.request.contextPath}/EquipmentGachaServlet"
					method="post" class="gacha-form">

					<input type="hidden" name="mode" value="ten">

					<button type="submit" class="gacha-btn gacha-btn-ten">

						10連ガチャ<br> (10,000G または 券10枚)

					</button>

				</form>

			</div>

		</div>

		<div class="gacha-links">

			<a href="${pageContext.request.contextPath}/GachaServlet">
				モンスターガチャへ </a> <a href="${pageContext.request.contextPath}/TopServlet">
				TOPへ戻る </a>

		</div>

	</div>

</body>
</html>
