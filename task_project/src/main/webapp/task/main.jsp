<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>과제 목록</title>
<style>
	body {
		margin: 0;
		padding-top: 12vh;
		padding-bottom: 10vh;
		display: flex;
		justify-content: center;
	}
	.list-box {
		width: 800px;
		max-width: 90%;
		text-align: center;
	}
	.header-box {
		position: relative;
	}
	.left-btns {
		position: absolute;
		left: 10px;
		top: 50%;
		transform: translateY(-50%);
		display: flex;
		gap: 6px;
	}
	.logout-btn {
		position: absolute;
		right: 10px;
		top: 50%;
		transform: translateY(-50%);
	}
	.list-box table {
		width: 100%;
		margin: 0 auto 20px auto;
		border-collapse: collapse;
	}
	.list-box th, .list-box td {
		padding: 10px 12px;
	}
	.list-box td a {
		text-decoration: none;
		color: #333;
	}
	.list-box td a:hover {
		text-decoration: underline;
	}
</style>
<script type="text/javascript">
	document.addEventListener('DOMContentLoaded', function() {
		let subjectBtn = document.querySelector('#subjectBtn');
		subjectBtn.addEventListener('click', function() {
			location.href = '${ pageContext.request.contextPath }/task/subject.do';
		});

		let addBtn = document.querySelector('#addTask');
		addBtn.addEventListener('click', function() {
			location.href = '${ pageContext.request.contextPath }/task/addTask.do';
		});

		let logoutBtn = document.querySelector('#logoutBtn');
		logoutBtn.addEventListener('click', function() {
			location.href = '${ pageContext.request.contextPath }/member/logout.do';
		});
	});
</script>
</head>
<body>
	<div class="list-box">
		<hr>
		<div class="header-box">
			<div class="left-btns">
				<button type="button" id="subjectBtn">과목 관리</button>
				<button type="button" id="addTask">과제 추가</button>
			</div>
			<h2>과제 목록</h2>
			<button type="button" id="logoutBtn" class="logout-btn">로그아웃</button>
		</div>
		<hr>
		<br>
		<table border="1">
			<tr>
				<th width="15%">과목</th>
				<th>제목</th>
				<th width="16%">기간</th>
				<th width="20%">등록일</th>
				<th width="12%">상태</th>
			</tr>
			<c:choose>
				<c:when test="${ empty taskList }">
					<tr>
						<td colspan="5">등록된 과제가 없습니다.</td>
					</tr>
				</c:when>
				<c:otherwise>
					<c:forEach var="task" items="${ taskList }">
						<tr>
							<td>${ task.subjectName }</td>
							<td>
								<a href="${ pageContext.request.contextPath }/task/detail.do?taskNo=${ task.taskNo }">
									<c:out value="${ task.title }"/>
								</a>
							</td>
							<td>${ task.dueDate }</td>
							<td>${ task.regDate }</td>
							<td>${ task.isCompleted == 'Y' ? '완료' : '미완료' }</td>
						</tr>
					</c:forEach>
				</c:otherwise>
			</c:choose>
		</table>
	</div>
</body>
</html>