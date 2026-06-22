<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="model.EquipmentMaster"%>

<%
List<EquipmentMaster> list = (List<EquipmentMaster>) request.getAttribute(
		"equipmentList");

int monsterBoxId = (Integer) request.getAttribute(
		"monsterBoxId");
%>

<!DOCTYPE html>

<html>

<head>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/inventory.css">

<meta charset="UTF-8">

<title>装備選択</title>

</head>

<body>

	<h1 class="page-title">装備選択</h1>

	<div class="inventory-box">

		<form action="EquipmentSelectServlet" method="get" class="filter-area">

			<input type="hidden" name="monsterBoxId" value="<%=monsterBoxId%>">

			<select name="sort">

				<option value="">レア度順</option>

				<option value="atk">攻撃力順</option>

				<option value="hp">HP順</option>

			</select> <input type="submit" value="並び替え" class="game-btn">

		</form>

	</div>

	<div class="inventory-box">

		<table class="game-table">

			<tr>

				<th>画像</th>
				<th>装備名</th>
				<th>レア度</th>
				<th>HP補正</th>
				<th>AT補正</th>
				<th>効果</th>
				<th>装備</th>

			</tr>

			<%
			for (EquipmentMaster equipment : list) {
			%>

			<tr>

				<td class="equipment-image-cell">
				<img
					class="equipment-list-image"
					src="${pageContext.request.contextPath}/images/equipment/0<%= equipment.getEquipmentID() %>.png"
					alt="<%= equipment.getEquipmentName() %>"
					style="width: 50px; height: 50px; object-fit: contain;"
					onerror="this.src='${pageContext.request.contextPath}/images/equipment/noimage.png'">
				</td>

				<td>
					<%
					switch (equipment.getRarity()) {

					case 1:
					%> <span class="n"> <%=equipment.getEquipmentName()%>
				</span> <%
 break;

 case 2:
 %> <span class="r"> <%=equipment.getEquipmentName()%>
				</span> <%
 break;

 case 3:
 %> <span class="sr"> <%=equipment.getEquipmentName()%>
				</span> <%
 break;

 case 4:
 %> <span class="ssr"> <%=equipment.getEquipmentName()%>
				</span> <%
 break;

 default:
 %> <span class="ur"> <%=equipment.getEquipmentName()%>
				</span> <%
 }
 %>

				</td>

				<td>
					<%
					switch (equipment.getRarity()) {

					case 1:
					%> <span class="n">N</span> <%
 break;

 case 2:
 %> <span class="r">R</span> <%
 break;

 case 3:
 %> <span class="sr">SR</span> <%
 break;

 case 4:
 %> <span class="ssr">SSR</span> <%
 break;

 default:
 %> <span class="ur">UR</span> <%
 }
 %>

				</td>

				<td>+<%=equipment.getAddHp()%>
				</td>

				<td>+<%=equipment.getAddAt()%>
				</td>

				<td class="equipment-effect"><%=equipment.getEquipmentEffect()%>
				</td>

				<td>

					<form action="EquipServlet" method="post">

						<input type="hidden" name="monsterBoxId"
							value="<%=monsterBoxId%>"> <input type="hidden"
							name="equipmentboxID"
							value="<%=equipment.getEquipmentboxID()%>"> <input
							type="submit" value="装備" class="game-btn">

					</form>

				</td>

			</tr>

			<%
			}
			%>

		</table>

	</div>

	<div class="bottom-menu">

		<a href="MonsterDetailServlet?monsterBoxId=<%=monsterBoxId%>"
			class="game-link"> モンスター詳細へ戻る </a> <a href="MonsterListServlet"
			class="game-link"> モンスター一覧へ戻る </a>

	</div>

</body>

</html>