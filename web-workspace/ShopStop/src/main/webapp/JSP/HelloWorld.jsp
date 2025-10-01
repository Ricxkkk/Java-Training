<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My first JSP</title>
</head>
<body style="background-color: aqua">

<h1>Hello World from JSP</h1>  <!-- Static Content -->
<hr>
<!-- Scriplet used to generate Dynamic content   -->
<%
out.print("Hello from Java Scriplet<br>");
out.print("Your IP address is : "+request.getRemoteAddr());
%>
<!-- JSP Expressions  -->

<p><strong>Today's Date is : <%= new java.util.Date().toLocaleString() %></strong></p>
<p><strong>The Sum of 10 & 20 is : <%= 10+20 %></strong>

<div class="footer-style">
<jsp:include page="Footer.jsp"></jsp:include>    <!-- Include Directive -->
</div>
</body>
</html>