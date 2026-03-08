<%@ page language="java" pageEncoding="utf-8"%>
<%@ page import="lab.io.rush.dto.SessionUser" %>
<%
SessionUser user = (SessionUser)session.getAttribute("user");
if(user == null || !"STUDENT".equals(user.getUserType().name())){
	response.sendRedirect("index.jsp");
	return;
}
String fid = request.getParameter("fid");
if(fid == null || fid.isEmpty()){ response.sendRedirect("forumList.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<title>抢票中</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">抢票</span>
		<a href="client.jsp">返回</a>
	</div>
	<div class="app-main grab-page">
		<div id="statusEl" class="status loading">抢票中...</div>
		<div id="msgEl" class="msg"></div>
		<a id="btnHome" href="client.jsp" class="btn-home" style="display:none;">返回主页</a>
	</div>
<script>
var fid = "<%= fid %>";
$(function(){
	$.ajax({
		url: "ticket/purchaseTicket.do",
		type: "get",
		dataType: "json",
		data: { fid: fid, num: 1 },
		success: function(resp){
			var code = resp.code || resp;
			var msg = resp.message || "";
			var statusEl = $("#statusEl");
			var msgEl = $("#msgEl");
			statusEl.removeClass("loading success fail");
			if(code == 101 || code == "101"){
				statusEl.addClass("success").text("抢票成功");
				msgEl.text(msg || "恭喜您，抢票成功！");
			} else {
				statusEl.addClass("fail").text("抢票失败");
				msgEl.text(msg || "很遗憾，抢票失败。");
			}
			$("#btnHome").show();
		},
		error: function(){
			$("#statusEl").removeClass("loading").addClass("fail").text("抢票失败");
			$("#msgEl").text("网络错误，请稍后重试。");
			$("#btnHome").show();
		}
	});
});
</script>
</body>
</html>
