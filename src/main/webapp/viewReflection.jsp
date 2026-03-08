<%@ page language="java" pageEncoding="utf-8"%>
<%@ page import="lab.io.rush.dto.SessionUser" %>
<%
SessionUser user = (SessionUser)session.getAttribute("user");
if(user == null || !"COUNSELOR".equals(user.getUserType().name())){
	response.sendRedirect("index.jsp");
	return;
}
String id = request.getParameter("id");
if(id == null || id.isEmpty()){ response.sendRedirect("adminScore.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<title>读后感全文</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">读后感全文</span>
		<a href="adminScore.jsp">返回审阅</a>
	</div>
	<div class="app-main">
		<div id="contentArea" style="padding:16px; background:#fff; border-radius:8px; border:1px solid #eee; white-space:pre-wrap; word-break:break-word; min-height:200px;">
			加载中...
		</div>
	</div>
<script>
var id = "<%= id %>";
$.get("lecture/getReflection.do", {id: id}, function(data){
	function esc(s){ if(!s) return ""; var d=document.createElement("div"); d.textContent=s; return d.innerHTML; }
	if(!data || !data.id){
		$("#contentArea").html("<p style='color:#888;'>未找到该读后感</p>");
		return;
	}
	var html = "<p style='font-size:12px; color:#666; margin-bottom:12px;'>讲坛："+esc(data.forumName||"")+" | 学生："+esc(data.uid||"")+" | 提交："+esc(data.submitTime||"")+"</p>";
	html += "<div style='font-size:14px; line-height:1.6;'>"+esc(data.content||"(无内容)")+"</div>";
	$("#contentArea").html(html);
}, "json");
</script>
</body>
</html>
