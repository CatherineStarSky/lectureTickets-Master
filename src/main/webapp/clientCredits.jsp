<%@ page language="java" pageEncoding="utf-8"%>
<%@ page import="lab.io.rush.dto.SessionUser" %>
<%
SessionUser user = (SessionUser)session.getAttribute("user");
if(user == null || !"STUDENT".equals(user.getUserType().name())){
	response.sendRedirect("index.jsp");
	return;
}
%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<title>我的学分</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">我的学分</span>
		<a href="client.jsp">返回</a>
	</div>
	<div class="app-main">
		<p style="font-size:16px;">当前学分：<b id="credits" style="font-size:24px; color:#1a5fb4;">0</b></p>
	</div>
<script>
$.get("lecture/getCredits.do", function(data){
	$("#credits").text(data.credits || 0);
}, "json");
</script>
</body>
</html>
