<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>バトル結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/battleResult.css">
</head>

<body>

	<c:set var="isVictory" value="${battleSession.playerWin}" />

	<div class="result-screen">

		<div class="result-card ${isVictory ? 'victory' : 'defeat'}">

			<c:choose>
				<c:when test="${isVictory}">
					<div class="result-title victory-title">✨ VICTORY ✨</div>
					<div class="result-subtitle victory-subtitle">勝利！</div>
					<p class="result-message">バトルに勝利しました！</p>
				</c:when>

				<c:otherwise>
					<div class="result-title defeat-title">💀 DEFEAT 💀</div>

					<c:choose>
						<c:when test="${battleSession.battlePhase == 'SURRENDER'}">
							<div class="result-subtitle defeat-subtitle">降参しました</div>
							<p class="result-message">敗北……</p>
						</c:when>

						<c:otherwise>
							<div class="result-subtitle defeat-subtitle">敗北……</div>
							<p class="result-message">モンスターは力尽きてしまった……</p>
						</c:otherwise>
					</c:choose>
				</c:otherwise>
			</c:choose>


			<div class="result-main-area">

				<!-- 自分モンスター -->
				<div class="monster-card player-card">

					<h2>自分のモンスター</h2>

					<img class="monster-img"
						src="${pageContext.request.contextPath}/images/monster/${battleSession.playerMonster.monster.monsterId}.png"
						alt="player">

					<div class="monster-info">
						<p class="monster-name">
							<c:out value="${battleSession.playerMonster.monster.monsterName}"/></p>

						<p>Lv. <c:out value="${battleSession.playerMonster.monster.level}"/></p>

						<div class="hp-bar">
							<div class="hp-fill"
								style="width:${battleSession.playerMonster.hp * 100 / battleSession.playerMonster.maxHp}%;">
							</div>
						</div>

						<p>HP <c:out value="${battleSession.playerMonster.hp}"/> /
							<c:out value="${battleSession.playerMonster.maxHp}"/></p>
					</div>

				</div>


				<!-- 中央リザルト -->
				<div class="center-result">

					<c:choose>

						<c:when test="${isVictory}">

							<div class="reward-area">

								<div class="reward-box">
									<div class="reward-label">EXP</div>
									<div class="reward-value">
										+<c:out value="${battleSession.battleResult.exp}"/></div>
								</div>

								<div class="reward-box">
									<div class="reward-label">GOLD</div>
									<div class="reward-value">
										+<c:out value="${battleSession.battleResult.gold}"/>G</div>
								</div>

							</div>


							<c:if test="${battleSession.battleResult.levelUp}">
								<div class="levelup-box">
									<div class="levelup-title">✨ レベルアップ！ ✨</div>

									<div class="levelup-text">
										Lv.<c:out value="${battleSession.battleResult.beforeLevel}"/> →
										Lv.<c:out value="${battleSession.battleResult.afterLevel}"/></div>
								</div>
							</c:if>


							<div class="drop-box">
								<h2>ドロップアイテム</h2>

								<c:choose>
									<c:when test="${empty battleSession.battleResult.dropItemList}">
										<p class="no-drop">なし</p>
									</c:when>

									<c:otherwise>
										<ul>
											<c:forEach var="item"
												items="${battleSession.battleResult.dropItemList}">
												<li>🎁 <c:out value="${item.itemName}"/> × <c:out value="${item.amount}"/></li>
											</c:forEach>
										</ul>
									</c:otherwise>
								</c:choose>
							</div>

						</c:when>


						<c:otherwise>

							<div class="defeat-advice">
								<div class="sword-icon">⚔</div>
								<p>
									報酬はありません。<br> 次は装備やスキルを整えて<br> 再挑戦しよう。
								</p>
							</div>

						</c:otherwise>

					</c:choose>

				</div>


				<!-- 敵モンスター -->
				<div class="monster-card enemy-card">

					<h2>敵モンスター</h2>

					<img class="monster-img"
						src="${pageContext.request.contextPath}/images/monster/${battleSession.enemyMonster.monster.monsterId}.png"
						alt="enemy">

					<div class="monster-info">
						<p class="monster-name">
							<c:out value="${battleSession.enemyMonster.monster.monsterName}"/></p>

						<p>Lv. <c:out value="${battleSession.enemyMonster.monster.level}"/></p>

						<div class="hp-bar">
							<div class="hp-fill"
								style="width:${battleSession.enemyMonster.hp * 100 / battleSession.enemyMonster.maxHp}%;">
							</div>
						</div>

						<p>HP <c:out value="${battleSession.enemyMonster.hp}"/> /
							<c:out value="${battleSession.enemyMonster.maxHp}"/></p>
					</div>

				</div>

			</div>


			<div class="button-area">

<!--				<form action="BattleTopServlet" method="get">-->
<!--					<button class="main-button" type="submit">もう一度バトル</button>-->
<!--				</form>-->

<!--				<form action="BattleTopServlet" method="get">-->
<!--					<button class="sub-button" type="submit">モンスター選択へ戻る</button>-->
<!--				</form>-->

				<form action="TopServlet" method="get">
					<button class="sub-button" type="submit">トップへ戻る</button>
				</form>

			</div>

		</div>

	</div>

</body>
</html>