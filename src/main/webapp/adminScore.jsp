<%@ page language="java" pageEncoding="utf-8"%>
<%@ page import="lab.io.rush.dto.SessionUser" %>
<%
SessionUser user = (SessionUser)session.getAttribute("user");
if(user == null || !"COUNSELOR".equals(user.getUserType().name())){
	response.sendRedirect("index.jsp");
	return;
}
%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<title>评分 - 审阅读后感</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">评分 · 审阅读后感</span>
		<a href="admin.jsp">返回管理端</a>
	</div>
	<div class="app-main">
		<h2 style="font-size:16px; margin-bottom:16px;">待审阅读后感（评分>=60 记 1 学分）</h2>
		<div style="background:#fff; border-radius:8px; overflow:hidden; border:1px solid #eee;">
			<table style="width:100%; border-collapse:collapse; font-size:12px;">
				<thead><tr style="background:#f5f5f5;">
					<th style="padding:10px; text-align:left;">学生</th>
					<th style="padding:10px; text-align:left;">讲坛</th>
					<th style="padding:10px; text-align:left;">内容</th>
					<th style="padding:10px;">提交时间</th>
					<th style="padding:10px;">操作</th>
				</tr></thead>
				<tbody id="pendingTable"></tbody>
			</table>
		</div>
		<p id="emptyTip" style="display:none; color:#888; font-size:12px; margin-top:12px;">暂无待审阅内容</p>
	</div>
<script>
function load(){
	$.get("lecture/listPendingReflections.do", function(data){
		var arr = data.pending || [];
		var tbody = $("#pendingTable");
		tbody.empty();
		if(arr.length===0){ $("#emptyTip").show(); return; }
		$("#emptyTip").hide();
		for(var i=0;i<arr.length;i++){
			var r = arr[i];
			var tr = $("<tr/>").css("border-top","1px solid #eee");
			tr.append("<td style='padding:10px;'>"+escapeHtml(r.uid||"")+"</td>");
			tr.append("<td style='padding:10px;'>"+escapeHtml(r.forumName||r.fid||"")+"</td>");
			tr.append("<td style='padding:10px; max-width:240px; word-break:break-all;'>"+escapeHtml((r.content||"").substring(0,80))+(r.content&&r.content.length>80?"...":"")+" <a href='viewReflection.jsp?id="+escapeHtml(r.id)+"' target='_blank' style='font-size:11px; margin-left:4px;'>查看全文</a></td>");
			tr.append("<td style='padding:10px; white-space:nowrap;'>"+escapeHtml(r.submitTime||"")+"</td>");
			tr.append("<td style='padding:10px;'><input type='number' min='0' max='100' id='s_"+r.id+"' value='60' style='width:50px;'> <button onclick=\"score('"+r.id+"')\">评分</button></td>");
			tbody.append(tr);
		}
	}, "json");
}
function escapeHtml(s){ if(!s) return ""; var d=document.createElement("div"); d.textContent=s; return d.innerHTML; }
function score(id){
	var v = parseInt($("#s_"+id).val(),10);
	if(isNaN(v) || v<0 || v>100){ alert("请输入0-100的分数"); return; }
	$.ajax({ url: "lecture/scoreReflection.do", type: "post", dataType: "json", data: {reflectionId: id, score: v},
		success: function(resp){ alert(resp.message||"操作完成"); load(); }
	});
}
$(load);
</script>
</body>
</html>
