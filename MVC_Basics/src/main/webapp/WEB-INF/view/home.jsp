<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1><center>Hello World</center></h1>
	
	<%
		List<String> list = (List<String>) session.getAttribute("data");
	
		if(list!=null){
			for(String data:list){
	%>
	<h2>Name: <%=data %></h2>
	
	<%
			}
		}
	%>
</body>
</html>