<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%@ page import="model.Player"%>
<%@ page import="dao.ItemBoxDAO"%>
<%@ page import="dao.PlayerDAO"%>

<!DOCTYPE html>

<html lang="ja">

<head>

<meta charset="UTF-8">

<title>ダイモンガチャ</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gacha.css">

<style>
.disabled-btn {
	opacity: .45;
	cursor: not-allowed;
}

.disabled-link {
	pointer-events: none;
	opacity: .45;
}

@
keyframes tutorialGlow { 0% {
	transform: scale(1);
	filter: brightness(1);
}

50


%
{
transform


:


scale
(


1
.08


)
;


filter


:


brightness
(


1
.4


)
;


}
100


%
{
transform


:


scale
(


1


)
;


filter


:


brightness
(


1


)
;


}
}
.ten-highlight {
	animation: tutorialGlow 1s infinite;
	box-shadow: 0 0 30px gold;
}

#tutorialOverlay {
	position: fixed;
	inset: 0;
	background: rgba(0, 0, 0, .85);
	display: flex;
	justify-content: center;
	align-items: center;
	z-index: 99999;
}

.tutorialCard {
	width: 700px;
	max-width: 90vw;
	background: #f6f0df;
	color: #222;
	padding: 40px;
	border-radius: 20px;
	text-align: center;
}

.tutorialCard h2 {
	margin-bottom: 20px;
}

.tutorialCard p {
	font-size: 20px;
	line-height: 1.8;
	margin-bottom: 15px;
}

.tutorialCard button {
	padding: 14px 40px;
	font-size: 20px;
	font-weight: bold;
	cursor: pointer;
}
</style>

</head>

<body>

	<c:if test="${newPlayer}">
		<div id="tutorialOverlay">

			<div class="tutorialCard">

				<h2>チュートリアル</h2>

				<p>まずは10連ガチャを引きましょう！</p>

				<p>10連ガチャ完了後に全機能が解放されます。</p>

				<button type="button" onclick="closeTutorial()">ガチャ画面に進む</button>

			</div>

		</div>
	</c:if>

	<h1>ダイモンガチャ</h1>

	<%
	String message = (String) request.getAttribute("message");

	if (message != null) {
	%>

	<div class="error-msg">

		<%=message%>

	</div>

	<%
	}
	%>

	<div class="gacha-container">

		<%
		Player player = (Player) session.getAttribute("loginPlayer");

		if (player != null) {
			PlayerDAO playerDAO = new PlayerDAO();

			ItemBoxDAO itemBoxDAO = new ItemBoxDAO();

			int currentGold = playerDAO.getGold(player.getPlayerId());

			int ticketCount = itemBoxDAO.getMonsterTicketCount(player.getPlayerId());
		%>

		<div class="gacha-panel">

			<h2>現在の所持状況</h2>

			<div class="player-info">

				<div>
					所持ゴールド：
					<%=currentGold%>G
				</div>

				<div>
					モンスターガチャ券：
					<%=ticketCount%>枚
				</div>

			</div>

		</div>

		<%
		}
		%>

		<div class="gacha-panel">

			<h2>排出率</h2>

			<ul class="rate-list">

				<li class="rate-star3">★3 ： 5%</li>

				<li class="rate-star2">★2 ： 25%</li>

				<li class="rate-star1">★1 ： 70%</li>

			</ul>

			<div class="guarantee">※10連ガチャは★2以上が1体確定！</div>

		</div>

		<div class="gacha-panel">

			<p class="ticket-info">※モンスターガチャ券所持時はモンスターガチャ券が消費されます。</p>

			<div class="gacha-button-area">

				<form action="GachaServlet" method="post" class="gacha-form">

					<input type="hidden" name="mode" value="single">

					<button type="submit"
						class="gacha-btn gacha-btn-single ${newPlayer ? 'disabled-btn' : ''}"
						${newPlayer ? 'disabled' : ''}>

						1回ガチャ<br> (1,000G または 券1枚)

					</button>

				</form>

				<form action="GachaServlet" method="post" class="gacha-form">

					<input type="hidden" name="mode" value="ten">

					<button type="submit"
						class="gacha-btn gacha-btn-ten ${newPlayer ? 'ten-highlight' : ''}">

						10連ガチャ<br> (10,000G または 券10枚)

					</button>

				</form>

			</div>

		</div>

		<div class="gacha-links">

			<a class="${newPlayer ? 'disabled-link' : ''}"
				href="${pageContext.request.contextPath}/EquipmentGachaServlet">

				装備ガチャへ </a> <a class="${newPlayer ? 'disabled-link' : ''}"
				href="GachaHistoryServlet"> ガチャ履歴を見る </a> <a
				class="${newPlayer ? 'disabled-link' : ''}" href="TopServlet">

				トップへ戻る </a>

		</div>

	</div>

	<script>
		function closeTutorial() {

			const overlay = document.getElementById("tutorialOverlay");

			if (overlay) {

				overlay.style.display = "none";
			}
		}
	</script>

</body>

</html>
