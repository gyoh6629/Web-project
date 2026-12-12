<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${ empty task ? '과제 추가' : '과제 상세' }</title>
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
		<h2>${ empty task ? '과제 추가' : '과제 상세' }</h2>
		<hr>
		<br>
		<form action="${ pageContext.request.contextPath }/task/${ empty task ? 'addTaskProcess.do' : 'detailProcess.do' }" method="post">
			<c:if test="${ not empty task }">
				<input type="hidden" name="taskNo" value="${ task.taskNo }">
			</c:if>
			<table border="1">
				<tr>
					<th width="20%">과목</th>
					<td>
						<select name="subjectNo" required>
							<option value="">과목 선택</option>
							<c:forEach var="subject" items="${ subjectList }">
								<option value="${ subject.subjectNo }" ${ subject.subjectNo == task.subjectNo ? 'selected' : '' }>
									${ subject.subjectName }
								</option>
							</c:forEach>
						</select>
					</td>
				</tr>
				<tr>
					<th>제목</th>
					<td><input type="text" name="title" value="${ task.title }" required></td>
				</tr>
				<tr>
					<th>내용</th>
					<td><textarea name="content" required>${ task.content }</textarea></td>
				</tr>
				<tr>
					<th>마감일</th>
					<td><input type="text" name="dueDate" value="${ task.dueDate }" required></td>
				</tr>
				<c:if test="${ not empty task }">
					<tr>
						<th>상태</th>
						<td>
							<label>
								<input type="radio" name="isCompleted" value="N" ${ task.isCompleted == 'N' ? 'checked' : '' }> 미완료
							</label>
							&nbsp;&nbsp;
							<label>
								<input type="radio" name="isCompleted" value="Y" ${ task.isCompleted == 'Y' ? 'checked' : '' }> 완료
							</label>
						</td>
					</tr>
				</c:if>
			</table>
			<button type="submit">${ empty task ? '등록' : '수정' }</button>
			<button type="button" onclick="location.href='${ pageContext.request.contextPath }/task/main.do'">취소</button>
		</form>
	</div>
</body>
</html>