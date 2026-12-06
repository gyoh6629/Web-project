<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>과제 추가</title>
<style>
	body {
		margin: 0;
		padding-top: 15vh;
		padding-bottom: 10vh;
		display: flex;
		justify-content: center;
	}
	.form-box {
		width: 600px;
		max-width: 90%;
		text-align: center;
	}
	.form-box table {
		width: 100%;
		margin: 0 auto 20px auto;
		border-collapse: collapse;
	}
	.form-box th, .form-box td {
		padding: 10px 12px;
	}
	.form-box td {
		text-align: left;
	}
	.form-box input[type="text"],
	.form-box input[type="date"],
	.form-box select,
	.form-box textarea {
		width: 100%;
		box-sizing: border-box;
		padding: 6px 8px;
	}
	.form-box textarea {
		height: 150px;
		resize: vertical;
	}
</style>
</head>
<body>
	<div class="form-box">
		<hr>
		<h2>과제 추가</h2>
		<hr>
		<br>
		<form action="${ pageContext.request.contextPath }/task/addTaskProcess.do" method="post">
			<table border="1">
				<tr>
					<th width="20%">과목</th>
					<td>
						<select name="subjectNo" required>
							<option value="">과목 선택</option>
							<c:forEach var="subject" items="${ subjectList }">
								<option value="${ subject.subjectNo }">${ subject.subjectName }</option>
							</c:forEach>
						</select>
					</td>
				</tr>
				<tr>
					<th>제목</th>
					<td><input type="text" name="title" required></td>
				</tr>
				<tr>
					<th>마감일</th>
					<td><input type="date" name="dueDate" required></td>
				</tr>
				<tr>
					<th>내용</th>
					<td><textarea name="content"></textarea></td>
				</tr>
			</table>
			<button type="submit">등록</button>
			<button type="button" onclick="location.href='${ pageContext.request.contextPath }/task/list.do'">취소</button>
		</form>
	</div>
</body>
</html>