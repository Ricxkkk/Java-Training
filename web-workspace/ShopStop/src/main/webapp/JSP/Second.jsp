<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Session Implicit Objects</title>
</head>
<body>
<h1>Session Implicit Objects</h1>
<%
  String name =(String)session.getAttribute("user");
  out.print("<h2>Hello "+name+"</h2>");

%>

</body>
</html>