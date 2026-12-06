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
		let addBtn = document.querySelector('#addTask');
		addBtn.addEventListener('click', function() {
			location.href = '${ pageContext.request.contextPath }/task/addTask.do';
		});
	});
</script>
</head>
<body>
	<div class="list-box">
		<hr>
		<h2>과제 목록</h2>
		<hr>
		<br>
		<table border="1">
			<tr>
				<th width="15%">과목</th>
				<th>제목</th>
				<th width="18%">기간</th>
				<th width="22%">등록일</th>
			</tr>
			<c:choose>
				<c:when test="${ empty taskList }">
					<tr>
						<td colspan="4">등록된 과제가 없습니다.</td>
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
						</tr>
					</c:forEach>
				</c:otherwise>
			</c:choose>
		</table>
		<button id="addTask">과제 추가</button>
	</div>
</body>
</html>