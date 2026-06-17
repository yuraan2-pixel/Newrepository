<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="bean.mondai19.ProductBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel='stylesheet' href='css/style.css'>
</head>
<body>
	<h2>商品詳細</h2>
	<%
	for (ProductBean pb : (ArrayList<ProductBean>) request.getAttribute("productList")) {
	%>
	<p class="content">商品コード:</p><%=pb.getCd()%>
	<hr>
	<p class='content'>商品名:</p><%=pb.getName()%>
	<p class='content'>価格:</p><%=pb.getPrice()%>
	<%
	}
	%>
	<p>
		<a href="/testWeb/ReadProduct">戻る</a>
	</p>

</body>
</html>
