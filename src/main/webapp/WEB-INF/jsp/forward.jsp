<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Human" %>
<%
Human human = (Human)request.getAttribute("human");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>フォワードの実験</title>
</head>
<body>
<h1>リクエストスコープからインスタンスを取得</h1>
<p>
フォワードされたページです
</p>
<p>
<%=human.getName() %>: <%=human.getAge() %>
</p>

</body>
</html>