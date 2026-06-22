<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="model.EquipmentMaster"%>

<%
EquipmentMaster equipment = (EquipmentMaster) request.getAttribute("equipment");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>装備ガチャ結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaResult.css">
</head>

<body>

	<h1>装備ガチャ結果</h1>

	<%
	if (equipment != null) {
	%>

	<div class="result-box">

		<%
		if (equipment.getRarity() >= 4) {
		%>

		<div class="rare-message">
			★<%=equipment.getRarity()%> 装備獲得！
		</div>

		<%
		}
		%>

		<div class="result-name">
			<%=equipment.getEquipmentName()%>
		</div>

		<div class="equipment-image-box">
			<img class="equipment-image"
				src="${pageContext.request.contextPath}/images/equipment/0<%=equipment.getEquipmentID()%>.png"
				alt="<%=equipment.getEquipmentName()%>"
				onerror="this.src='${pageContext.request.contextPath}/images/equipment/noimage.png'">
		</div>

		<div class="status-grid">

			<div class="status-row">
				<span class="status-label">レア度</span>
				<span>★<%=equipment.getRarity()%></span>
			</div>

			<div class="status-row">
				<span class="status-label">HP補正</span>
				<span>+<%=equipment.getAddHp()%></span>
			</div>

			<div class="status-row">
				<span class="status-label">攻撃補正</span>
				<span>+<%=equipment.getAddAt()%></span>
			</div>

			<div class="status-row">
				<span class="status-label">効果</span>
				<span><%=equipment.getEquipmentEffect()%></span>
			</div>

		</div>

	</div>

	<%
	} else {
	%>

	<div class="result-box">
		<p>装備を取得できませんでした。</p>
	</div>

	<%
	}
	%>

	<div class="gacha-links">
		<a href="EquipmentGachaServlet">もう一度引く</a>
		<a href="TopServlet">TOPへ戻る</a>
	</div>

</body>
</html>