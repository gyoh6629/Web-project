<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>과제 기록장</title>
<style>
	body {
		margin: 0;
		height: 100vh;
		box-sizing: border-box;
		padding-top: 25vh;
		display: flex;
		justify-content: center;
		align-items: flex-start;
	}
	.main-box {
		text-align: center;
	}
	.main-box h1 {
		font-size: 64px;       /* 기존 32px -> 2배 */
		margin: 0 0 32px 0;
	}
	.link-group {
		font-size: 32px;       /* 구분선('|') 크기도 함께 맞춤 */
	}
	.link-group a {
		text-decoration: none;
		color: #333;
		margin: 0 16px;        /* 글자 크기에 맞춰 좌우 간격 확대 */
		font-size: 32px;       /* 기존 16px -> 2배 */
	}
	.link-group a:hover {
		text-decoration: underline;
	}
</style>
</head>
<body>
	<c:choose>
		<c:when test="${ not empty memberId }">
			<c:redirect url="/task/main.do"/>
		</c:when>
		<c:otherwise>
			<div class="main-box">
				<h1>과제 기록장</h1>
				<div class="link-group">
					<a href="${ pageContext.request.contextPath }/member/login.do">로그인</a> |
					<a href="${ pageContext.request.contextPath }/member/join.do">회원가입</a>
				</div>
			</div>
		</c:otherwise>
	</c:choose>
</body>
</html>