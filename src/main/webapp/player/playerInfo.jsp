<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>

<c:set var="contextPath" value="${pageContext.request.contextPath}" />

<c:set var="averageLevelText"
	value="${empty averageLevel ? '0' : averageLevel}" />

<fmt:parseNumber var="averageLevelNumber" value="${averageLevelText}"
	type="number" />

<c:choose>
	<c:when test="${winCount >= 200}">
		<c:set var="battleTitle" value="戦場の伝説" />
		<c:set var="battleClass" value="title-legend" />
	</c:when>
	<c:when test="${winCount >= 100}">
		<c:set var="battleTitle" value="バトルマスター" />
		<c:set var="battleClass" value="title-battle" />
	</c:when>
	<c:when test="${winCount >= 50}">
		<c:set var="battleTitle" value="百戦錬磨" />
		<c:set var="battleClass" value="title-battle" />
	</c:when>
	<c:when test="${winCount >= 10}">
		<c:set var="battleTitle" value="勝利を知る者" />
		<c:set var="battleClass" value="title-battle" />
	</c:when>
	<c:when test="${winCount >= 1}">
		<c:set var="battleTitle" value="初勝利" />
		<c:set var="battleClass" value="title-battle" />
	</c:when>
	<c:otherwise>
		<c:set var="battleTitle" value="未取得" />
		<c:set var="battleClass" value="title-locked" />
	</c:otherwise>
</c:choose>

<c:choose>
	<c:when test="${maxLevel >= 100}">
		<c:set var="growthTitle" value="育成マスター" />
		<c:set var="growthClass" value="title-legend" />
	</c:when>
	<c:when test="${averageLevelNumber >= 50.0}">
		<c:set var="growthTitle" value="精鋭育成家" />
		<c:set var="growthClass" value="title-growth" />
	</c:when>
	<c:when test="${maxLevel >= 50}">
		<c:set var="growthTitle" value="熟練トレーナー" />
		<c:set var="growthClass" value="title-growth" />
	</c:when>
	<c:when test="${averageLevelNumber >= 20.0}">
		<c:set var="growthTitle" value="育成好き" />
		<c:set var="growthClass" value="title-growth" />
	</c:when>
	<c:when test="${maxLevel >= 10}">
		<c:set var="growthTitle" value="育成の第一歩" />
		<c:set var="growthClass" value="title-growth" />
	</c:when>
	<c:otherwise>
		<c:set var="growthTitle" value="未取得" />
		<c:set var="growthClass" value="title-locked" />
	</c:otherwise>
</c:choose>

<c:choose>
	<c:when test="${monsterCount >= 100}">
		<c:set var="collectionTitle" value="モンスター軍団" />
		<c:set var="collectionClass" value="title-legend" />
	</c:when>
	<c:when test="${monsterCount >= 50}">
		<c:set var="collectionTitle" value="モンスター部隊" />
		<c:set var="collectionClass" value="title-collection" />
	</c:when>
	<c:when test="${monsterCount >= 10}">
		<c:set var="collectionTitle" value="仲間集め" />
		<c:set var="collectionClass" value="title-collection" />
	</c:when>
	<c:otherwise>
		<c:set var="collectionTitle" value="未取得" />
		<c:set var="collectionClass" value="title-locked" />
	</c:otherwise>
</c:choose>

<c:choose>
	<c:when test="${discoveryCount >= 192}">
		<c:set var="bookTitle" value="図鑑コレクター" />
		<c:set var="bookClass" value="title-legend" />
	</c:when>
	<c:when test="${discoveryCount >= 144}">
		<c:set var="bookTitle" value="大図鑑家" />
		<c:set var="bookClass" value="title-book" />
	</c:when>
	<c:when test="${discoveryCount >= 96}">
		<c:set var="bookTitle" value="図鑑ハーフマスター" />
		<c:set var="bookClass" value="title-book" />
	</c:when>
	<c:when test="${discoveryCount >= 48}">
		<c:set var="bookTitle" value="モンスター研究者" />
		<c:set var="bookClass" value="title-book" />
	</c:when>
	<c:when test="${discoveryCount >= 24}">
		<c:set var="bookTitle" value="図鑑見習い" />
		<c:set var="bookClass" value="title-book" />
	</c:when>
	<c:when test="${discoveryCount >= 1}">
		<c:set var="bookTitle" value="第一発見者" />
		<c:set var="bookClass" value="title-book" />
	</c:when>
	<c:otherwise>
		<c:set var="bookTitle" value="未取得" />
		<c:set var="bookClass" value="title-locked" />
	</c:otherwise>
