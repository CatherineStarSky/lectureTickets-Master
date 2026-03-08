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
	<title>我的观看记录</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">我的观看记录</span>
		<a href="client.jsp">返回</a>
	</div>
	<div class="app-main">
		<p style="font-size:12px;">已观看次数：<b id="watchCount">0</b></p>
		<ul id="watchList" style="list-style:none; padding:0; margin-top:12px;"></ul>
	</div>
<script>
$.get("lecture/listWatchRecords.do", function(data){
	var arr = data.records || [];
	$("#watchCount").text(arr.length);
	var ul = $("#watchList");
	for(var i=0;i<arr.length;i++){
		ul.append("<li style='padding:8px 0; border-bottom:1px solid #eee; font-size:12px;'>讲坛 "+arr[i].fid+" · 观看时间 "+(arr[i].watchTime||"")+"</li>");
	}
}, "json");
</script>
</body>
</html>
