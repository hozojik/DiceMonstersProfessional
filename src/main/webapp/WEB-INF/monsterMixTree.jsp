<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title><c:out value="${treeView.root.monsterName}" />の配合樹形図</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">
</head>

<body>

	<h1>
		<c:out value="${treeView.root.monsterName}" />
		の配合樹形図
	</h1>

	<div class="mix-tree-menu">

		<a href="${pageContext.request.contextPath}/MonsterBookServlet">
			図鑑へ戻る </a>

		<button type="button" onclick="history.back()">前の画面へ戻る</button>

	</div>

	<div class="mix-tree-info">

		<span> 選択中：<c:out value="${treeView.root.monsterName}" />
		</span> <span> 素材を上、完成モンスターを下に表示しています </span>

	</div>

	<c:if test="${treeView.routeCount > 1}">

		<div class="mix-tree-route">

			<c:if test="${treeView.currentRoute > 1}">

				<c:url var="previousRouteUrl" value="/MonsterMixTreeServlet">

					<c:param name="monsterId" value="${treeView.root.monsterId}" />

					<c:param name="route" value="${treeView.currentRoute - 1}" />

				</c:url>

				<a href="${previousRouteUrl}"> ← 前の配合方法 </a>

			</c:if>

			<span> 配合ルート ${treeView.currentRoute} / ${treeView.routeCount}
			</span>

			<c:if test="${treeView.currentRoute < treeView.routeCount}">

				<c:url var="nextRouteUrl" value="/MonsterMixTreeServlet">

					<c:param name="monsterId" value="${treeView.root.monsterId}" />

					<c:param name="route" value="${treeView.currentRoute + 1}" />

				</c:url>

				<a href="${nextRouteUrl}"> 次の配合方法 → </a>

			</c:if>

		</div>

	</c:if>

	<c:choose>

		<c:when test="${empty treeView.nodeList}">

			<p class="message">配合情報を表示できませんでした</p>

		</c:when>

		<c:otherwise>

			<div class="mix-tree-scroll">

				<div class="mix-tree-canvas"
					style="width: ${treeView.width}px; height: ${treeView.height}px;">

					<svg class="mix-tree-lines" xmlns="http://www.w3.org/2000/svg"
						width="${treeView.width}" height="${treeView.height}"
						viewBox="0 0 ${treeView.width} ${treeView.height}"
						preserveAspectRatio="xMidYMid meet" aria-hidden="true">

						<c:forEach var="edge" items="${treeView.edgeList}">

							<path d="${edge.path}"></path>

						</c:forEach>

					</svg>

					<c:forEach var="node" items="${treeView.nodeList}">

						<c:url var="nodeTreeUrl" value="/MonsterMixTreeServlet">

							<c:param name="monsterId" value="${node.monsterId}" />

						</c:url>

						<div
							class="mix-tree-node ${node.root ? 'mix-tree-root' : ''} ${node.cycle ? 'mix-tree-cycle' : ''}"
							style="left: ${node.left}px; top: ${node.top}px;">

							<c:if test="${node.root}">

								<div class="mix-tree-root-label">完成</div>

							</c:if>

							<a href="${nodeTreeUrl}" class="mix-tree-image-link"
								title="${node.monsterName}の配合樹形図を見る"> <c:choose>

									<c:when test="${node.discovered}">

										<img
											src="${pageContext.request.contextPath}/images/monster/${node.monsterId}.png"
											alt="${node.monsterName}"
											onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/images/monster/question.png';">

									</c:when>

									<c:otherwise>

										<img
											src="${pageContext.request.contextPath}/images/monster/question.png"
											alt="${node.monsterName}">

									</c:otherwise>

								</c:choose>

							</a>

							<div class="mix-tree-monster-name">
								<c:out value="${node.monsterName}" />
							</div>

							<div class="mix-tree-rank">

								<c:choose>

									<c:when test="${node.discovered}">
										★${node.rank}
									</c:when>

									<c:otherwise>
										★？
									</c:otherwise>

								</c:choose>

							</div>

							<c:if test="${node.leaf && !node.cycle && !node.truncated}">

								<div class="mix-tree-leaf-label">基本モンスター</div>

							</c:if>

							<c:if test="${node.cycle}">

								<div class="mix-tree-warning">循環を検出</div>

							</c:if>

							<c:if test="${node.truncated}">

								<div class="mix-tree-warning">表示上限</div>

							</c:if>

						</div>

					</c:forEach>

				</div>

			</div>

		</c:otherwise>

	</c:choose>

</body>

</html>
