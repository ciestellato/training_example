<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSPでデータを受け取り表示する</title>
</head>
<body>

<%
// 文字化け防止のため必ず文字コードを指定する
request.setCharacterEncoding("UTF-8");

// 送信データの取得
String name = request.getParameter("name");
String email = request.getParameter("email");
String gender = request.getParameter("gender");
%>

<h3>下記のデータを、JSPで受け取りました。</h3>
氏名：<%=name %><br>
メールアドレス：<%=email %><br>
性別：<%=gender %>

</body>
</html>