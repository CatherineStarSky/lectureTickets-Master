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
	<title>讲坛详情</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">讲坛详情</span>
		<a href="forumList.jsp">返回列表</a>
	</div>
	<div class="app-main">
		<div class="forum-detail" id="detail">
			<div style="text-align:center; padding:40px;">加载中...</div>
		</div>
	</div>
<script>
var fid = "<%= fid %>";
$.when($.get("ticket/getForum.do", {fid: fid}), $.get("ticket/myPurchasedFids.do")).done(function(forumResp, purchasedResp){
	var f = forumResp[0];
	var purchasedFids = purchasedResp[0].fids || [];
	var hasPurchased = purchasedFids.indexOf(fid) >= 0;
	function esc(s){ if(!s) return ""; var d=document.createElement("div"); d.textContent=s; return d.innerHTML; }
	var cover = f.imageUrl ? "<img class='cover' src='"+esc(f.imageUrl)+"' alt=''>" : "";
	var num = f.num!=null ? f.num : 0;
	var grabBtn;
	if(hasPurchased){
		grabBtn = "<span class='btn-grab disabled'>已抢到票</span>";
	}else if(num > 0){
		grabBtn = "<a href='grabTicket.jsp?fid="+fid+"' class='btn-grab'>抢票</a>";
	}else{
		grabBtn = "<span class='btn-grab disabled'>暂无余票</span>";
	}
	$("#detail").html(
		cover +
		"<h2>"+esc(f.name||"讲坛")+"</h2>" +
		"<div class='info'>时间："+esc(f.time||"")+" | 地点："+esc(f.location||"")+" | 剩余票："+num+(hasPurchased?"（您已抢到）":"")+"</div>" +
		"<div class='intro'>"+esc(f.intro||"暂无简介")+"</div>" +
		"<div class='actions'>"+grabBtn+" <button onclick='doCheckIn()' class='btn-secondary'>打卡</button> <a href='clientReflection.jsp?fid="+fid+"' class='btn-secondary'>写读后感</a></div>"
	);
});
function doCheckIn(){
	$.post("lecture/checkIn.do", {fid: fid}, function(resp){ alert(resp.message); }, "json");
}
</script>
</body>
</html>
