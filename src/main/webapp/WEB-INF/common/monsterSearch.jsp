<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="search-area">

	<form action="${pageContext.request.contextPath}/${searchAction}"
		method="get">

		<c:if test="${not empty enemyPlayer}">
			<input type="hidden" name="enemyPlayerId"
				value="${enemyPlayer.playerId}">
		</c:if>

		<input type="text" name="monsterName" value="${param.monsterName}"
			placeholder="モンスター名"> <select name="sort">

			<option value="">並び順</option>

			<option value="newest" ${param.sort == 'newest' ? 'selected' : ''}>
				入手が新しい順</option>

			<option value="oldest" ${param.sort == 'oldest' ? 'selected' : ''}>
				入手が古い順</option>

			<option value="levelDesc"
				${param.sort == 'levelDesc' ? 'selected' : ''}>レベル高い順</option>

			<option value="levelAsc"
				${param.sort == 'levelAsc' ? 'selected' : ''}>レベル低い順</option>

			<option value="rankDesc"
				${param.sort == 'rankDesc' ? 'selected' : ''}>ランク高い順</option>

			<option value="rankAsc" ${param.sort == 'rankAsc' ? 'selected' : ''}>
				ランク低い順</option>

			<option value="nameAsc" ${param.sort == 'nameAsc' ? 'selected' : ''}>
				名前昇順</option>

			<option value="nameDesc"
				${param.sort == 'nameDesc' ? 'selected' : ''}>名前降順</option>

		</select> <select name="element">

			<option value="">全属性</option>

			<option value="1" ${param.element == '1' ? 'selected' : ''}>
				無</option>

			<option value="2" ${param.element == '2' ? 'selected' : ''}>
				火</option>

			<option value="3" ${param.element == '3' ? 'selected' : ''}>
				水</option>

			<option value="4" ${param.element == '4' ? 'selected' : ''}>
				草</option>

		</select> <select name="rank">

			<option value="">全ランク</option>

			<option value="1" ${param.rank == '1' ? 'selected' : ''}>★1
			</option>

			<option value="2" ${param.rank == '2' ? 'selected' : ''}>★2
			</option>

			<option value="3" ${param.rank == '3' ? 'selected' : ''}>★3
			</option>

			<option value="4" ${param.rank == '4' ? 'selected' : ''}>★4
			</option>

			<option value="5" ${param.rank == '5' ? 'selected' : ''}>★5
			</option>

		</select> <select name="gender">

			<option value="">全性別</option>

			<option value="M" ${param.gender == 'M' ? 'selected' : ''}>
				♂</option>

			<option value="F" ${param.gender == 'F' ? 'selected' : ''}>
				♀</option>

		</select>

		<button type="submit">検索</button>

	</form>

</div>