</c:choose>

<c:choose>
	<c:when test="${gachaCount >= 300}">
		<c:set var="gachaTitle" value="運命の召喚士" />
		<c:set var="gachaClass" value="title-legend" />
	</c:when>
	<c:when test="${gachaCount >= 100}">
		<c:set var="gachaTitle" value="ガチャマスター" />
		<c:set var="gachaClass" value="title-gacha" />
	</c:when>
	<c:when test="${gachaCount >= 50}">
		<c:set var="gachaTitle" value="召喚の達人" />
		<c:set var="gachaClass" value="title-gacha" />
	</c:when>
	<c:when test="${gachaCount >= 10}">
		<c:set var="gachaTitle" value="ガチャ愛好家" />
		<c:set var="gachaClass" value="title-gacha" />
	</c:when>
	<c:when test="${gachaCount >= 1}">
		<c:set var="gachaTitle" value="初召喚" />
		<c:set var="gachaClass" value="title-gacha" />
	</c:when>
	<c:otherwise>
		<c:set var="gachaTitle" value="未取得" />
		<c:set var="gachaClass" value="title-locked" />
	</c:otherwise>
</c:choose>

<c:choose>
	<c:when
		test="${noneCount >= 10
			and fireCount >= 10
			and waterCount >= 10
			and grassCount >= 10}">
		<c:set var="elementTitle" value="四属性の調律者" />
		<c:set var="elementClass" value="title-legend" />
	</c:when>
	<c:when
		test="${fireCount >= 10
			and fireCount >= waterCount
			and fireCount >= grassCount
			and fireCount >= noneCount}">
		<c:set var="elementTitle" value="炎の使い手" />
		<c:set var="elementClass" value="title-fire" />
	</c:when>
	<c:when
		test="${waterCount >= 10
			and waterCount >= fireCount
			and waterCount >= grassCount
			and waterCount >= noneCount}">
		<c:set var="elementTitle" value="水流の使い手" />
		<c:set var="elementClass" value="title-water" />
	</c:when>
	<c:when
		test="${grassCount >= 10
			and grassCount >= fireCount
			and grassCount >= waterCount
			and grassCount >= noneCount}">
		<c:set var="elementTitle" value="森林の使い手" />
		<c:set var="elementClass" value="title-grass" />
	</c:when>
	<c:when
		test="${noneCount >= 10
			and noneCount >= fireCount
			and noneCount >= waterCount
			and noneCount >= grassCount}">
		<c:set var="elementTitle" value="無の使い手" />
		<c:set var="elementClass" value="title-none" />
	</c:when>
	<c:otherwise>
		<c:set var="elementTitle" value="属性見習い" />
		<c:set var="elementClass" value="title-locked" />
	</c:otherwise>
</c:choose>

<c:choose>
	<c:when test="${rank5Count >= 10}">
		<c:set var="rankTitle" value="伝説を従える者" />
		<c:set var="rankClass" value="title-legend" />
	</c:when>
	<c:when test="${rank5Count >= 5}">
		<c:set var="rankTitle" value="星五コレクター" />
		<c:set var="rankClass" value="title-rank" />
	</c:when>
	<c:when
		test="${rank1Count >= 1
			and rank2Count >= 1
			and rank3Count >= 1
			and rank4Count >= 1
			and rank5Count >= 1}">
		<c:set var="rankTitle" value="全ランク制覇" />
		<c:set var="rankClass" value="title-legend" />
	</c:when>
	<c:when test="${rank5Count >= 1}">
		<c:set var="rankTitle" value="伝説との邂逅" />
		<c:set var="rankClass" value="title-rank" />
	</c:when>
	<c:when test="${rank4Count >= 1}">
		<c:set var="rankTitle" value="高位モンスター使い" />
		<c:set var="rankClass" value="title-rank" />
	</c:when>
	<c:when test="${rank3Count >= 1}">
		<c:set var="rankTitle" value="中級モンスター使い" />
		<c:set var="rankClass" value="title-rank" />
	</c:when>
	<c:otherwise>
		<c:set var="rankTitle" value="駆け出しモンスター使い" />
		<c:set var="rankClass" value="title-locked" />
	</c:otherwise>
