<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="backgroundImageUrl"
	value="/images/loginRegisterDesign/default.png" />

<c:url var="totalRankingUrl" value="/RankingServlet">
	<c:param name="type" value="total" />
</c:url>

<c:url var="monthlyRankingUrl" value="/RankingServlet">
	<c:param name="type" value="monthly" />
</c:url>

<c:url var="weeklyRankingUrl" value="/RankingServlet">
	<c:param name="type" value="weekly" />
</c:url>

<c:url var="topServletUrl" value="/TopServlet" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>ランキング</title>

<style>
body {
	margin: 0;
	padding: 30px;
	background: linear-gradient(rgba(0, 0, 0, .35), rgba(0, 0, 0, .35)),
		url("<c:out value='${backgroundImageUrl}' />");
	background-size: cover;
	background-position: center;
	background-repeat: no-repeat;
	background-attachment: fixed;
	font-family: sans-serif;
	color: white;
}

.container {
	max-width: 1000px;
	margin: auto;
}

.page-title {
	text-align: center;
	font-size: 42px;
	font-weight: bold;
	color: #ffd54f;
	margin-bottom: 30px;
}

/* ---------- タブ ---------- */
.tabs {
	display: flex;
	justify-content: center;
	margin-bottom: 30px;
	background: linear-gradient(180deg, rgba(45, 45, 45, .95),
		rgba(20, 20, 20, .95));
	border: 2px solid #c89f3d;
	border-radius: 16px;
	overflow: hidden;
}

.tabs a {
	flex: 1;
	text-align: center;
	padding: 16px;
	text-decoration: none;
	font-weight: bold;
	color: white;
	transition: .2s;
}

.tabs a:hover {
	background: rgba(255, 215, 0, .15);
}

.tabs a.active {
	background: #c89f3d;
	color: black;
}

/* ---------- ランキング ---------- */
.rank-list {
	display: flex;
	flex-direction: column;
	gap: 15px;
}

.rank-card {
	background: linear-gradient(180deg, rgba(45, 45, 45, .95),
		rgba(20, 20, 20, .95));
	border: 2px solid #444;
	border-radius: 18px;
	padding: 20px;
}

.rank-card.gold {
	border-color: #ffd700;
}

.rank-card.silver {
	border-color: #c0c0c0;
}

.rank-card.bronze {
	border-color: #cd7f32;
}

.rank-row {
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.rank-left {
	display: flex;
	align-items: center;
	gap: 20px;
}

.rank-position {
	width: 70px;
	font-size: 28px;
	font-weight: bold;
	text-align: center;
}

.rank-player {
	font-size: 24px;
	font-weight: bold;
}

.rank-win {
	font-size: 24px;
	font-weight: bold;
	color: #ffd54f;
}

.no-data {
	text-align: center;
	font-size: 20px;
}

/* ---------- 戻る ---------- */
.button-area {
	margin-top: 35px;
	text-align: center;
}

.top-button {
	display: inline-block;
	padding: 14px 28px;
	border-radius: 12px;
	text-decoration: none;
	font-weight: bold;
	background: #2ecc71;
	color: white;
}

.top-button:hover {
	filter: brightness(1.1);
}

.rank-stats {
	display: flex;
	gap: 25px;
	align-items: center;
	font-size: 20px;
	font-weight: bold;
	color: #ffd54f;
}

.rank-stat {
	background: rgba(255, 215, 0, 0.08);
	padding: 8px 14px;
	border-radius: 10px;
	border: 1px solid rgba(255, 215, 0, 0.2);
}

@media ( max-width : 768px) {
	.rank-row {
		flex-direction: column;
		align-items: flex-start;
		gap: 15px;
	}
	.rank-stats {
		flex-wrap: wrap;
	}
}
</style>
</head>

<body>

	<div class="container">

		<div class="page-title">ランキング</div>

		<div class="tabs">

			<a href="<c:out value='${totalRankingUrl}' />"
				<c:if test="${type eq 'total' || empty type}">class="active"</c:if>>
				通算 </a> <a href="<c:out value='${monthlyRankingUrl}' />"
				<c:if test="${type eq 'monthly'}">class="active"</c:if>> 月間 </a> <a
				href="<c:out value='${weeklyRankingUrl}' />"
				<c:if test="${type eq 'weekly'}">class="active"</c:if>> 週間 </a>

		</div>

		<c:choose>

			<c:when test="${empty rankingList}">
				<div class="no-data">ランキングデータがありません</div>
			</c:when>

			<c:otherwise>

				<div class="rank-list">

					<c:forEach var="rankingPlayer" items="${rankingList}"
						varStatus="rankingStatus">

						<c:choose>
							<c:when test="${rankingStatus.index == 0}">
								<c:set var="rankCardClass" value="rank-card gold" />
							</c:when>

							<c:when test="${rankingStatus.index == 1}">
								<c:set var="rankCardClass" value="rank-card silver" />
							</c:when>

							<c:when test="${rankingStatus.index == 2}">
								<c:set var="rankCardClass" value="rank-card bronze" />
							</c:when>

							<c:otherwise>
								<c:set var="rankCardClass" value="rank-card" />
							</c:otherwise>
						</c:choose>

						<div class="<c:out value='${rankCardClass}' />">

							<div class="rank-row">

								<div class="rank-left">

									<div class="rank-position">

										<c:choose>
											<c:when test="${rankingStatus.index == 0}">
												🥇
											</c:when>

											<c:when test="${rankingStatus.index == 1}">
												🥈
											</c:when>

											<c:when test="${rankingStatus.index == 2}">
												🥉
											</c:when>

											<c:otherwise>
												<c:out value="${rankingStatus.index + 1}" />位
											</c:otherwise>
										</c:choose>

									</div>

									<div class="rank-player">
										<c:out value="${rankingPlayer.playerName}" />
									</div>

								</div>

								<div class="rank-stats">

									<div class="rank-stat">
										🏆
										<c:out value="${rankingPlayer.winCount}" />
										勝
									</div>

									<div class="rank-stat">
										⚔️
										<c:out value="${rankingPlayer.battleCount}" />
										戦
									</div>

									<div class="rank-stat">
										📈
										<c:out value="${rankingPlayer.winRate}" />
										%
									</div>

								</div>

							</div>

						</div>

					</c:forEach>

				</div>

			</c:otherwise>

		</c:choose>

		<div class="button-area">
			<a href="<c:out value='${topServletUrl}' />" class="top-button">
				トップへ戻る </a>
		</div>

	</div>

</body>

</html>
