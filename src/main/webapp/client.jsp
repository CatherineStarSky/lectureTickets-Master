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
	<title>讲坛客户端</title>
	<link rel="stylesheet" href="css/app.css">
</head>
<body>
	<div class="app-header">
		<span class="title">讲坛客户端 · <%= user.getName() %></span>
		<span>
			<a href="index.jsp">返回首页</a>
			<a href="javascript:void(0)" onclick="logout()" style="margin-left:12px;">退出登录</a>
		</span>
	</div>
	<div class="app-main">
		<h2 style="font-size:16px; margin-bottom:20px;">学生功能入口</h2>
		<div class="entry-btns">
			<a href="forumList.jsp" class="entry-btn primary">浏览发布的讲坛</a>
			<a href="clientWatch.jsp" class="entry-btn">我的观看记录</a>
			<a href="clientReflection.jsp" class="entry-btn">我的读后感</a>
			<a href="clientCredits.jsp" class="entry-btn">我的学分</a>
		</div>
	</div>
	<script src="js/jquery-1.9.1.min.js"></script>
	<script>
	function logout(){
		$.get("user/logout.do", function(){
			location.href = "index.jsp";
		});
	}
	</script>
</body>
</html>
