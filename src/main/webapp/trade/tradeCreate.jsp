<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>トレード作成</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/monsterList.css">

</head>

<body>

	<h1>トレード作成</h1>

	<div class="common-container">

		<div class="trade-info">出品するモンスターと欲しいモンスターを選択してください</div>

		<form action="TradeCreateServlet" method="post">

			<h2>出品モンスター</h2>

			<div class="monster-container">


				<div class="monster-container">

					<c:forEach var="monster" items="${monsterboxList}">

						<div class="monster-card">

							<label style="cursor: pointer; display: block;">

								<div class="trade-radio">

									<input type="radio" name="outMonsterBoxId"
										value="${monster.monsterBoxId}" required>

								</div> <img
								src="${pageContext.request.contextPath}/images/monster/${monster.monsterId}.png"
								alt="${monster.monsterName}">

								<div class="monster-name">${monster.monsterName}</div>

								<div class="monster-rank">★${monster.rank}</div>

								<div class="status">

									<p>属性：${monster.element}</p>

									<p>性別：${monster.genderMark}</p>

									<p>Lv：${monster.level}/100</p>

									<p>HP：${monster.maxHp}</p>

									<p>攻撃力：${monster.attack}</p>

									<c:choose>

										<c:when test="${not empty monster.equipment_name}">

											<p>装備：${monster.equipment_name}</p>

										</c:when>

										<c:otherwise>

											<p>装備：なし</p>

										</c:otherwise>

									</c:choose>

								</div>

							</label>

						</div>

					</c:forEach>

				</div>


			</div>

			<div class="trade-pagination">

				<c:if test="${currentPage > 1}">

					<a href="TradeCreateServlet?page=${currentPage - 1}"> ← 前へ </a>

				</c:if>

				<span> ${currentPage} / ${totalPage} </span>

				<c:if test="${currentPage < totalPage}">

					<a href="TradeCreateServlet?page=${currentPage + 1}"> 次へ → </a>

				</c:if>

			</div>

			<h2>欲しいモンスター</h2>

			<div class="trade-search-area">

				<input type="text" id="monsterSearch" placeholder="モンスター名">

				<select id="rankFilter">

					<option value="">全ランク</option>

					<option value="1">★1</option>

					<option value="2">★2</option>

					<option value="3">★3</option>

					<option value="4">★4</option>

					<option value="5">★5</option>

				</select> <select id="elementFilter">

					<option value="">全属性</option>

					<option value="無">無</option>

					<option value="火">火</option>

					<option value="水">水</option>

					<option value="草">草</option>

				</select>

				<button type="button" onclick="filterMonster()">検索</button>

			</div>

			<select id="wantMonsterId" class="trade-select" name="wantMonsterId"
				required>

				<c:forEach var="monster" items="${monsterList}">

					<option value="${monster.monsterId}"
						data-name="${monster.monsterName}" data-rank="${monster.rank}"
						data-element="${monster.element}">★${monster.rank} ｜
						${monster.monsterName} ｜ [${monster.element}]</option>

				</c:forEach>

			</select>

			<div class="trade-button-area">

				<input type="submit" name="button" value="戻る" formnovalidate
					class="trade-back"> <input type="submit" name="button"
					value="作成" class="trade-submit">

			</div>

		</form>

	</div>

	<script>
		function filterMonster() {

			const keyword = document.getElementById("monsterSearch").value
					.toLowerCase();

			const rank = document.getElementById("rankFilter").value;

			const element = document.getElementById("elementFilter").value;

			const select = document.getElementById("wantMonsterId");

			const options = select.options;

			for (let i = 0; i < options.length; i++) {

				const option = options[i];

				const matchName = option.dataset.name.toLowerCase().includes(
						keyword);

				const matchRank = rank === "" || option.dataset.rank === rank;

				const matchElement = element === ""
						|| option.dataset.element === element;

				option.hidden = !(matchName && matchRank && matchElement);
			}
		}
	</script>

</body>

</html>
