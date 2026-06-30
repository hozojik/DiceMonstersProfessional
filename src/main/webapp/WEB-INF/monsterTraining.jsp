<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="monsterDetailUrl" value="/MonsterDetailServlet">
	<c:param name="monsterBoxId" value="${monster.monsterBoxId}" />
</c:url>

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>モンスター育成</title>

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
	min-height: 100vh;
}

.common-container {
	width: 600px;
	margin: 0 auto;
	background: rgba(255, 255, 255, 0.2);
	border: 1px solid rgba(255, 255, 255, 0.3);
	border-radius: 15px;
	padding: 25px;
	box-shadow: 0 4px 15px rgba(0, 0, 0, 0.3);
	text-align: center;
}

.monster-name {
	font-size: 28px;
	font-weight: bold;
	margin-bottom: 20px;
}

.status-box {
	background: rgba(0, 0, 0, 0.2);
	border-radius: 10px;
	padding: 15px;
	margin-bottom: 20px;
	text-align: left;
}

.status-row {
	display: flex;
	justify-content: space-between;
	padding: 6px 0;
	border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.exp-area {
	margin: 20px 0;
}

progress {
	width: 100%;
	height: 20px;
	margin: 10px 0;
}

.training-box {
	border: 1px solid rgba(255, 255, 255, 0.3);
	padding: 15px;
	margin: 15px auto;
	border-radius: 10px;
	background: rgba(255, 255, 255, 0.1);
}

button {
	padding: 10px 20px;
	font-size: 16px;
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

.back-link {
	margin-top: 20px;
}

.back-link a {
	color: white;
	text-decoration: none;
	font-size: 16px;
}
</style>
</head>

<body>

	<div class="common-container">

		<div class="monster-name">
			育成：
			<c:out value="${monster.monsterName}" />
		</div>

		<c:if test="${not empty successMsg}">
			<p style="color: #00ff00; font-weight: bold;">
				<c:out value="${successMsg}" />
			</p>
		</c:if>

		<c:if test="${not empty errorMsg}">
			<p style="color: #ff6666; font-weight: bold;">
				<c:out value="${errorMsg}" />
			</p>
		</c:if>

		<div class="status-box">

			<div class="status-row">
				<span>ランク</span> <span>★<c:out value="${monster.rank}" /></span>
			</div>

			<div class="status-row">
				<span>属性</span> <span><c:out value="${monster.element}" /></span>
			</div>

			<div class="status-row">
				<span>レベル</span> <span><c:out value="${monster.level}" /> /
					100</span>
			</div>

			<div class="status-row">
				<span>HP</span> <span><c:out value="${monster.maxHp}" /></span>
			</div>

			<div class="status-row">
				<span>攻撃力</span> <span><c:out value="${monster.attack}" /></span>
			</div>

			<div class="exp-area">

				<c:choose>

					<c:when test="${monster.level >= 100}">
						<p>経験値：MAX</p>
						<progress value="1" max="1"></progress>
					</c:when>

					<c:otherwise>
						<p>
							経験値：
							<c:out value="${monster.exp}" />
							/
							<c:out value="${monster.maxExp}" />
						</p>

						<progress value="<c:out value='${monster.exp}' />"
							max="<c:out value='${monster.maxExp}' />"> </progress>

						<p>
							次レベルまで：
							<c:out value="${monster.maxExp - monster.exp}" />
						</p>
					</c:otherwise>

				</c:choose>

			</div>

		</div>

		<c:if test="${monster.level < 100}">

			<div class="training-box">

				<h3>タップ育成</h3>

				<form
					action="${pageContext.request.contextPath}/MonsterTrainingServlet"
					method="post">

					<input type="hidden" name="trainingCsrfToken"
						value="<c:out value='${trainingCsrfToken}' />"> <input
						type="hidden" name="monsterBoxId"
						value="<c:out value='${monster.monsterBoxId}' />"> <input
						type="hidden" name="itemId" value="0">

					<button type="submit">タップ！</button>

				</form>

			</div>

			<div class="training-box">

				<h3>アイテム育成</h3>

				<c:choose>

					<c:when test="${empty itemList}">
						<p>使用できるアイテムがありません</p>
					</c:when>

					<c:otherwise>

						<form
							action="${pageContext.request.contextPath}/MonsterTrainingServlet"
							method="post">

							<input type="hidden" name="trainingCsrfToken"
								value="<c:out value='${trainingCsrfToken}' />"> <input
								type="hidden" name="monsterBoxId"
								value="<c:out value='${monster.monsterBoxId}' />"> <select
								name="itemId" style="padding: 8px; border-radius: 5px;"
								aria-label="使用する育成アイテム">

								<c:forEach var="trainingItem" items="${itemList}">
									<option value="<c:out value='${trainingItem.itemID}' />"><c:out
											value="${trainingItem.itemName}" /> （所持：
										<c:out value="${trainingItem.itemAmount}" />個 EXP：
										<c:out value="${trainingItem.itemExp}" />）
									</option>
								</c:forEach>

							</select> <input type="number" name="quantity" value="1" min="1"
								style="width: 50px; padding: 8px; border-radius: 5px;"
								aria-label="使用個数"> <br> <br>

							<button type="submit">アイテムで育成</button>

						</form>

					</c:otherwise>

				</c:choose>

			</div>

		</c:if>

		<div class="back-link">
			<a href="<c:out value='${monsterDetailUrl}' />"> ← 詳細画面へ戻る </a>
		</div>

	</div>

</body>

</html>
