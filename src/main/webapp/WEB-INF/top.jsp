<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>Dice Monsters Professional</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	background: linear-gradient(rgba(0, 0, 0, .35), rgba(0, 0, 0, .35)),
		url("${pageContext.request.contextPath}/images/loginRegisterDesign/default.png");
	background-size: cover;
	background-position: center;
	background-repeat: no-repeat;
	background-attachment: fixed;
	font-family: sans-serif;
	min-height: 100vh;
	display: flex;
	flex-direction: column;
	align-items: center;
	padding: 20px;
}

.logo-container {
	margin-bottom: 20px;
	display: flex;
	justify-content: center;
}

.game-logo {
	width: min(550px, 50vw);
	height: auto;
}

.menu-container {
	width: fit-content;
	display: flex;
	flex-direction: column;
	align-items: center;
}

.menu-top {
	width: 100%;
	display: flex;
	justify-content: flex-end;
	gap: 15px;
	margin-bottom: 15px;
}

.top-button {
	display: inline-block;
	padding: 14px 40px;
	text-decoration: none;
	font-size: 22px;
	font-weight: bold;
	color: #fff4c7;
	background: linear-gradient(180deg, #8a6a2f, #5d4317);
	border: 3px solid #d8b15c;
	border-radius: 14px;
	transition: .2s;
}

.top-button:hover {
	transform: translateY(-4px) scale(1.05);
}

.mypage-button {
	display: inline-block;
	padding: 14px 40px;
	text-decoration: none;
	font-size: 22px;
	font-weight: bold;
	color: #fff4c7;
	background: linear-gradient(180deg, #8a6a2f, #5d4317);
	border: 3px solid #d8b15c;
	border-radius: 14px;
	transition: .2s;
}

.mypage-button:hover {
	transform: translateY(-4px) scale(1.05);
}

.menu-grid {
	display: grid;
	grid-template-columns: repeat(5, 320px);
	gap: 24px;
}

.menu-icon {
	width: 320px;
	height: 320px;
	display: block;
	background-image:
		url("${pageContext.request.contextPath}/images/loginRegisterDesign/top.png");
	background-repeat: no-repeat;
	background-size: 1600px 640px;
	border-radius: 18px;
	transition: transform .25s ease, filter .25s ease;
}

.menu-icon:hover {
	transform: scale(1.05);
	filter: brightness(1.1);
}

.disabled {
	pointer-events: none;
	opacity: .45;
}

.random {
	background-position: 0 0;
}

.pvp {
	background-position: -320px 0;
}

.monster {
	background-position: -640px 0;
}

.book {
	background-position: -960px 0;
}

.mix {
	background-position: -1280px 0;
}

.gacha {
	background-position: 0 -320px;
}

.shop {
	background-position: -320px -320px;
}

.market {
	background-position: -640px -320px;
}

.trade {
	background-position: -960px -320px;
}

.inventory {
	background-position: -1280px -320px;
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
.gacha-highlight {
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

				<h2>Dice Monsters Professionalへようこそ！</h2>

				<p>登録特典として装備ガチャ券10枚を受け取りました。</p>

				<p>まずはダイモンガチャで仲間モンスターを手に入れましょう。</p>

				<p>10連ガチャを引くまでは他の機能は利用できません。</p>

				<button type="button" onclick="closeTutorial()">ガチャへ向かう</button>

			</div>
		</div>
	</c:if>

	<div class="logo-container">
		<img class="game-logo"
			src="${pageContext.request.contextPath}/images/loginRegisterDesign/logo.png"
			alt="Dice Monsters Professional">
	</div>

	<div class="menu-container">

		<div class="menu-top">

			<a class="top-button ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/RankingServlet' />"> 🏆 ランキング </a> <a
				class="top-button ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/PlayerServlet' />"> 👤 マイページ </a>

		</div>

		<div class="menu-grid">

			<a class="menu-icon random ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/BattleTopServlet' />"></a> <a
				class="menu-icon pvp ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/BattlePlayerServlet' />"></a> <a
				class="menu-icon monster ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/MonsterListServlet' />"></a> <a
				class="menu-icon book ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/MonsterBookServlet' />"></a> <a
				class="menu-icon mix ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/MixMonsterServlet' />"></a> <a
				class="menu-icon gacha ${newPlayer ? 'gacha-highlight' : ''}"
				href="<c:url value='/GachaServlet' />"></a> <a
				class="menu-icon shop ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/ShopServlet' />"></a> <a
				class="menu-icon market ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/MarketServlet' />"></a> <a
				class="menu-icon trade ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/TradeServlet' />"></a> <a
				class="menu-icon inventory ${newPlayer ? 'disabled' : ''}"
				href="<c:url value='/InventoryServlet' />"></a>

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
