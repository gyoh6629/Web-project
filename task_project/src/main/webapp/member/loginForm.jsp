<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인</title>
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
		margin: 0 auto 16px auto;
		border-collapse: collapse;
	}
	.form-box th, .form-box td {
		padding: 8px 12px;
	}
</style>
</head>
<body>
	<div class="form-box">
		<h1>로그인</h1>
		<hr>
		<br>
		<form action="${ pageContext.request.contextPath }/member/loginProcess.do" method="post">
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
			<button type="submit">로그인</button>
		</form>
	</div>
</body>
</html>