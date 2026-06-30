<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="monsterListCssUrl" value="/css/monsterList.css" />
<c:url var="currentMonsterImageUrl"
	value="/images/monster/${monster.monsterId}.png" />
<c:url var="questionImageUrl" value="/images/monster/question.png" />
<c:url var="monsterEvolutionServletUrl" value="/MonsterEvolutionServlet" />
<c:url var="monsterDetailServletUrl" value="/MonsterDetailServlet" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>進化確認</title>

<link rel="stylesheet" href="<c:out value='${monsterListCssUrl}' />">
</head>

<body class="evolution-page">

	<main class="evolution-confirm-container">

		<h1>進化確認</h1>

		<c:if test="${not empty errorMsg}">
			<div class="error-message">
				<c:out value="${errorMsg}" />
			</div>
		</c:if>

		<div class="evolution-monster-row">

			<div class="monster-card evolution-monster-card">

				<img src="<c:out value='${currentMonsterImageUrl}' />"
					alt="<c:out value='${monster.monsterName}' />">

				<div class="monster-name">
					<c:out value="${monster.monsterName}" />
				</div>

				<div class="monster-rank">
					★
					<c:out value="${monster.rank}" />
				</div>

			</div>

			<div class="evolution-arrow" aria-hidden="true">→</div>

			<div class="monster-card evolution-monster-card">

				<img src="<c:out value='${questionImageUrl}' />" alt="???">

				<div class="monster-name">？？？</div>

				<div class="monster-rank">
					★
					<c:out value="${nextRank}" />
				</div>

			</div>

		</div>

		<div class="evolution-status-box">

			<div class="evolution-status-row">
				<span class="evolution-status-label">属性</span> <span> <c:out
						value="${monster.element}" />
				</span>
			</div>

			<div class="evolution-status-row">
				<span class="evolution-status-label">性別</span> <span>？</span>
			</div>

			<div class="evolution-status-row">
				<span class="evolution-status-label">レベル</span> <span>1 / 100</span>
			</div>

			<div class="evolution-status-row">
				<span class="evolution-status-label">HP</span> <span>？</span>
			</div>

			<div class="evolution-status-row">
				<span class="evolution-status-label">攻撃力</span> <span>？</span>
			</div>

		</div>

		<div class="evolution-info">
			<p>
				進化石：
				<c:out value="${evolutionStoneCount}" />
				/
				<c:out value="${requiredItemCount}" />
			</p>
		</div>

		<p class="evolution-notice">※進化するとレベルは1に戻ります</p>

		<div class="evolution-button-area">

			<form action="${monsterEvolutionServletUrl}" method="post"
				onsubmit="return confirmEvolution();">

				<input type="hidden" name="csrfToken"
					value="<c:out value='${csrfToken}' />"> <input
					type="hidden" name="monsterBoxId"
					value="<c:out value='${monster.monsterBoxId}' />">

				<button type="submit" class="evolution-submit-button">進化する
				</button>

			</form>

			<form action="${monsterDetailServletUrl}" method="get">

				<input type="hidden" name="monsterBoxId"
					value="<c:out value='${monster.monsterBoxId}' />">

				<button type="submit" class="evolution-back-button">戻る</button>

			</form>

		</div>

	</main>

	<script>
		function confirmEvolution() {
			return window.confirm("本当に進化しますか？\n進化するとレベルは1に戻ります。");
		}
	</script>

</body>

</html>
