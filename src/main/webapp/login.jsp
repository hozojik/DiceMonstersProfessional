<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>ログイン | DiceMonstersProfessional</title>

<link rel="stylesheet" href="<c:url value='/css/loginRegister.css' />">

</head>

<body>

	<div class="background">

		<img
			src="${pageContext.request.contextPath}/images/loginRegisterDesign/DiceMonstersProfessional.png"
			alt="DiceMonstersProfessional">

	</div>

	<div class="login-card">

		<h2>ログイン</h2>

		<c:if test="${not empty error}">

			<div class="error-message">${error}</div>

		</c:if>

		<form action="<c:url value='/LoginServlet' />" method="post">

			<label>ユーザー名</label> <input type="text" name="playerName"
				placeholder="ユーザー名を入力" required> <label>パスワード</label> <input
				type="password" name="password" placeholder="パスワードを入力" required>

			<input type="submit" value="ログイン">

		</form>

		<div class="link-area">

			<a href="<c:url value='/RegisterServlet' />"> 新規登録はこちら </a>

		</div>

	</div>

</body>
</html>