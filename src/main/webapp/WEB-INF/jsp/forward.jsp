<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
String name = (String)request.getAttribute("name");
String mail = (String)request.getAttribute("mail");
int age = (int)request.getAttribute("age");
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
<%=name %>: <%=mail %><br>
<%=age %>
</p>

</body>
</html>