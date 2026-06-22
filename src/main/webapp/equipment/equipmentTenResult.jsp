<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="model.EquipmentMaster"%>

<%
List<EquipmentMaster> list = (List<EquipmentMaster>) request.getAttribute("equipmentList");

boolean hasUltraRare = false;

if (list != null) {

	for (EquipmentMaster equipment : list) {

		if (equipment.getRarity() >= 5) {

	hasUltraRare = true;
	break;
		}
	}
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>装備10連ガチャ結果</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaResult.css">

</head>

<body>

	<h1>装備10連ガチャ結果</h1>

	<%
	if (hasUltraRare) {
	%>

	<div class="rare-message">★5装備獲得！</div>

	<%
	}
	%>

	<%
	if (list != null && !list.isEmpty()) {
	%>

	<div class="result-grid">

		<%
		for (int i = 0; i < list.size(); i++) {

			EquipmentMaster equipment = list.get(i);
		%>

		<div class="monster-card-result">

			<div class="card-rank">

				<%
				if (equipment.getRarity() == 5) {
				%>

				<span class="card-rank-star3">★5</span>

				<%
				} else {
				%>

				★<%=equipment.getRarity()%>

				<%
				}
				%>

			</div>

			<div class="card-name">
				<%=equipment.getEquipmentName()%>
			</div>

			<div class="equipment-card-image-box">

				<img class="equipment-card-image"
					src="${pageContext.request.contextPath}/images/equipment/0<%=equipment.getEquipmentID()%>.png"
					alt="<%=equipment.getEquipmentName()%>"
					onerror="this.src='${pageContext.request.contextPath}/images/equipment/noimage.png'">

			</div>

			<div>
				HP +<%=equipment.getAddHp()%>
			</div>

			<div>
				攻撃 +<%=equipment.getAddAt()%>
			</div>

			<div style="margin-top: 10px;">
				<%=equipment.getEquipmentEffect()%>
			</div>

			<%
			if (i == 9) {
			%>

			<div class="guarantee-slot">★3以上確定枠</div>

			<%
			}
			%>

		</div>

		<%
		}
		%>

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

		<a href="EquipmentGachaServlet">もう一度引く</a> <a href="TopServlet">TOPへ戻る</a>

	</div>

</body>
</html>