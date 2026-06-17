<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="bean.mondai19.ProductBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>商品登録</title>
<link rel='stylesheet' href='css/style.css'>
</head>
<body>
	<h1 class="content">商品を登録してください</h1>
	<h2>商品一覧</h2>
	<div>
		<table>
			<tr>
				<th>商品コード</th>
				<th>商品名</th>
				<th>詳細</th>
				<th>編集</th>
				<th>削除</th>
			</tr>
			<%
			for (ProductBean pb : (ArrayList<ProductBean>) request.getAttribute("productList")) {
			%>
			<tr>
				<td><%=pb.getCd()%></td>
				<td><%=pb.getName()%></td>
				<td><a href="/testWeb/ShowProductDetail?cd=<%=pb.getCd()%>">詳細</a></td>
				<td><a href="/testWeb/ShowEditProduct?cd=<%=pb.getCd()%>">編集</a></td>
				<td><a href="/testWeb/DeleteProduct?cd=<%=pb.getCd()%>">削除</a></td>
			</tr>
			<%
			}
			%>
		</table>
		<br>
	</div>
	<p class="content">新規商品登録</p>
	<form action="/testWeb/CreateProduct" method='POST'>
		商品コード<br> <input type='text' name='cd'
			placeholder='商品コード'><br> <br> 商品名<br>
		<input type='text' name='name' placeholder='商品名を入力してください'><br>
		<br> 価格<br>
		<input type='text' name='price' placeholder='価格を入力してください'><br>
		<br> <input class='btn' type='submit' value='新規登録'>
	</form>
</body>
</html>
