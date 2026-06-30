<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>スキル変更</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/skillChange.css">

</head>
<body>

	<div class="skill-page">

		<div class="skill-panel">

			<h1>SKILL CHANGE</h1>
			<p class="sub-title">スキル変更</p>

			<div class="current-skill-box">
				<h2>現在のスキル</h2>

				<p>
					<span>スキル名</span>
					<c:out value="${currentSkill.skillName}"/>
				</p>

				<p>
					<span>効果</span>
					<c:out value="${currentSkill.skillEffect}"/>
				</p>
			</div>

			<c:if test="${not empty message2}">
				<p class="message"><c:out value="${message2}"/></p>
			</c:if>

			<form action="SkillChangeServlet" method="post" class="skill-form">

				<h2>変更するスキルを選択</h2>

				<div class="skill-list">

					<c:forEach var="skill" items="${skillList}">

						<label class="skill-card">
							<input type="radio" name="skillId"
								value="${skill.skillId}"
								<c:if test="${skill.skillId == sessionScope.loginPlayer.skillId}">
									checked
								</c:if>
								required>

							<div class="skill-card-body">
								<div class="skill-name">
									<c:out value="${skill.skillName}"/>
								</div>

								<div class="skill-effect">
									<c:out value="${skill.skillEffect}"/>
								</div>
							</div>
						</label>

					</c:forEach>

				</div>

				<input type="submit" value="スキルを変更する" class="main-button">

			</form>

			<form action="TopServlet" method="get" class="back-form">
				<input type="submit" value="戻る" class="back-button">
			</form>

		</div>

	</div>

</body>
</html>