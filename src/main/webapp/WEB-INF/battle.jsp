<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>バトル</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/battle.css">
</head>

<body>

	<div class="battle-screen">

		<div class="battle-title">BATTLE</div>

		<!-- 上：ステータス＋モンスター -->
		<div class="main-battle-area">

			<!-- 自分ステータス -->
			<div class="status-box player-status">
				<h2>
					<c:out value="${battleSession.playerMonster.monster.monsterName}" />
				</h2>

				<p>
					Lv.<c:out value="${battleSession.playerMonster.monster.level}" />
				</p>

				<p>
					属性：
					<span class="element-badge element-${battleSession.playerMonster.monster.elementId}">
						<c:out value="${battleSession.playerMonster.monster.element}" />
					</span>
				</p>

				<p>
					HP：
					<c:out value="${battleSession.playerMonster.hp}" />
					/
					<c:out value="${battleSession.playerMonster.maxHp}" />
				</p>

				<c:set var="playerHpRate"
					value="${battleSession.playerMonster.hp * 100 / battleSession.playerMonster.maxHp}" />

				<div class="hp-bar">
					<div class="hp-fill"
						style="
                        width:${playerHpRate}%;
                        background:
                        ${playerHpRate > 60 ? '#3bd65c'
                        : playerHpRate > 30 ? '#ffb020'
                        : '#ff4b4b'};
                    ">
					</div>
				</div>

				<p>
					AT：
					<c:out value="${battleSession.playerMonster.attack}" />
				</p>

				<p>
					スキル：
					<span title="${battleSession.playerMonster.monster.skillEffect}">
						<c:out value="${battleSession.playerMonster.monster.skillName}" />
						ⓘ
					</span>
				</p>

				<c:choose>
					<c:when test="${empty battleSession.playerMonster.monster.equipment_name}">
						<p>装備：なし</p>
					</c:when>

					<c:otherwise>
						<p>
							装備：
							<span title="${battleSession.playerMonster.monster.equipment_effect}">
								<c:out value="${battleSession.playerMonster.monster.equipment_name}" />
								ⓘ
							</span>
						</p>
					</c:otherwise>
				</c:choose>

				<p>
					状態：
					<c:choose>
						<c:when test="${battleSession.playerMonster.poison}">毒</c:when>
						<c:when test="${battleSession.playerMonster.freeze}">凍結</c:when>
						<c:otherwise>正常</c:otherwise>
					</c:choose>
				</p>
			</div>

			<!-- 自分画像 -->
			<img
				class="monster-img player-img
						${attackAnimation eq 'playerAttack' ? 'attack-lunge-right' : ''}
						${attackAnimation eq 'enemyAttack' ? 'damage-shake' : ''}
					"
				src="${pageContext.request.contextPath}/images/monster/${battleSession.playerMonster.monster.monsterId}.png"
				alt="player">

			<div class="vs-area">VS</div>

			<!-- 敵画像 -->
			<img
				class="monster-img enemy-img
						${attackAnimation eq 'enemyAttack' ? 'attack-lunge-left' : ''}
						${attackAnimation eq 'playerAttack' ? 'damage-shake' : ''}
					"
				src="${pageContext.request.contextPath}/images/monster/${battleSession.enemyMonster.monster.monsterId}.png"
				alt="enemy">

			<!-- 敵ステータス -->
			<div class="status-box enemy-status">
				<h2>
					<c:out value="${battleSession.enemyMonster.monster.monsterName}" />
				</h2>

				<p>
					Lv.<c:out value="${battleSession.enemyMonster.monster.level}" />
				</p>

				<p>
					属性：
					<span class="element-badge element-${battleSession.enemyMonster.monster.elementId}">
						<c:out value="${battleSession.enemyMonster.monster.element}" />
					</span>
				</p>

				<p>
					HP：
					<c:out value="${battleSession.enemyMonster.hp}" />
					/
					<c:out value="${battleSession.enemyMonster.maxHp}" />
				</p>

				<c:set var="enemyHpRate"
					value="${battleSession.enemyMonster.hp * 100 / battleSession.enemyMonster.maxHp}" />

				<div class="hp-bar">
					<div class="hp-fill"
						style="
                        width:${enemyHpRate}%;
                        background:
                        ${enemyHpRate > 60 ? '#3bd65c'
                        : enemyHpRate > 30 ? '#ffb020'
                        : '#ff4b4b'};
                    ">
					</div>
				</div>

				<p>
					AT：
					<c:out value="${battleSession.enemyMonster.attack}" />
				</p>

				<c:choose>
					<c:when test="${empty battleSession.enemyMonster.monster.equipment_name}">
						<p>装備：なし</p>
					</c:when>

					<c:otherwise>
						<p>
							装備：
							<span title="${battleSession.enemyMonster.monster.equipment_effect}">
								<c:out value="${battleSession.enemyMonster.monster.equipment_name}" />
								ⓘ
							</span>
						</p>
					</c:otherwise>
				</c:choose>

				<p>
					状態：
					<c:choose>
						<c:when test="${battleSession.enemyMonster.poison}">毒</c:when>
						<c:when test="${battleSession.enemyMonster.freeze}">凍結</c:when>
						<c:otherwise>正常</c:otherwise>
					</c:choose>
				</p>
			</div>

		</div>

		<!-- 技一覧 -->
		<div class="acts-area">

			<div class="acts-box player-acts">
				<h2>🎲 自分の技一覧</h2>

				<c:forEach var="act" items="${playerActs}">
					<div class="act-row" title="${act.actInfo}">
						<span class="dice-num player-dice-num">
							<c:out value="${act.dicePosition}" />
						</span>

						<span>
							<c:out value="${act.actName}" />
						</span>

						<span class="info-mark">ⓘ</span>
					</div>
				</c:forEach>
			</div>

			<div class="acts-box enemy-acts">
				<h2>🎲 敵の技一覧</h2>

				<c:forEach var="act" items="${enemyActs}">
					<div class="act-row" title="${act.actInfo}">
						<span class="dice-num enemy-dice-num">
							<c:out value="${act.dicePosition}" />
						</span>

						<span>
							<c:out value="${act.actName}" />
						</span>

						<span class="info-mark">ⓘ</span>
					</div>
				</c:forEach>
			</div>

		</div>

		<!-- サイコロエリア -->
		<div class="dice-area">

			<c:choose>

				<c:when test="${battleSession.battlePhase == 'FIRST_DICE'}">

					<h2>🎲 先攻ダイス</h2>

					<p>先攻を決めるためにサイコロを振ろう！</p>

					<img class="dice-roll-gif"
						src="${pageContext.request.contextPath}/images/dice/diceRoll.gif"
						alt="サイコロ">

				</c:when>

				<c:when test="${battleSession.battlePhase == 'FIRST_DICE_RESULT'}">

					<h2>🎲 先攻ダイス結果</h2>

					<div class="dice-result">

						<div class="dice-side">
							<span>あなた</span>

							<img class="dice-img player-dice-img"
								src="${pageContext.request.contextPath}/images/dice/${battleSession.playerDice}.jpeg"
								alt="あなたの先攻ダイス">

							<p>
								<c:out value="${battleSession.playerDice}" />
							</p>
						</div>

						<div class="dice-vs">VS</div>

						<div class="dice-side">
							<span>敵</span>

							<img class="dice-img enemy-dice-img"
								src="${pageContext.request.contextPath}/images/dice/${battleSession.enemyDice}b.jpeg"
								alt="敵の先攻ダイス">

							<p>
								<c:out value="${battleSession.enemyDice}" />
							</p>
						</div>

					</div>

					<div class="turn-message">
						<c:choose>
							<c:when test="${battleSession.playerTurn}">
								🔵 あなたが先攻！
							</c:when>
							<c:otherwise>
								🔴 敵が先攻！
							</c:otherwise>
						</c:choose>
					</div>

				</c:when>

				<c:when test="${battleSession.battlePhase == 'PLAYER_DICE_RESULT'}">

					<h2>🎲 あなたの行動ダイス</h2>

					<div class="dice-result">

						<div class="dice-side active-dice-side">
							<span>あなた</span>

							<img class="dice-img player-dice-img"
								src="${pageContext.request.contextPath}/images/dice/${battleSession.playerDice}.jpeg"
								alt="あなたの行動ダイス">

							<p>
								<c:out value="${battleSession.playerDice}" />
							</p>
						</div>

						<div class="dice-vs">→</div>

						<div class="dice-side wait-dice-side">
							<span>敵</span>
							<p>待機</p>
						</div>

					</div>

					<div class="turn-message">🔴 次は敵のターン</div>

				</c:when>

				<c:when test="${battleSession.battlePhase == 'ENEMY_DICE_RESULT'}">

					<h2>🎲 敵の行動ダイス</h2>

					<div class="dice-result">

						<div class="dice-side wait-dice-side">
							<span>あなた</span>
							<p>待機</p>
						</div>

						<div class="dice-vs">←</div>

						<div class="dice-side active-dice-side">
							<span>敵</span>

							<img class="dice-img enemy-dice-img"
								src="${pageContext.request.contextPath}/images/dice/${battleSession.enemyDice}b.jpeg"
								alt="敵の行動ダイス">

							<p>
								<c:out value="${battleSession.enemyDice}" />
							</p>
						</div>

					</div>

					<div class="turn-message">🔵 次はあなたのターン</div>

				</c:when>

			</c:choose>

		</div>

		<!-- 下：コマンド＋ログ -->
		<div class="bottom-area">

			<div class="command-box">
				<h2>コマンドを選択してください</h2>

				<c:choose>

					<c:when test="${battleSession.finished}">
						<h3>バトル終了</h3>

						<c:choose>
							<c:when test="${battleSession.pendingLog.size() > 0}">
								<form action="BattleServlet" method="post">
									<button class="command-btn next-btn" type="submit"
										name="action" value="nextTurn">次へ</button>
								</form>
							</c:when>

							<c:otherwise>
								<form action="BattleResultServlet" method="post">
									<button class="command-btn result-btn" type="submit">
										リザルトを見る
									</button>
								</form>
							</c:otherwise>
						</c:choose>
					</c:when>

					<c:when test="${!battleSession.firstDiceFinished}">
						<form action="BattleServlet" method="post">
							<button class="command-btn dice-btn" type="submit"
								name="action" value="firstDice">🎲 先攻ダイスを振る</button>
						</form>
					</c:when>

					<c:otherwise>
						<form action="BattleServlet" method="post" class="command-form">

							<c:choose>

								<c:when test="${battleSession.pendingLog.size() > 0}">
									<button class="command-btn next-btn" type="submit"
										name="action" value="nextTurn">次へ</button>
								</c:when>

								<c:when test="${battleSession.playerTurn}">

									<c:if test="${!battleSession.playerSkillUsed}">
										<button class="command-btn skill-btn" type="submit"
											name="action" value="skill">🔥 スキル発動</button>
									</c:if>

									<button class="command-btn attack-btn" type="submit"
										name="action" value="nextTurn">⚔ あなたの行動</button>

								</c:when>

								<c:otherwise>
									<button class="command-btn enemy-btn" type="submit"
										name="action" value="nextTurn">☠ 敵の行動</button>
								</c:otherwise>

							</c:choose>

						</form>
					</c:otherwise>

				</c:choose>

				<c:if test="${!battleSession.finished}">
					<form action="BattleServlet" method="post"
						onsubmit="return confirm('本当に降参しますか？');">

						<button class="command-btn surrender-btn" type="submit"
							name="action" value="surrender">🏳 降参する</button>

					</form>
				</c:if>

			</div>

			<div class="log-box">
				<h2>バトルログ</h2>

				<div class="latest-log">
					<c:choose>
						<c:when test="${not empty battleSession.battleLog}">
							<c:forEach var="log" items="${battleSession.battleLog}"
								varStatus="status">
								<c:if test="${status.last}">
									<b>
										<c:out value="${log}" escapeXml="false" />
									</b>
								</c:if>
							</c:forEach>
						</c:when>

						<c:otherwise>
							まだログはありません。
						</c:otherwise>
					</c:choose>
				</div>

				<div class="all-log">
					<c:forEach var="log" items="${battleSession.battleLog}">
						<div class="log-line">
							<c:out value="${log}" escapeXml="false" />
						</div>
					</c:forEach>
				</div>
			</div>

		</div>

	</div>

</body>
</html>