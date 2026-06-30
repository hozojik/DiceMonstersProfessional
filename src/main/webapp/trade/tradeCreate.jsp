<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:url var="tradeCreateServletUrl" value="/TradeCreateServlet" />
<c:url var="monsterListCssUrl" value="/css/monsterList.css" />

<!DOCTYPE html>
<html lang="ja">

<head>
<meta charset="UTF-8">
<title>トレード作成</title>
<link rel="stylesheet" href="<c:out value='${monsterListCssUrl}' />">
</head>

<body>

	<h1>トレード作成</h1>

	<c:if test="${not empty message}">
		<div class="message">
			<c:out value="${message}" />
		</div>
	</c:if>

	<c:if test="${not empty error}">
		<div class="error-message">
			<c:out value="${error}" />
		</div>
	</c:if>


	<div class="common-container">

		<div class="trade-info">出品するモンスターと欲しいモンスターを選択してください。</div>

		<h2>出品モンスター</h2>

		<div class="search-area">

			<form action="<c:out value='${tradeCreateServletUrl}' />"
				method="get">

				<input type="text" name="monsterName"
					value="<c:out value='${param.monsterName}' />" placeholder="モンスター名"
					aria-label="モンスター名"> <select name="sort" aria-label="並び順">
					<option value="">並び順</option>
					<option value="levelDesc"
						${param.sort == 'levelDesc' ? 'selected' : ''}>レベル高い順</option>
					<option value="levelAsc"
						${param.sort == 'levelAsc' ? 'selected' : ''}>レベル低い順</option>
					<option value="rankDesc"
						${param.sort == 'rankDesc' ? 'selected' : ''}>ランク高い順</option>
					<option value="rankAsc"
						${param.sort == 'rankAsc' ? 'selected' : ''}>ランク低い順</option>
					<option value="nameAsc"
						${param.sort == 'nameAsc' ? 'selected' : ''}>名前昇順</option>
					<option value="nameDesc"
						${param.sort == 'nameDesc' ? 'selected' : ''}>名前降順</option>
				</select> <select name="element" aria-label="属性">
					<option value="">全属性</option>
					<option value="1" ${param.element == '1' ? 'selected' : ''}>無</option>
					<option value="2" ${param.element == '2' ? 'selected' : ''}>火</option>
					<option value="3" ${param.element == '3' ? 'selected' : ''}>水</option>
					<option value="4" ${param.element == '4' ? 'selected' : ''}>草</option>
				</select> <select name="rank" aria-label="ランク">
					<option value="">全ランク</option>
					<option value="1" ${param.rank == '1' ? 'selected' : ''}>★1</option>
					<option value="2" ${param.rank == '2' ? 'selected' : ''}>★2</option>
					<option value="3" ${param.rank == '3' ? 'selected' : ''}>★3</option>
					<option value="4" ${param.rank == '4' ? 'selected' : ''}>★4</option>
					<option value="5" ${param.rank == '5' ? 'selected' : ''}>★5</option>
				</select> <select name="gender" aria-label="性別">
					<option value="">全性別</option>
					<option value="M" ${param.gender == 'M' ? 'selected' : ''}>♂</option>
					<option value="F" ${param.gender == 'F' ? 'selected' : ''}>♀</option>
				</select>

				<button type="submit">検索</button>

				<a href="<c:out value='${tradeCreateServletUrl}' />"> リセット </a>

			</form>

		</div>

		<form action="<c:out value='${tradeCreateServletUrl}' />"
			method="post" onsubmit="return confirmTradeCreate(event);">


			<input type="hidden" name="tradeCsrfToken"
				value="<c:out value='${tradeCsrfToken}' />">

			<c:choose>

				<c:when test="${empty monsterboxList}">
					<p class="message">条件に一致するモンスターがいません</p>
				</c:when>

				<c:otherwise>

					<div class="monster-container">

						<c:forEach var="monster" items="${monsterboxList}">

							<c:url var="monsterImageUrl"
								value="/images/monster/${monster.monsterId}.png" />

							<div class="monster-card">

								<label style="cursor: pointer; display: block;">

									<div class="trade-radio">
										<input type="radio" name="outMonsterBoxId"
											value="<c:out value='${monster.monsterBoxId}' />" required>
									</div> <img src="<c:out value='${monsterImageUrl}' />"
									alt="<c:out value='${monster.monsterName}' />">

									<div class="monster-name">
										<c:out value="${monster.monsterName}" />
									</div>

									<div class="monster-rank">
										★
										<c:out value="${monster.rank}" />
									</div>

									<div class="status">

										<p>
											属性：
											<c:out value="${monster.element}" />
										</p>

										<p>
											性別：
											<c:out value="${monster.genderMark}" />
										</p>

										<p>
											Lv：
											<c:out value="${monster.level}" />
											/100
										</p>

										<p>
											HP：
											<c:out value="${monster.maxHp}" />
										</p>

										<p>
											攻撃力：
											<c:out value="${monster.attack}" />
										</p>

										<c:choose>
											<c:when test="${not empty monster.equipment_name}">
												<p>
													装備：
													<c:out value="${monster.equipment_name}" />
												</p>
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

				</c:otherwise>

			</c:choose>

			<div class="trade-pagination">

				<c:if test="${currentPage > 1}">

					<c:url var="previousPageUrl" value="/TradeCreateServlet">
						<c:param name="page" value="${currentPage - 1}" />
						<c:param name="monsterName" value="${param.monsterName}" />
						<c:param name="sort" value="${param.sort}" />
						<c:param name="element" value="${param.element}" />
						<c:param name="rank" value="${param.rank}" />
						<c:param name="gender" value="${param.gender}" />
					</c:url>

					<a href="<c:out value='${previousPageUrl}' />"> ← 前へ </a>

				</c:if>

				<span> <c:out value="${currentPage}" /> / <c:out
						value="${totalPage}" />
				</span>

				<c:if test="${currentPage < totalPage}">

					<c:url var="nextPageUrl" value="/TradeCreateServlet">
						<c:param name="page" value="${currentPage + 1}" />
						<c:param name="monsterName" value="${param.monsterName}" />
						<c:param name="sort" value="${param.sort}" />
						<c:param name="element" value="${param.element}" />
						<c:param name="rank" value="${param.rank}" />
						<c:param name="gender" value="${param.gender}" />
					</c:url>

					<a href="<c:out value='${nextPageUrl}' />"> 次へ → </a>

				</c:if>

			</div>

			<h2>欲しいモンスター</h2>

			<div class="trade-search-area">

				<input type="text" id="monsterSearch" placeholder="モンスター名"
					aria-label="欲しいモンスター名"> <select id="rankFilter"
					aria-label="欲しいモンスターのランク">
					<option value="">全ランク</option>
					<option value="1">★1</option>
					<option value="2">★2</option>
					<option value="3">★3</option>
					<option value="4">★4</option>
					<option value="5">★5</option>
				</select> <select id="elementFilter" aria-label="欲しいモンスターの属性">
					<option value="">全属性</option>
					<option value="無">無</option>
					<option value="火">火</option>
					<option value="水">水</option>
					<option value="草">草</option>
				</select>

				<button type="button" onclick="filterMonster()">検索</button>

			</div>

			<select id="wantMonsterId" class="trade-select" name="wantMonsterId"
				aria-label="欲しいモンスター" required>

				<c:forEach var="monster" items="${monsterList}">

					<option value="<c:out value='${monster.monsterId}' />"
						data-name="<c:out value='${monster.monsterName}' />"
						data-rank="<c:out value='${monster.rank}' />"
						data-element="<c:out value='${monster.element}' />">★
						<c:out value="${monster.rank}" /> ｜
						<c:out value="${monster.monsterName}" /> ｜ [
						<c:out value="${monster.element}" />]
					</option>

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
			const searchKeyword = document
					.getElementById("monsterSearch")
					.value
					.toLowerCase();

			const selectedRank =
					document.getElementById("rankFilter").value;

			const selectedElement =
					document.getElementById("elementFilter").value;

			const monsterSelect =
					document.getElementById("wantMonsterId");

			const monsterOptions = monsterSelect.options;

			for (let index = 0; index < monsterOptions.length; index++) {
				const monsterOption = monsterOptions[index];

				const monsterName =
						(monsterOption.dataset.name || "")
								.toLowerCase();

				const matchesName =
						monsterName.includes(searchKeyword);

				const matchesRank =
						selectedRank === ""
						|| monsterOption.dataset.rank === selectedRank;

				const matchesElement =
						selectedElement === ""
						|| monsterOption.dataset.element === selectedElement;

				monsterOption.hidden = !(
						matchesName
						&& matchesRank
						&& matchesElement);
			}

			const selectedOption =
					monsterSelect.options[monsterSelect.selectedIndex];

			if (selectedOption && selectedOption.hidden) {
				const firstVisibleOption =
						Array.from(monsterOptions)
								.find(monsterOption =>
										!monsterOption.hidden);

				if (firstVisibleOption) {
					firstVisibleOption.selected = true;
				}
			}
		}

		function confirmTradeCreate(event) {
			const submitButton = event.submitter;

			if (!submitButton
					|| submitButton.name !== "button"
					|| submitButton.value !== "作成") {

				return true;
			}

			return window.confirm("本当に出品しますか？");
		}
	</script>

</body>

</html>
