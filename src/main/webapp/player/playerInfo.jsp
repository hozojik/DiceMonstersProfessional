<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>マイページ</title>

<style>
body {
	margin: 0;
	padding: 30px;
	background: linear-gradient(rgba(0, 0, 0, .35), rgba(0, 0, 0, .35)),
		url("${pageContext.request.contextPath}/images/loginRegisterDesign/default.png");
	background-size: cover;
	background-position: center;
	background-repeat: no-repeat;
	background-attachment: fixed;
	font-family: sans-serif;
	color: white;
	background-size: cover;
	background-position: center;
	background-repeat: no-repeat;
	background-attachment: fixed;
}

.container {
	max-width: 1400px;
	margin: auto;
}

.page-title {
	text-align: center;
	font-size: 42px;
	font-weight: bold;
	margin-bottom: 25px;
	color: #ffd54f;
}

.profile-card {
	background: linear-gradient(180deg, rgba(45, 45, 45, 0.95),
		rgba(20, 20, 20, 0.95));
	border: 2px solid #c89f3d;
	border-radius: 20px;
	padding: 25px;
	margin-bottom: 25px;
	box-shadow: 0 0 20px rgba(255, 215, 0, 0.15);
	color: white;
}

.player-name {
	font-size: 36px;
	font-weight: bold;
	color: #ffd54f;
}

.gold {
	font-size: 24px;
	margin-top: 10px;
}

.grid {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
	gap: 20px;
}

.section {
	background: linear-gradient(180deg, rgba(40, 40, 40, 0.95),
		rgba(18, 18, 18, 0.95));
	border: 1px solid #444;
	border-radius: 15px;
	padding: 20px;
	color: white;
}

.section h2 {
	margin-top: 0;
	color: #ffd54f;
	border-bottom: 1px solid #555;
	padding-bottom: 10px;
}

.info-row {
	display: flex;
	justify-content: space-between;
	padding: 6px 0;
}

.label {
	color: #bdbdbd;
}

.value {
	font-weight: bold;
}

.achievement {
	display: inline-block;
	margin: 5px;
	padding: 8px 14px;
	border-radius: 20px;
	background: #f39c12;
	color: white;
	font-weight: bold;
}

.button-area {
	margin-top: 30px;
	display: flex;
	justify-content: center;
	gap: 15px;
	flex-wrap: wrap;
}

.button {
	padding: 14px 28px;
	border: none;
	border-radius: 12px;
	font-size: 16px;
	font-weight: bold;
	cursor: pointer;
	text-decoration: none;
	color: white;
}

.edit-button {
	background: #3498db;
}

.top-button {
	background: #2ecc71;
}

.logout-button {
	background: #e74c3c;
}

.button:hover {
	filter: brightness(1.1);
}
</style>

</head>

<body>

	<div class="container">

		<div class="page-title">マイページ</div>

		<div class="profile-card">

			<div class="player-name">${loginPlayer.playerName}</div>

			<div class="gold">所持ゴールド：${loginPlayer.gold} G</div>

		</div>

		<div class="grid">

			<div class="section">

				<h2>戦績</h2>

				<div class="info-row">
					<span class="label">総勝利数</span> <span class="value">${winCount}</span>
				</div>

				<div class="info-row">
					<span class="label">総対戦数</span> <span class="value">${battleCount}</span>
				</div>

				<div class="info-row">
					<span class="label">勝率</span> <span class="value">${winRate}%</span>
				</div>

			</div>

			<div class="section">

				<h2>モンスター情報</h2>

				<div class="info-row">
					<span class="label">所持数</span> <span class="value">${monsterCount}</span>
				</div>

				<div class="info-row">
					<span class="label">最高レベル</span> <span class="value">Lv.${maxLevel}</span>
				</div>

				<div class="info-row">
					<span class="label">平均レベル</span> <span class="value">Lv.${averageLevel}</span>
				</div>

			</div>

			<div class="section">

				<h2>図鑑</h2>

				<div class="info-row">
					<span class="label">登録数</span> <span class="value">${discoveryCount}/192</span>
				</div>

			</div>

			<div class="section">

				<h2>ガチャ</h2>

				<div class="info-row">
					<span class="label">総ガチャ回数</span> <span class="value">${gachaCount}</span>
				</div>

			</div>

			<div class="section">

				<h2>プレイヤースキル</h2>

				<div class="info-row">
					<span class="label">現在のスキル</span> <span class="value">${currentSkill.skillName}</span>
				</div>

				<div class="info-row">
					<span class="label">効果</span> <span class="value">${currentSkill.skillEffect}</span>
				</div>

				<div style="text-align: center; margin-top: 15px;">
					<a class="button skill-button"
						href="${pageContext.request.contextPath}/SkillChangeServlet">
						変更する </a>
				</div>

			</div>


			<div class="section">

				<h2>属性分布</h2>

				<div class="info-row">
					<span>無属性</span><span>${noneCount}</span>
				</div>
				<div class="info-row">
					<span>火属性</span><span>${fireCount}</span>
				</div>
				<div class="info-row">
					<span>水属性</span><span>${waterCount}</span>
				</div>
				<div class="info-row">
					<span>木属性</span><span>${grassCount}</span>
				</div>

			</div>

			<div class="section">

				<h2>ランク分布</h2>

				<div class="info-row">
					<span>★1</span><span>${rank1Count}</span>
				</div>
				<div class="info-row">
					<span>★2</span><span>${rank2Count}</span>
				</div>
				<div class="info-row">
					<span>★3</span><span>${rank3Count}</span>
				</div>
				<div class="info-row">
					<span>★4</span><span>${rank4Count}</span>
				</div>
				<div class="info-row">
					<span>★5</span><span>${rank5Count}</span>
				</div>

			</div>

		</div>

		<div class="section" style="margin-top: 20px;">

			<h2>実績</h2>

			<c:if test="${winCount >= 1}">
				<span class="achievement">初勝利達成</span>
			</c:if>

			<c:if test="${maxLevel >= 100}">
				<span class="achievement">育成マスター</span>
			</c:if>

			<c:if test="${discoveryCount >= 192}">
				<span class="achievement">図鑑コレクター</span>
			</c:if>

			<c:if test="${winCount >= 100}">
				<span class="achievement">バトルマスター</span>
			</c:if>

		</div>

		<div class="button-area">


			<a class="button top-button" href="TopServlet"> トップへ戻る </a>

			<form action="LogoutServlet" method="post">

				<button class="button logout-button" type="submit">ログアウト</button>

			</form>

		</div>

	</div>

</body>
</html>
