<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>과목 관리</title>
<style>
	body {
		margin: 0;
		padding-top: 10vh;
		padding-bottom: 10vh;
		display: flex;
		justify-content: center;
	}
	.form-box {
		text-align: center;
	}
	.form-box table {
		margin: 0 auto 16px auto;
		border-collapse: collapse;
	}
	.form-box th, .form-box td {
		padding: 8px 12px;
	}
</style>
<script>
	document.addEventListener('DOMContentLoaded', function() {
		document.querySelector('#subjectForm').addEventListener('submit', function(e) {
			const inputs = document.querySelectorAll('input[name="subjectName"]');
			const nameSet = new Set();

			for (let input of inputs) {
				const val = input.value.trim();
				if (val !== '') {
					if (nameSet.has(val)) {
						alert('중복된 과목명이 있습니다: ' + val);
						input.focus();
						e.preventDefault();
						return;
					}
					nameSet.add(val);
				}
			}

			if (nameSet.size === 0) {
				alert('최소 1개 이상의 과목을 입력해주세요.');
				inputs[0].focus();
				e.preventDefault();
			}
		});
	});
</script>
</head>
<body>
	<div class="form-box">
		<hr>
		<h2>과목 관리</h2>
		<hr>
		<br>
		<form id="subjectForm" action="${ pageContext.request.contextPath }/task/subjectProcess.do" method="post">
			<table border="1">
				<c:forEach var="i" begin="1" end="12">
					<c:set var="sub" value="${ subjectList[i - 1] }" />
					<tr>
						<th>과목 ${ i }</th>
						<td>
							<input type="hidden" name="subjectNo" value="${ sub.subjectNo }">
							<input type="text" name="subjectName" value="${ sub.subjectName }">
						</td>
					</tr>
				</c:forEach>
			</table>
			<button type="submit">저장</button>
			<c:if test="${ not empty subjectList }">
				<button type="button" onclick="location.href='${ pageContext.request.contextPath }/task/main.do'">돌아가기</button>
			</c:if>
		</form>
	</div>
</body>
</html>