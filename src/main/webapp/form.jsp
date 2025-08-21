<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>アンケートフォーム</title>
</head>
<body>
<form action="formCatch.jsp" method="post">
名前：<input type="text" name="name"><br>
メールアドレス：<input type="email" name="email"><br>
性別：
男<input type="radio" name="gender" value="0	">
女<input type="radio" name="gender" value="1">
無回答<input type="radio" name="gender" value="2"><br>
<input type="submit" value="送信">
</form>
</body>
</html>