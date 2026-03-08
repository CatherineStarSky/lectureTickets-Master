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
	<title>已发布讲坛</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">已发布讲坛</span>
		<a href="admin.jsp">返回管理端</a>
	</div>
	<div class="app-main">
		<div style="background:#fff; border-radius:8px; overflow:hidden; border:1px solid #eee;">
			<table style="width:100%; border-collapse:collapse; font-size:12px;">
				<thead><tr style="background:#f5f5f5;">
					<th style="padding:10px; text-align:left;">名称</th>
					<th style="padding:10px;">时间</th>
					<th style="padding:10px;">地点</th>
					<th style="padding:10px;">总/剩</th>
					<th style="padding:10px;">操作</th>
				</tr></thead>
				<tbody id="forumTable"></tbody>
			</table>
		</div>
	</div>
<script>
function escapeHtml(s){ if(!s) return ""; var d=document.createElement("div"); d.textContent=s; return d.innerHTML; }
$.get("ticket/listForums.do", function(data){
	var arr = data.forums || [];
	var tbody = $("#forumTable");
	for(var i=0;i<arr.length;i++){
		var f = arr[i];
		var tr = $("<tr/>").css("border-top","1px solid #eee");
		tr.append("<td style='padding:10px;'>"+(f.name||"")+"</td>");
		tr.append("<td style='padding:10px;'>"+(f.time||"")+"</td>");
		tr.append("<td style='padding:10px;'>"+(f.location||"")+"</td>");
		tr.append("<td style='padding:10px;'>"+(f.totalNum||0)+"/"+(f.num||0)+"</td>");
		tr.append("<td style='padding:10px;'><a href='addForum.jsp?fid="+f.fid+"'>编辑</a> <a href='javascript:void(0)' class='del-forum' data-fid='"+escapeHtml(f.fid)+"' data-name='"+escapeHtml(f.name||'')+"' style='margin-left:8px; color:#c00;'>删除</a></td>");
		tbody.append(tr);
	}
	$(document).on("click", ".del-forum", function(){
		var fid = $(this).data("fid");
		var name = $(this).data("name") || "";
		delForum(fid, name);
	});
}, "json");
function delForum(fid, name){
	if(!confirm('确定要删除讲坛《'+(name||'')+'》吗？删除后无法恢复。')) return;
	$.post("ticket/deleteForum.do", {fid: fid}, function(resp){
		alert(resp.message||"操作完成");
		if(resp.code==107) location.reload();
	}, "json");
}
</script>
</body>
</html>