</c:choose>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>マイページ</title>

<style>
body {
	margin: 0;
	padding: 30px;
	min-height: 100vh;
	box-sizing: border-box;
	background: linear-gradient(rgba(0, 0, 0, .35), rgba(0, 0, 0, .35)),
		url("${contextPath}/images/loginRegisterDesign/default.png");
	background-size: cover;
	background-position: center;
	background-repeat: no-repeat;
	background-attachment: fixed;
	font-family: sans-serif;
	color: white;
}

.container {
	max-width: 1400px;
	margin: auto;
}

.page-title {
	margin-bottom: 25px;
	text-align: center;
	font-size: 42px;
	font-weight: bold;
	color: #ffd54f;
}

.profile-card {
	margin-bottom: 25px;
	padding: 25px;
	background: linear-gradient(180deg, rgba(45, 45, 45, 0.95),
		rgba(20, 20, 20, 0.95));
	border: 2px solid #c89f3d;
	border-radius: 20px;
	box-shadow: 0 0 20px rgba(255, 215, 0, 0.15);
}

.player-name {
	font-size: 36px;
	font-weight: bold;
	color: #ffd54f;
}

.gold {
	margin-top: 10px;
	font-size: 24px;
}

.grid {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
	gap: 20px;
}

.section {
	padding: 20px;
	background: linear-gradient(180deg, rgba(40, 40, 40, 0.95),
		rgba(18, 18, 18, 0.95));
	border: 1px solid #444;
	border-radius: 15px;
	color: white;
}

.section h2 {
	margin-top: 0;
	padding-bottom: 10px;
	border-bottom: 1px solid #555;
	color: #ffd54f;
}

.info-row {
	display: flex;
	justify-content: space-between;
	gap: 20px;
	padding: 6px 0;
}

.label {
	color: #bdbdbd;
}

.value {
	font-weight: bold;
	text-align: right;
}

.skill-action {
	margin-top: 15px;
	text-align: center;
}

.title-section {
	margin-top: 20px;
}

.title-intro {
	margin: 0 0 16px;
	color: #cccccc;
	line-height: 1.7;
}

.title-dropdown {
	margin-top: 12px;
	overflow: hidden;
	background: rgba(255, 255, 255, 0.05);
	border: 1px solid rgba(255, 255, 255, 0.15);
	border-radius: 12px;
}

.title-dropdown summary {
	display: flex;
	align-items: center;
	gap: 14px;
	padding: 15px 18px;
	cursor: pointer;
	list-style: none;
	transition: background .2s;
}

.title-dropdown summary::-webkit-details-marker {
	display: none;
}

.title-dropdown summary::before {
	content: "▶";
	flex: 0 0 auto;
	color: #ffd54f;
	font-size: 14px;
	transition: transform .2s;
}

.title-dropdown[open] summary::before {
	transform: rotate(90deg);
}

.title-dropdown summary:hover {
	background: rgba(255, 213, 79, 0.08);
}

.title-category {
	margin-right: auto;
	font-size: 18px;
	font-weight: bold;
	color: white;
}

.title-current {
	flex: 0 0 auto;
	min-width: 145px;
	padding: 7px 14px;
	box-sizing: border-box;
	border: 1px solid rgba(255, 255, 255, 0.25);
	border-radius: 20px;
	text-align: center;
	font-size: 14px;
	font-weight: bold;
	box-shadow: 0 3px 8px rgba(0, 0, 0, 0.3), inset 0 1px 0
		rgba(255, 255, 255, 0.15);
}

.title-dropdown-content {
	padding: 20px;
	border-top: 1px solid rgba(255, 255, 255, 0.12);
	background: rgba(0, 0, 0, 0.18);
}

.title-main {
	text-align: center;
}

.title-badge {
	display: inline-block;
	margin-bottom: 18px;
	padding: 11px 24px;
	border: 1px solid rgba(255, 255, 255, 0.25);
	border-radius: 24px;
	font-size: 17px;
	font-weight: bold;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.35), inset 0 1px 0
		rgba(255, 255, 255, 0.15);
}

.title-detail-grid {
	max-width: 700px;
	margin: 0 auto;
}

