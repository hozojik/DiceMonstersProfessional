<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>対戦相手選択</title>

<style>
body {
	margin: 0;
	padding: 30px;
	background:
		linear-gradient(rgba(0, 0, 0, .35), rgba(0, 0, 0, .35)),
		url("${pageContext.request.contextPath}/images/loginRegisterDesign/default.png");
	background-size: cover;
	background-position: center;
	background-repeat: no-repeat;
	background-attachment: fixed;
	font-family: sans-serif;
	color: white;
	min-height: 100vh;
}

h1 {
	text-align: center;
	margin-bottom: 20px;
}

.nav {
	text-align: center;
	margin-bottom: 25px;
}

.nav a {
	color: white;
	text-decoration: none;
	font-size: 18px;
	font-weight: bold;
}

.nav a:hover {
	text-decoration: underline;
}

.search-box {
	width: 600px;
	margin: 0 auto 20px auto;
	padding: 15px;
	background: rgba(0, 0, 0, 0.45);
	border-radius: 10px;
	text-align: center;
	box-sizing: border-box;
}

.search-box input[type="text"] {
	width: 65%;
	padding: 10px;
	border-radius: 5px;
	border: none;
	font-size: 16px;
	box-sizing: border-box;
}

.search-box button {
	margin-left: 8px;
}

.reset-link {
	display: inline-block;
	margin-left: 8px;
	color: white;
	text-decoration: none;
	font-size: 14px;
}

.reset-link:hover {
	text-decoration: underline;
}

.count-text {
	text-align: center;
	margin-bottom: 10px;
	font-size: 15px;
	color: #eee;
}

.list-container {
	width: 600px;
	margin: 0 auto;
	background: rgba(255, 255, 255, 0.2);
	border-radius: 10px;
	padding: 20px;
	box-sizing: border-box;
}

.player-item {
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 15px 0;
	border-bottom: 1px solid rgba(255, 255, 255, 0.3);
}

.player-item:last-child {
	border-bottom: none;
}

.player-name {
	font-size: 18px;
	font-weight: bold;
}

.battle-form {
	margin: 0;
}

button {
	padding: 8px 16px;
	border: none;
	border-radius: 5px;
	background-color: #4CAF50;
	color: white;
	cursor: pointer;
	font-weight: bold;
}

button:hover {
	opacity: 0.9;
}

.empty-message {
	text-align: center;
	padding: 25px;
	font-size: 18px;
	color: #fff;
}

.pagination {
	text-align: center;
	margin-top: 25px;
}

.pagination a,
.pagination span {
	display: inline-block;
	margin: 0 5px;
	padding: 8px 14px;
	border-radius: 5px;
	background: rgba(0, 0, 0, 0.55);
	color: white;
	text-decoration: none;
	font-weight: bold;
}

.pagination a:hover {
	background: rgba(76, 175, 80, 0.8);
}

.pagination .current {
	background: #4CAF50;
}

.pagination .disabled {
	opacity: 0.4;
}
</style>
</head>

<body>

	<h1>対戦相手選択</h1>

	<div class="nav">
		<a href="${pageContext.request.contextPath}/TopServlet">TOPへ戻る</a>
	</div>

	<div class="search-box">
		<form action="${pageContext.request.contextPath}/BattlePlayerServlet"
			method="get">

			<input type="hidden" name="page" value="1">

			<input type="text"
				name="playerName"
				value="${playerName}"
				placeholder="プレイヤー名で検索">

			<button type="submit">検索</button>

			<a class="reset-link"
				href="${pageContext.request.contextPath}/BattlePlayerServlet">
				リセット
			</a>
		</form>
	</div>

	<c:if test="${not empty totalCount}">
		<div class="count-text">
			検索結果：${totalCount}件
		</div>
	</c:if>

	<div class="list-container">

		<c:choose>

			<c:when test="${empty playerList}">
				<div class="empty-message">
					対戦できるプレイヤーがいません。
				</div>
			</c:when>

			<c:otherwise>
				<c:forEach var="player" items="${playerList}">
					<div class="player-item">

						<span class="player-name">
							プレイヤー名：${player.playerName}
						</span>

						<form class="battle-form"
							action="${pageContext.request.contextPath}/BattleMonsterSelectServlet"
							method="get">

							<input type="hidden"
								name="enemyPlayerId"
								value="${player.playerId}">

							<button type="submit">戦う</button>
						</form>

					</div>
				</c:forEach>
			</c:otherwise>

		</c:choose>

	</div>

	<div class="pagination">

		<c:choose>
			<c:when test="${page > 1}">
				<c:url var="prevUrl" value="/BattlePlayerServlet">
					<c:param name="page" value="${page - 1}" />
					<c:param name="playerName" value="${playerName}" />
				</c:url>

				<a href="${prevUrl}">前へ</a>
			</c:when>

			<c:otherwise>
				<span class="disabled">前へ</span>
			</c:otherwise>
		</c:choose>

		<span class="current">
			${page} / ${totalPages}
		</span>

		<c:choose>
			<c:when test="${page < totalPages}">
				<c:url var="nextUrl" value="/BattlePlayerServlet">
					<c:param name="page" value="${page + 1}" />
					<c:param name="playerName" value="${playerName}" />
				</c:url>

				<a href="${nextUrl}">次へ</a>
			</c:when>

			<c:otherwise>
				<span class="disabled">次へ</span>
			</c:otherwise>
		</c:choose>

	</div>

</body>
</html>