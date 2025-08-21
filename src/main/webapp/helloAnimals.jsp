<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>こんにちは、動物たち</title>
</head>
<body>
<form action="AnimalServlet" method="POST">
<label>動物のなまえ</label>
<input type="text" name="name"><br>
<label>住んでるところ</label>
<input type="text" name="area"><br>
<label>重さ（kg）</label>
<input type="text" name="weight"><br>
<input type="submit" value="登録">
</form>
</body>
</html>