<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>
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
	.form-box {
		text-align: center;
	}
	.form-box table {
		margin: 0 auto 16px auto; /* 테이블 자체를 가로 가운데 정렬 */
		border-collapse: collapse;
	}
	.form-box th, .form-box td {
		padding: 8px 12px;
	}
</style>
</head>
<body>
	<div class="form-box">
		<h1>회원가입</h1>
		<hr>
		<br>
		<form action="${ pageContext.request.contextPath }/member/joinProcess.do" method="post">
			<table border="1">
				<tr>
					<th>ID</th>
					<td><input type="text" name="id" required></td>
				</tr>
				<tr>
					<th>PASSWORD</th>
					<td><input type="password" name="password" required></td>
				</tr>
			</table>
			<button type="submit">회원가입</button>
		</form>
	</div>
</body>
</html>