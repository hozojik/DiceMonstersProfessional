<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="gachaResultUrl" value="/GachaResultServlet" />

<!DOCTYPE html>

<html lang="ja">

<head>

<meta charset="UTF-8">

<title>召喚中...</title>

<style>
html, body {
	margin: 0;
	padding: 0;
	width: 100%;
	height: 100%;
	background: black;
	overflow: hidden;
}

#summonVideo {
	width: 100vw;
	height: 100vh;
	object-fit: cover;
	display: block;
}
</style>

</head>

<body>

	<video id="summonVideo" autoplay muted playsinline
		onended="location.href='${gachaResultUrl}';">

		<source src="${pageContext.request.contextPath}/video/gachaSummon.mp4"
			type="video/mp4">

		お使いのブラウザは動画再生に対応していません。

	</video>

</body>

</html>