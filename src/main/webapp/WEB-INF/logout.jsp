<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="styleCssUrl" value="/css/style.css" />
<c:url var="loginPageUrl" value="/login.jsp" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>ログアウト | ダイスモンスターズ</title>
<link rel="stylesheet" href="<c:out value='${styleCssUrl}' />">
</head>

<body>

	<div class="container">

		<h1>ダイスモンスターズ</h1>

		<div class="result-card">

			<h2>ログアウト完了</h2>

			<p>
				ご利用ありがとうございました。<br> またの挑戦をお待ちしています！
			</p>

			<br> <a href="<c:out value='${loginPageUrl}' />">ログイン画面へ戻る</a>

		</div>

	</div>

</body>

</html>
