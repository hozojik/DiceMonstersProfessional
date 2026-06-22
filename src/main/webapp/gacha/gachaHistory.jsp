<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="model.GachaHistory"%>

<%
List<GachaHistory> historyList = (List<GachaHistory>) request.getAttribute("historyList");

SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>ガチャ履歴</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/gachaHistory.css">

</head>

<body>

	<h1>ガチャ履歴</h1>

	<div class="history-container">

		<%
		if (historyList != null && !historyList.isEmpty()) {
		%>

		<table class="history-table">

			<tr>

				<th>ガチャ種別</th>

				<th>モンスター名</th>

				<th>レア度</th>

				<th>日時</th>

			</tr>

			<%
			for (GachaHistory history : historyList) {
			%>

			<tr>

				<td><%=history.getGachaName()%></td>

				<td><%=history.getMonsterName()%></td>

				<td>
					<%
					if (history.getRank() == 3) {
					%> <span class="rank3"> ★3 </span> <%
 } else if (history.getRank() == 2) {
 %> <span class="rank2"> ★2 </span> <%
 } else {
 %> <span class="rank1"> ★1 </span> <%
 }
 %>

				</td>

				<td><%=sdf.format(history.getGachaDate())%></td>

			</tr>

			<%
			}
			%>

		</table>

		<%
		} else {
		%>

		<div class="empty-message">ガチャ履歴はありません</div>

		<%
		}
		%>

		<%
		Integer currentPage = (Integer) request.getAttribute("currentPage");

		Integer totalPage = (Integer) request.getAttribute("totalPage");

		if (currentPage != null &&
				totalPage != null &&
				totalPage > 1) {
		%>

		<div class="pagination">

			<%
			if (currentPage > 1) {
			%>

			<a href="GachaHistoryServlet?page=<%=currentPage - 1%>"> 前へ </a>

			<%
			}
			%>

			<span> ページ <%=currentPage%> / <%=totalPage%>

			</span>

			<%
			if (currentPage < totalPage) {
			%>

			<a href="GachaHistoryServlet?page=<%=currentPage + 1%>"> 次へ </a>

			<%
			}
			%>

		</div>

		<%
		}
		%>

	</div>

	<div class="history-links">

		<a href="GachaServlet"> ガチャへ戻る </a> <a href="TopServlet"> TOPへ戻る </a>

	</div>

</body>

</html>
