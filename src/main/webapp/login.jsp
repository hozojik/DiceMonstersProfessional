<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="loginCssUrl" value="/css/loginRegister.css" />
<c:url var="logoImageUrl"
	value="/images/loginRegisterDesign/DiceMonstersProfessional.png" />
<c:url var="loginServletUrl" value="/LoginServlet" />
<c:url var="registerServletUrl" value="/RegisterServlet" />

<!DOCTYPE html>

<html lang="ja">

<head>
<meta charset="UTF-8">
<title>ログイン | DiceMonstersProfessional</title>

<link rel="stylesheet" href="${loginCssUrl}">

</head>

<body>

	<div class="background">
		<img src="${logoImageUrl}" alt="DiceMonstersProfessional">
	</div>

	<div class="login-card">

		<h2>ログイン</h2>

		<c:if test="${not empty error}">
			<div class="error-message" role="alert">
				<c:out value="${error}" />
			</div>
		</c:if>

		<form action="${loginServletUrl}" method="post">

			<label for="playerName">ユーザー名</label> <input type="text"
				id="playerName" name="playerName" placeholder="ユーザー名を入力" required>

			<label for="password">パスワード</label> <input type="password"
				id="password" name="password" placeholder="パスワードを入力" required>

			<input type="submit" value="ログイン">

		</form>

		<div class="link-area">
			<a href="${registerServletUrl}">新規登録はこちら</a>
		</div>

	</div>

</body>

</html>
