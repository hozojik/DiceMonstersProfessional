<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="pagination">

	<c:set var="url" value="${param.pageUrl}" />

	<c:if test="${currentPage > 1}">

		<a class="page-btn" href="${url}&page=${currentPage - 1}"> ← 前へ </a>

	</c:if>

	<span class="page-current"> ${currentPage} / ${maxPage} </span>

	<c:if test="${hasNextPage}">

		<a class="page-btn" href="${url}&page=${currentPage + 1}"> 次へ → </a>

	</c:if>

</div>