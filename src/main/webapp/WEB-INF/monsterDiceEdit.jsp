<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>ダイス変更</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/dice.css">

</head>
<body>

	<c:choose>

		<c:when test="${empty monster}">
			<div class="container">
				<h2>モンスター情報を取得できませんでした</h2>
			</div>
		</c:when>

		<c:otherwise>

			<div class="container">

				<div class="monster-name">${monster.monsterName}</div>

				<div class="info">${dicePosition}面の技を変更</div>

				<c:if test="${not empty errorMessage}">
					<div class="error-message">${errorMessage}</div>
				</c:if>

				<form
					action="${pageContext.request.contextPath}/MonsterDiceEditServlet"
					method="post">

					<input type="hidden" name="csrfToken"
						value="<c:out value='${csrfToken}' />"> <input
						type="hidden" name="monsterBoxId" value="${monster.monsterBoxId}">
					<input type="hidden" name="dicePosition" value="${dicePosition}">

					<table class="act-table">

						<tr>
							<th>選択</th>
							<th>技名</th>
							<th>タグ</th>
							<th>習得Lv</th>
							<th>説明</th>
						</tr>

						<c:forEach var="act" items="${availableActList}">

							<tr>

								<td><input type="radio" name="actId" value="${act.actId}"
									required></td>

								<td>${act.actName}</td>

								<td>${act.tagName}</td>

								<td>${act.learnLevel}</td>

								<td>${act.actInfo}</td>

							</tr>

						</c:forEach>

					</table>

					<div class="pagination">

						<c:if test="${currentPage > 1}">

							<a
								href="${pageContext.request.contextPath}/MonsterDiceEditServlet?monsterBoxId=${monster.monsterBoxId}&dicePosition=${dicePosition}&page=${currentPage - 1}">
								← 前へ </a>

						</c:if>

						<span> ${currentPage} </span>

						<c:if test="${hasNextPage}">

							<a
								href="${pageContext.request.contextPath}/MonsterDiceEditServlet?monsterBoxId=${monster.monsterBoxId}&dicePosition=${dicePosition}&page=${currentPage + 1}">
								次へ → </a>

						</c:if>

					</div>

					<div class="button-area">

						<button type="submit">変更する</button>

					</div>

				</form>

				<div class="back">

					<a
						href="${pageContext.request.contextPath}/MonsterDiceServlet?monsterBoxId=${monster.monsterBoxId}">
						ダイス一覧へ戻る </a>

				</div>

			</div>

		</c:otherwise>

	</c:choose>

</body>
</html>
