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
	<title>浏览讲坛</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">浏览讲坛</span>
		<a href="client.jsp">返回</a>
	</div>
	<div class="app-main" style="min-height:calc(100vh - 100px); overflow-y:auto;">
		<div class="forum-list" id="forumList"></div>
		<p id="emptyTip" style="display:none; color:#888; text-align:center; padding:40px;">暂无讲坛</p>
	</div>
<script>
function escapeHtml(s){ if(!s) return ""; var d=document.createElement("div"); d.textContent=s; return d.innerHTML; }
$(function(){
	var ts = Date.now();
	$.when($.get("ticket/listForums.do?_="+ts), $.get("ticket/myPurchasedFids.do?_="+ts)).done(function(forumsResp, purchasedResp){
		var data1 = (forumsResp && forumsResp[0] !== undefined) ? forumsResp[0] : forumsResp;
		var data2 = (purchasedResp && purchasedResp[0] !== undefined) ? purchasedResp[0] : purchasedResp;
		var arr = (data1 && data1.forums) ? data1.forums : [];
		var purchasedSet = {};
		((data2 && data2.fids) ? data2.fids : []).forEach(function(fid){ purchasedSet[fid] = true; });
		var byFid = {};
		var order = [];
		for(var i=0;i<arr.length;i++){
			var f = arr[i];
			if(!f || !f.fid) continue;
			if(byFid[f.fid]) continue;
			byFid[f.fid] = f;
			order.push(f.fid);
		}
		$("#forumList").empty();
		if(order.length===0){ $("#emptyTip").show(); return; }
		$("#emptyTip").hide();
		var html = "";
		for(var j=0;j<order.length;j++){
			var f = byFid[order[j]];
			if(!f) continue;
			var ticketText = purchasedSet[f.fid] ? "已抢到票" : "剩"+(f.num||0)+"票";
			var thumb = f.imageUrl ? "<img src='"+escapeHtml(f.imageUrl)+"' alt=''>" : "";
			html += "<a href='forumDetail.jsp?fid="+escapeHtml(f.fid)+"' class='forum-card' data-fid='"+escapeHtml(f.fid)+"'><div class='thumb-wrap'>"+(thumb||"<div></div>")+"</div><div class='body'><div class='title'>"+escapeHtml(f.name||"讲坛")+"</div><div class='meta'><span>"+escapeHtml(f.time||"")+"</span><span>"+escapeHtml(f.location||"")+"</span><span>"+escapeHtml(ticketText)+"</span></div></div></a>";
		}
		$("#forumList").html(html);
	});
});
</script>
</body>
</html>
