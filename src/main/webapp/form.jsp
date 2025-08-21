<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ユーザー登録フォーム</title>
</head>
<body>
<form action="FormServlet" method="post">
名前：<input type="text" name="name" required><br>
メールアドレス：<input type="email" name="email"><br>
性別：
男<input type="radio" name="gender" value="0	">
女<input type="radio" name="gender" value="1">
無回答<input type="radio" name="gender" value="2"><br>

<input type="hidden" name="pageid" value="f1">
<input type="submit" value="登録">
</form>
<p>
<a href="FormServlet?hoge=foo">リンク</a>
</p>
</body>
</html>