.title-detail-row {
	display: flex;
	justify-content: space-between;
	gap: 20px;
	padding: 9px 0;
	border-bottom: 1px solid rgba(255, 255, 255, 0.08);
}

.title-detail-row:last-child {
	border-bottom: none;
}

.title-detail-label {
	color: #bdbdbd;
}

.title-detail-value {
	font-weight: bold;
	text-align: right;
}

.title-next {
	margin: 18px 0 0;
	padding: 13px;
	background: rgba(255, 213, 79, 0.08);
	border: 1px solid rgba(255, 213, 79, 0.25);
	border-radius: 10px;
	color: #ffe082;
	font-weight: bold;
	text-align: center;
}

.title-complete {
	margin: 18px 0 0;
	padding: 13px;
	background: rgba(102, 255, 153, 0.08);
	border: 1px solid rgba(102, 255, 153, 0.3);
	border-radius: 10px;
	color: #7dffab;
	font-weight: bold;
	text-align: center;
}

.title-battle {
	background: linear-gradient(135deg, #8e2f2f, #d35400);
	color: white;
}

.title-growth {
	background: linear-gradient(135deg, #24733e, #2ecc71);
	color: white;
}

.title-collection {
	background: linear-gradient(135deg, #16645c, #1abc9c);
	color: white;
}

.title-book {
	background: linear-gradient(135deg, #6c3483, #9b59b6);
	color: white;
}

.title-gacha {
	background: linear-gradient(135deg, #8e5c13, #f39c12);
	color: white;
}

.title-none {
	background: linear-gradient(135deg, #555555, #888888);
	color: white;
}

.title-fire {
	background: linear-gradient(135deg, #a93226, #e74c3c);
	color: white;
}

.title-water {
	background: linear-gradient(135deg, #21618c, #3498db);
	color: white;
}

.title-grass {
	background: linear-gradient(135deg, #1e8449, #27ae60);
	color: white;
}

.title-rank {
	background: linear-gradient(135deg, #7d6608, #d4ac0d);
	color: white;
}

.title-locked {
	background: linear-gradient(135deg, #444444, #666666);
	color: #dddddd;
}

.title-legend {
	background: linear-gradient(135deg, #6c4a00, #ffd54f, #8a6200);
	border-color: #ffe082;
	color: #241900;
	text-shadow: 0 1px 1px rgba(255, 255, 255, 0.35);
	box-shadow: 0 0 14px rgba(255, 213, 79, 0.4), inset 0 1px 0
		rgba(255, 255, 255, 0.45);
}

.button-area {
	margin-top: 30px;
	display: flex;
	justify-content: center;
	align-items: center;
	gap: 15px;
	flex-wrap: wrap;
}

.button-area form {
	margin: 0;
}

.button {
	display: inline-block;
	padding: 14px 28px;
	border: none;
	border-radius: 12px;
	font-size: 16px;
	font-weight: bold;
	cursor: pointer;
	text-decoration: none;
	color: white;
	transition: filter .2s, transform .2s;
}

.button:hover {
	filter: brightness(1.1);
	transform: translateY(-2px);
}

.skill-button {
	background: #8e44ad;
}

.top-button {
	background: #2ecc71;
}

.logout-button {
	background: #e74c3c;
}

@media screen and (max-width: 700px) {
	body {
		padding: 15px;
	}
	.page-title {
		font-size: 32px;
	}
	.player-name {
		font-size: 28px;
	}
	.gold {
		font-size: 20px;
	}
	.grid {
		grid-template-columns: 1fr;
	}
	.title-dropdown summary {
		align-items: flex-start;
		flex-wrap: wrap;
	}
	.title-category {
		width: calc(100% - 35px);
	}
	.title-current {
		width: 100%;
		margin-left: 28px;
	}
	.title-detail-row {
		flex-direction: column;
		gap: 4px;
	}
	.title-detail-value {
		text-align: left;
	}
}
</style>

</head>

<body>

	<div class="container">

		<div class="page-title">マイページ</div>

		<div class="profile-card">

			<div class="player-name">
				<c:out value="${loginPlayer.playerName}" />
			</div>

			<div class="gold">
				所持ゴールド：
				<c:out value="${loginPlayer.gold}" />
				G
			</div>

		</div>

		<div class="grid">

			<div class="section">

				<h2>戦績</h2>

				<div class="info-row">
					<span class="label">総勝利数</span>
					<span class="value"><c:out value="${winCount}" /></span>
				</div>

				<div class="info-row">
					<span class="label">総対戦数</span>
					<span class="value"><c:out value="${battleCount}" /></span>
				</div>

				<div class="info-row">
					<span class="label">勝率</span>
					<span class="value"><c:out value="${winRate}" />%</span>
				</div>

			</div>

			<div class="section">

				<h2>モンスター情報</h2>

				<div class="info-row">
					<span class="label">所持数</span>
					<span class="value"><c:out value="${monsterCount}" /></span>
				</div>

				<div class="info-row">
					<span class="label">最高レベル</span>
					<span class="value">Lv.<c:out value="${maxLevel}" /></span>
				</div>

				<div class="info-row">
					<span class="label">平均レベル</span>
					<span class="value">
						Lv.<c:out value="${averageLevel}" />
					</span>
				</div>

			</div>

			<div class="section">

				<h2>図鑑</h2>

				<div class="info-row">
					<span class="label">登録数</span>
					<span class="value">
						<c:out value="${discoveryCount}" />/192
					</span>
				</div>

			</div>

			<div class="section">

				<h2>ガチャ</h2>

				<div class="info-row">
					<span class="label">総ガチャ回数</span>
					<span class="value"><c:out value="${gachaCount}" /></span>
				</div>

			</div>

			<div class="section">

				<h2>プレイヤースキル</h2>

				<c:choose>

					<c:when test="${not empty currentSkill}">

						<div class="info-row">
							<span class="label">現在のスキル</span>
							<span class="value">
								<c:out value="${currentSkill.skillName}" />
							</span>
						</div>

						<div class="info-row">
							<span class="label">効果</span>
							<span class="value">
								<c:out value="${currentSkill.skillEffect}" />
							</span>
						</div>

					</c:when>

					<c:otherwise>

						<div class="info-row">
							<span class="label">現在のスキル</span>
							<span class="value">未設定</span>
						</div>

						<div class="info-row">
							<span class="label">効果</span>
							<span class="value">－</span>
						</div>

					</c:otherwise>

				</c:choose>

				<div class="skill-action">

					<a class="button skill-button"
						href="${contextPath}/SkillChangeServlet">変更する</a>

				</div>

			</div>

			<div class="section">

				<h2>属性分布</h2>

				<div class="info-row">
					<span>無属性</span>
					<span><c:out value="${noneCount}" /></span>
				</div>

				<div class="info-row">
					<span>火属性</span>
					<span><c:out value="${fireCount}" /></span>
				</div>

				<div class="info-row">
					<span>水属性</span>
					<span><c:out value="${waterCount}" /></span>
				</div>

				<div class="info-row">
					<span>草属性</span>
					<span><c:out value="${grassCount}" /></span>
				</div>

			</div>

			<div class="section">

				<h2>ランク分布</h2>

				<div class="info-row">
					<span>★1</span>
					<span><c:out value="${rank1Count}" /></span>
				</div>

				<div class="info-row">
					<span>★2</span>
					<span><c:out value="${rank2Count}" /></span>
				</div>

				<div class="info-row">
					<span>★3</span>
					<span><c:out value="${rank3Count}" /></span>
				</div>

				<div class="info-row">
					<span>★4</span>
					<span><c:out value="${rank4Count}" /></span>
				</div>

				<div class="info-row">
					<span>★5</span>
					<span><c:out value="${rank5Count}" /></span>
				</div>

			</div>

		</div>

		<div class="section title-section">

			<h2>称号・実績</h2>

			<p class="title-intro">
				各カテゴリで現在到達している最高称号を表示しています。
				項目を開くと現在の記録と次の称号を確認できます。
			</p>

			<details class="title-dropdown">

				<summary>

					<span class="title-category">バトル</span>
					<span class="title-current ${battleClass}">
						<c:out value="${battleTitle}" />
					</span>

				</summary>

				<div class="title-dropdown-content">

					<div class="title-main">

						<div class="title-badge ${battleClass}">
							<c:out value="${battleTitle}" />
						</div>

						<div class="title-detail-grid">

							<div class="title-detail-row">
								<span class="title-detail-label">総勝利数</span>
								<span class="title-detail-value">
									<c:out value="${winCount}" />勝
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">総対戦数</span>
								<span class="title-detail-value">
									<c:out value="${battleCount}" />戦
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">勝率</span>
								<span class="title-detail-value">
									<c:out value="${winRate}" />%
								</span>
							</div>

						</div>

						<c:choose>

							<c:when test="${winCount >= 200}">
								<p class="title-complete">バトル称号コンプリート</p>
							</c:when>

							<c:when test="${winCount >= 100}">
								<p class="title-next">
									次の称号：戦場の伝説 あと<c:out value="${200 - winCount}" />勝
								</p>
							</c:when>

							<c:when test="${winCount >= 50}">
								<p class="title-next">
									次の称号：バトルマスター あと<c:out value="${100 - winCount}" />勝
								</p>
							</c:when>

							<c:when test="${winCount >= 10}">
								<p class="title-next">
									次の称号：百戦錬磨 あと<c:out value="${50 - winCount}" />勝
								</p>
							</c:when>

							<c:when test="${winCount >= 1}">
								<p class="title-next">
									次の称号：勝利を知る者 あと<c:out value="${10 - winCount}" />勝
								</p>
							</c:when>

							<c:otherwise>
								<p class="title-next">次の称号：初勝利 バトルで1勝する</p>
							</c:otherwise>

						</c:choose>

					</div>

				</div>

			</details>

			<details class="title-dropdown">

				<summary>

					<span class="title-category">育成</span>
					<span class="title-current ${growthClass}">
						<c:out value="${growthTitle}" />
					</span>

				</summary>

				<div class="title-dropdown-content">

					<div class="title-main">

						<div class="title-badge ${growthClass}">
							<c:out value="${growthTitle}" />
						</div>

						<div class="title-detail-grid">

							<div class="title-detail-row">
								<span class="title-detail-label">最高レベル</span>
								<span class="title-detail-value">
									Lv.<c:out value="${maxLevel}" />
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">平均レベル</span>
								<span class="title-detail-value">
									Lv.<c:out value="${averageLevel}" />
								</span>
							</div>

						</div>

						<c:choose>

							<c:when test="${maxLevel >= 100}">
								<p class="title-complete">育成称号コンプリート</p>
							</c:when>

							<c:when test="${averageLevelNumber >= 50.0}">
								<p class="title-next">
									次の称号：育成マスター 最高Lv100まであと<c:out value="${100 - maxLevel}" />
								</p>
							</c:when>

							<c:when test="${maxLevel >= 50}">
								<p class="title-next">
									次の称号：精鋭育成家 平均Lv50まであと
									<fmt:formatNumber value="${50 - averageLevelNumber}"
										maxFractionDigits="1" />
								</p>
							</c:when>

							<c:when test="${averageLevelNumber >= 20.0}">
								<p class="title-next">
									次の称号：熟練トレーナー 最高Lv50まであと<c:out value="${50 - maxLevel}" />
								</p>
							</c:when>

							<c:when test="${maxLevel >= 10}">
								<p class="title-next">
									次の称号：育成好き 平均Lv20まであと
									<fmt:formatNumber value="${20 - averageLevelNumber}"
										maxFractionDigits="1" />
								</p>
							</c:when>

							<c:otherwise>
								<p class="title-next">
									次の称号：育成の第一歩 最高Lv10まであと<c:out value="${10 - maxLevel}" />
								</p>
							</c:otherwise>

						</c:choose>

					</div>

				</div>

			</details>

			<details class="title-dropdown">

				<summary>

					<span class="title-category">モンスター収集</span>
					<span class="title-current ${collectionClass}">
						<c:out value="${collectionTitle}" />
					</span>

				</summary>

				<div class="title-dropdown-content">

					<div class="title-main">

						<div class="title-badge ${collectionClass}">
							<c:out value="${collectionTitle}" />
						</div>

						<div class="title-detail-grid">

							<div class="title-detail-row">
								<span class="title-detail-label">所持モンスター数</span>
								<span class="title-detail-value">
									<c:out value="${monsterCount}" />体
								</span>
							</div>

						</div>

						<c:choose>

							<c:when test="${monsterCount >= 100}">
								<p class="title-complete">収集称号コンプリート</p>
							</c:when>

							<c:when test="${monsterCount >= 50}">
								<p class="title-next">
									次の称号：モンスター軍団 あと<c:out value="${100 - monsterCount}" />体
								</p>
							</c:when>

							<c:when test="${monsterCount >= 10}">
								<p class="title-next">
									次の称号：モンスター部隊 あと<c:out value="${50 - monsterCount}" />体
								</p>
							</c:when>

							<c:otherwise>
								<p class="title-next">
									次の称号：仲間集め あと<c:out value="${10 - monsterCount}" />体
								</p>
							</c:otherwise>

						</c:choose>

					</div>

				</div>

			</details>

			<details class="title-dropdown">

				<summary>

					<span class="title-category">図鑑</span>
					<span class="title-current ${bookClass}">
						<c:out value="${bookTitle}" />
					</span>

				</summary>

				<div class="title-dropdown-content">

					<div class="title-main">

						<div class="title-badge ${bookClass}">
							<c:out value="${bookTitle}" />
						</div>

						<div class="title-detail-grid">

							<div class="title-detail-row">
								<span class="title-detail-label">図鑑登録数</span>
								<span class="title-detail-value">
									<c:out value="${discoveryCount}" />/192
								</span>
							</div>

						</div>

						<c:choose>

							<c:when test="${discoveryCount >= 192}">
								<p class="title-complete">図鑑称号コンプリート</p>
							</c:when>

							<c:when test="${discoveryCount >= 144}">
								<p class="title-next">
									次の称号：図鑑コレクター あと<c:out value="${192 - discoveryCount}" />体
								</p>
							</c:when>

							<c:when test="${discoveryCount >= 96}">
								<p class="title-next">
									次の称号：大図鑑家 あと<c:out value="${144 - discoveryCount}" />体
								</p>
							</c:when>

							<c:when test="${discoveryCount >= 48}">
								<p class="title-next">
									次の称号：図鑑ハーフマスター あと<c:out value="${96 - discoveryCount}" />体
								</p>
							</c:when>

							<c:when test="${discoveryCount >= 24}">
								<p class="title-next">
									次の称号：モンスター研究者 あと<c:out value="${48 - discoveryCount}" />体
								</p>
							</c:when>

							<c:when test="${discoveryCount >= 1}">
								<p class="title-next">
									次の称号：図鑑見習い あと<c:out value="${24 - discoveryCount}" />体
								</p>
							</c:when>

							<c:otherwise>
								<p class="title-next">次の称号：第一発見者 モンスターを1体発見する</p>
							</c:otherwise>

						</c:choose>

					</div>

				</div>

			</details>

			<details class="title-dropdown">

				<summary>

					<span class="title-category">ガチャ</span>
					<span class="title-current ${gachaClass}">
						<c:out value="${gachaTitle}" />
					</span>

				</summary>

				<div class="title-dropdown-content">

					<div class="title-main">

						<div class="title-badge ${gachaClass}">
							<c:out value="${gachaTitle}" />
						</div>

						<div class="title-detail-grid">

							<div class="title-detail-row">
								<span class="title-detail-label">総ガチャ回数</span>
								<span class="title-detail-value">
									<c:out value="${gachaCount}" />回
								</span>
							</div>

						</div>

						<c:choose>

							<c:when test="${gachaCount >= 300}">
								<p class="title-complete">ガチャ称号コンプリート</p>
							</c:when>

							<c:when test="${gachaCount >= 100}">
								<p class="title-next">
									次の称号：運命の召喚士 あと<c:out value="${300 - gachaCount}" />回
								</p>
							</c:when>

							<c:when test="${gachaCount >= 50}">
								<p class="title-next">
									次の称号：ガチャマスター あと<c:out value="${100 - gachaCount}" />回
								</p>
							</c:when>

							<c:when test="${gachaCount >= 10}">
								<p class="title-next">
									次の称号：召喚の達人 あと<c:out value="${50 - gachaCount}" />回
								</p>
							</c:when>

							<c:when test="${gachaCount >= 1}">
								<p class="title-next">
									次の称号：ガチャ愛好家 あと<c:out value="${10 - gachaCount}" />回
								</p>
							</c:when>

							<c:otherwise>
								<p class="title-next">次の称号：初召喚 ガチャを1回引く</p>
							</c:otherwise>

						</c:choose>

					</div>

				</div>

			</details>

			<details class="title-dropdown">

				<summary>

					<span class="title-category">属性</span>
					<span class="title-current ${elementClass}">
						<c:out value="${elementTitle}" />
					</span>

				</summary>

				<div class="title-dropdown-content">

					<div class="title-main">

						<div class="title-badge ${elementClass}">
							<c:out value="${elementTitle}" />
						</div>

						<div class="title-detail-grid">

							<div class="title-detail-row">
								<span class="title-detail-label">無属性</span>
								<span class="title-detail-value">
									<c:out value="${noneCount}" />体
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">火属性</span>
								<span class="title-detail-value">
									<c:out value="${fireCount}" />体
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">水属性</span>
								<span class="title-detail-value">
									<c:out value="${waterCount}" />体
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">草属性</span>
								<span class="title-detail-value">
									<c:out value="${grassCount}" />体
								</span>
							</div>

						</div>

						<c:choose>

							<c:when
								test="${noneCount >= 10
									and fireCount >= 10
									and waterCount >= 10
									and grassCount >= 10}">

								<p class="title-complete">属性称号コンプリート</p>

							</c:when>

							<c:when
								test="${noneCount >= 10
									or fireCount >= 10
									or waterCount >= 10
									or grassCount >= 10}">

								<p class="title-next">次の称号：四属性の調律者 すべての属性を10体以上所持する</p>

							</c:when>

							<c:otherwise>

								<p class="title-next">いずれかの属性を10体所持すると、属性称号を獲得できます</p>

							</c:otherwise>

						</c:choose>

					</div>

				</div>

			</details>

			<details class="title-dropdown">

				<summary>

					<span class="title-category">ランク</span>
					<span class="title-current ${rankClass}">
						<c:out value="${rankTitle}" />
					</span>

				</summary>

				<div class="title-dropdown-content">

					<div class="title-main">

						<div class="title-badge ${rankClass}">
							<c:out value="${rankTitle}" />
						</div>

						<div class="title-detail-grid">

							<div class="title-detail-row">
								<span class="title-detail-label">★1</span>
								<span class="title-detail-value">
									<c:out value="${rank1Count}" />体
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">★2</span>
								<span class="title-detail-value">
									<c:out value="${rank2Count}" />体
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">★3</span>
								<span class="title-detail-value">
									<c:out value="${rank3Count}" />体
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">★4</span>
								<span class="title-detail-value">
									<c:out value="${rank4Count}" />体
								</span>
							</div>

							<div class="title-detail-row">
								<span class="title-detail-label">★5</span>
								<span class="title-detail-value">
									<c:out value="${rank5Count}" />体
								</span>
							</div>

						</div>

						<c:choose>

							<c:when test="${rank5Count >= 10}">
								<p class="title-complete">ランク称号コンプリート</p>
							</c:when>

							<c:when test="${rank5Count >= 5}">
								<p class="title-next">
									次の称号：伝説を従える者 ★5をあと<c:out value="${10 - rank5Count}" />体
								</p>
							</c:when>

							<c:when
								test="${rank1Count >= 1
									and rank2Count >= 1
									and rank3Count >= 1
									and rank4Count >= 1
									and rank5Count >= 1}">

								<p class="title-next">
									次の称号：星五コレクター ★5をあと<c:out value="${5 - rank5Count}" />体
								</p>

							</c:when>

							<c:when test="${rank5Count >= 1}">
								<p class="title-next">
									次の称号：星五コレクター ★5をあと<c:out value="${5 - rank5Count}" />体
								</p>
							</c:when>

							<c:when test="${rank4Count >= 1}">
								<p class="title-next">次の称号：伝説との邂逅 ★5モンスターを1体所持する</p>
							</c:when>

							<c:when test="${rank3Count >= 1}">
								<p class="title-next">次の称号：高位モンスター使い ★4モンスターを1体所持する</p>
							</c:when>

							<c:otherwise>
								<p class="title-next">次の称号：中級モンスター使い ★3モンスターを1体所持する</p>
							</c:otherwise>

						</c:choose>

					</div>

				</div>

			</details>

		</div>

		<div class="button-area">

			<a class="button top-button" href="${contextPath}/TopServlet">
				トップへ戻る
			</a>

			<form action="${contextPath}/LogoutServlet" method="post">

				<button class="button logout-button" type="submit">ログアウト</button>

			</form>

		</div>

	</div>

</body>

</html>
