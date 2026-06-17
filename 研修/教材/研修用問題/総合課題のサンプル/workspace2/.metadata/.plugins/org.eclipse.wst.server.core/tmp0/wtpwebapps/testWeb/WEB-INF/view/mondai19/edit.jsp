<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="bean.mondai19.ProductBean"%>
<%@ page import="dao.mondai19.ProductDAO"%>

<%
ProductDAO pd = new ProductDAO();
pd.connect();
ProductBean pb = pd.getDatum(request.getParameter("cd"));
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>編集</title>
<link rel='stylesheet' href='css/style.css'>
</head>
<body>
	<h2 class='content'>編集</h2>
	<form action="/testWeb/UpdateProduct?cd=<%=pb.getCd()%>" method='POST'>
		<h3>
			商品コード:
			<%=pb.getCd()%></h3>
		商品名<br> <input type='text' name='name' value=<%=pb.getName()%>><br>
		<br> 価格<br> <input type='text' name='price'
			value=<%=pb.getPrice()%>><br> 
		<br> <input class='btn' type='submit' value='更新'>
	</form>
	<a href="/testWeb/ReadProduct">戻る</a>
</body>
</html>
