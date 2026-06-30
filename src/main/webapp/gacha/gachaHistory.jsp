<%@ page language="java"
	contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
	uri="jakarta.tags.core"%>

<%@ taglib prefix="fmt"
	uri="jakarta.tags.fmt"%>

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

		<c:choose>

			<c:when test="${not empty historyList}">

				<table class="history-table">

					<tr>

						<th>ガチャ種別</th>

						<th>モンスター名</th>

						<th>レア度</th>

						<th>日時</th>

					</tr>

					<c:forEach var="history"
						items="${historyList}">

						<tr>

							<td>
								<c:out value="${history.gachaName}" />
							</td>

							<td>
								<c:out value="${history.monsterName}" />
							</td>

							<td>

								<c:choose>

									<c:when test="${history.rank == 3}">

										<span class="rank3">
											★3
										</span>

									</c:when>

									<c:when test="${history.rank == 2}">

										<span class="rank2">
											★2
										</span>

									</c:when>

									<c:otherwise>

										<span class="rank1">
											★1
										</span>

									</c:otherwise>

								</c:choose>

							</td>

							<td>

								<fmt:formatDate
									value="${history.gachaDate}"
									pattern="yyyy-MM-dd" />

							</td>

						</tr>

					</c:forEach>

				</table>

			</c:when>

			<c:otherwise>

				<div class="empty-message">

					ガチャ履歴はありません

				</div>

			</c:otherwise>

		</c:choose>

		<c:if test="${not empty currentPage
			&& not empty totalPage
			&& totalPage > 1}">

			<div class="pagination">

				<c:if test="${currentPage > 1}">

					<a href="GachaHistoryServlet?page=${currentPage - 1}">

						前へ

					</a>

				</c:if>

				<span>

					ページ
					${currentPage}
					/
					${totalPage}

				</span>

				<c:if test="${currentPage < totalPage}">

					<a href="GachaHistoryServlet?page=${currentPage + 1}">

						次へ

					</a>

				</c:if>

			</div>

		</c:if>

	</div>

	<div class="history-links">

		<a href="GachaServlet">

			ガチャへ戻る

		</a>

		<a href="TopServlet">

			TOPへ戻る

		</a>

	</div>

</body>

</html>