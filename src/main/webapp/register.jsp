<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>ユーザー登録 | DiceMonstersProfessional</title>

<link rel="stylesheet" href="<c:url value='/css/loginRegister.css' />">
</head>

<body>

	<div class="background">

		<img
			src="${pageContext.request.contextPath}/images/loginRegisterDesign/DiceMonstersProfessional.png"
			alt="DiceMonstersProfessional">

	</div>

	<div class="login-card">

		<h2>ユーザー登録</h2>

		<c:if test="${not empty error}">
			<div class="error-message">
				<c:out value="${error}" />
			</div>
		</c:if>

		<form action="<c:url value='/RegisterServlet' />" method="post">

			<label for="playerName">ユーザー名</label> <input id="playerName"
				type="text" name="playerName" maxlength="20" placeholder="ユーザー名を入力"
				required> <label for="password">パスワード</label> <input
				id="password" type="password" name="password" maxlength="20"
				placeholder="パスワードを入力" required> <label
				for="confirmPassword">パスワード確認</label> <input id="confirmPassword"
				type="password" name="confirmPassword" maxlength="20"
				placeholder="もう一度入力" required> <input type="submit"
				value="登録">

		</form>

		<div class="link-area">
			<a href="<c:url value='/LoginServlet' />"> ログイン画面へ </a>
		</div>

	</div>

</body>

</html>
