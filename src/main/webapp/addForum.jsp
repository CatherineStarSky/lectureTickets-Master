<%@ page language="java" pageEncoding="utf-8"%>
<%@ page import="lab.io.rush.dto.SessionUser" %>
<%
SessionUser user = (SessionUser)session.getAttribute("user");
if(user == null || !"COUNSELOR".equals(user.getUserType().name())){
	response.sendRedirect("index.jsp");
	return;
}
String fid = request.getParameter("fid");
%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
	<title><%= fid != null ? "编辑" : "发布" %>讲坛</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title"><%= fid != null ? "编辑" : "发布" %>讲坛</span>
		<a href="admin.jsp">返回管理端</a>
	</div>
	<div class="app-main form-page">
		<form id="forumForm">
			<% if(fid != null){ %><input type="hidden" id="fid" value="<%= fid %>"><% } %>
			<div class="form-group"><label>讲坛名称</label><input type="text" id="name" required></div>
			<div class="form-group"><label>开始时间</label><input type="text" id="time" placeholder="yyyy-MM-dd HH:mm:ss" required></div>
			<div class="form-group"><label>开始抢票时间</label><input type="text" id="ticketGrabbingStartTime" placeholder="留空则随时可抢"></div>
			<div class="form-group"><label>地点</label><input type="text" id="location"></div>
			<div class="form-group"><label>总票数</label><input type="number" id="totalNum" value="100" min="1"></div>
			<div class="form-group"><label>持续时长(分钟)</label><input type="number" id="durationMinutes" value="120"></div>
			<div class="form-group"><label>打卡纬度</label><input type="text" id="latitude" placeholder="如 31.86"></div>
			<div class="form-group"><label>打卡经度</label><input type="text" id="longitude" placeholder="如 117.28"></div>
			<div class="form-group"><label>打卡半径(米)</label><input type="number" id="checkInRadiusMeters" value="100"></div>
			<div class="form-group"><label>封面图片URL</label><input type="text" id="imageUrl" placeholder="https://... 或 /images/xxx.jpg"></div>
			<div class="form-group"><label>简介</label><textarea id="intro" rows="4"></textarea></div>
			<div class="form-actions">
				<button type="button" class="btn" id="submitBtn" onclick="submitForm()"><%= fid != null ? "更新" : "发布" %></button>
				<a href="admin.jsp" style="margin-left:12px; font-size:12px;">取消</a>
			</div>
		</form>
	</div>
<script>
var fid = "<%= fid != null ? fid : "" %>";
$(function(){
	if(fid) loadForum();
});
function loadForum(){
	$.get("ticket/getForum.do", {fid: fid}, function(f){
		$("#name").val(f.name||"");
		$("#time").val(f.time||"");
		$("#ticketGrabbingStartTime").val(f.ticketGrabbingStartTime||"");
		$("#location").val(f.location||"");
		$("#totalNum").val(f.totalNum||100);
		$("#durationMinutes").val(f.durationMinutes||120);
		$("#latitude").val(f.latitude!=null?f.latitude:"");
		$("#longitude").val(f.longitude!=null?f.longitude:"");
		$("#checkInRadiusMeters").val(f.checkInRadiusMeters||100);
		$("#imageUrl").val(f.imageUrl||"");
		$("#intro").val(f.intro||"");
	}, "json");
}
function submitForm(){
	var name = $("#name").val();
	var time = $("#time").val();
	if(!name || !time){ alert("请填写讲坛名称与时间"); return; }
	var data = {
		name: name, time: time,
		location: $("#location").val()||"",
		totalNum: parseInt($("#totalNum").val())||100,
		intro: $("#intro").val()||"",
		imageUrl: $("#imageUrl").val()||"",
		durationMinutes: parseInt($("#durationMinutes").val())||120,
		checkInRadiusMeters: parseInt($("#checkInRadiusMeters").val())||100
	};
	var t = $("#ticketGrabbingStartTime").val();
	if(t) data.ticketGrabbingStartTime = t;
	var lat = $("#latitude").val();
	if(lat) data.latitude = parseFloat(lat);
	var lng = $("#longitude").val();
	if(lng) data.longitude = parseFloat(lng);
	var url = fid ? "ticket/updateForum.do" : "ticket/createForum.do";
	if(fid) data.fid = fid;
	$.ajax({
		url: url,
		type: "post",
		dataType: "json",
		data: data,
		success: function(resp){
			alert(resp.message||"操作完成");
			if(!fid) location.href="admin.jsp";
			else loadForum();
		}
	});
}
</script>
</body>
</html>
