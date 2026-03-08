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
	<title>我的读后感</title>
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">我的读后感</span>
		<a href="client.jsp">返回</a>
	</div>
	<div class="app-main">
		<div class="entry-btns" style="margin-bottom:20px;">
			<button type="button" id="btnHistory" class="entry-btn primary">历史</button>
			<button type="button" id="btnNew" class="entry-btn">新建读后感</button>
		</div>
		<!-- 历史列表 -->
		<div id="viewHistory" style="display:none;">
			<h3 style="font-size:14px; margin-bottom:12px;">已提交的读后感</h3>
			<ul id="reflectionList" style="list-style:none; padding:0;"></ul>
			<p id="historyEmpty" style="display:none; color:#888; font-size:12px;">暂无历史记录</p>
		</div>
		<!-- 新建表单 -->
		<div id="viewNew" style="display:none;">
			<h3 style="font-size:14px; margin-bottom:12px;">写读后感</h3>
			<form id="formNew">
				<div style="margin-bottom:12px;">
					<label style="display:block; font-size:12px; margin-bottom:4px;">选择讲坛（需已观看）</label>
					<select id="selFid" required style="width:100%; padding:8px; font-size:14px;">
						<option value="">-- 请选择讲坛 --</option>
					</select>
				</div>
				<div style="margin-bottom:12px;">
					<label style="display:block; font-size:12px; margin-bottom:4px;">读后感内容（最多1000字）</label>
					<textarea id="txtContent" rows="12" maxlength="1000" placeholder="请输入读后感内容..." style="width:100%; padding:10px; font-size:14px; box-sizing:border-box; resize:vertical;"></textarea>
					<span id="charCount" style="font-size:12px; color:#888;">0 / 1000</span>
				</div>
				<button type="submit" id="btnSubmit" class="entry-btn primary">提交</button>
			</form>
			<p id="newEmpty" style="display:none; color:#888; font-size:12px;">暂无可写读后感的讲坛，请先观看讲坛。</p>
		</div>
	</div>
<script>
var forumNames = {};
$.get("ticket/listForums.do", function(data){
	var arr = data.forums || [];
	for(var i=0;i<arr.length;i++){ forumNames[arr[i].fid] = arr[i].name || arr[i].fid; }
}, "json");

function escapeHtml(s){ if(!s) return ""; var d=document.createElement("div"); d.textContent=s; return d.innerHTML; }
function showView(name){
	$("#viewHistory, #viewNew").hide();
	if(name==="history"){
		$("#viewHistory").show();
		loadHistory();
	}else{
		$("#viewNew").show();
		loadNewForm();
	}
}

function loadHistory(){
	$.get("lecture/listMyReflections.do", function(data){
		var arr = data.reflections || [];
		var ul = $("#reflectionList");
		ul.empty();
		if(arr.length===0){ $("#historyEmpty").show(); return; }
		$("#historyEmpty").hide();
		for(var i=0;i<arr.length;i++){
			var r = arr[i];
			var fname = forumNames[r.fid] || ("讲坛 "+r.fid);
			var scoreStr = r.score>=0 ? "评分："+r.score : "待评分";
			ul.append("<li style='padding:12px 0; border-bottom:1px solid #eee;'><b>"+escapeHtml(fname)+"</b> "+scoreStr+" 提交："+escapeHtml(r.submitTime||"")+"<br><span style='font-size:12px; color:#666;'>"+(escapeHtml(r.content||"").substring(0,100))+(r.content&&r.content.length>100?"...":"")+"</span></li>");
		}
	}, "json");
}

function getUrlParam(name){
	var m = location.search.match(new RegExp("[?&]"+name+"=([^&]*)"));
	return m ? decodeURIComponent(m[1]) : "";
}

function loadNewForm(){
	var preselectFid = getUrlParam("fid");
	$.when(
		$.get("ticket/listForums.do"),
		$.get("lecture/listWatchRecords.do"),
		$.get("lecture/listMyReflections.do")
	).done(function(forumsResp, watchResp, reflectResp){
		var arr = (forumsResp[0].forums || []);
		for(var i=0;i<arr.length;i++){ forumNames[arr[i].fid] = arr[i].name || arr[i].fid; }
		var records = (watchResp[0].records || []);
		var reflections = (reflectResp[0].reflections || []);
		var writtenFids = {};
		for(var i=0;i<reflections.length;i++){ writtenFids[reflections[i].fid] = true; }
		var canWrite = [];
		for(var j=0;j<records.length;j++){
			if(!writtenFids[records[j].fid]){ canWrite.push(records[j]); }
		}
		var sel = $("#selFid");
		sel.find("option:not(:first)").remove();
		var hasPreselect = false;
		for(var k=0;k<canWrite.length;k++){
			var rec = canWrite[k];
			var name = forumNames[rec.fid] || ("讲坛 "+rec.fid);
			sel.append("<option value='"+escapeHtml(rec.fid)+"'>"+escapeHtml(name)+"</option>");
			if(preselectFid && rec.fid===preselectFid) hasPreselect = true;
		}
		if(preselectFid && !hasPreselect){
			var pname = forumNames[preselectFid] || ("讲坛 "+preselectFid);
			sel.append("<option value='"+escapeHtml(preselectFid)+"'>"+escapeHtml(pname)+"（需先观看）</option>");
		}
		if(canWrite.length===0 && !preselectFid){
			$("#formNew").hide();
			$("#newEmpty").show();
			return;
		}
		$("#newEmpty").hide();
		$("#formNew").show();
		if(preselectFid) sel.val(preselectFid);
		$("#txtContent").val("");
		$("#charCount").text("0 / 1000");
	});
}

$("#txtContent").on("input", function(){
	var len = $(this).val().length;
	$("#charCount").text(len + " / 1000");
});

$("#formNew").on("submit", function(e){
	e.preventDefault();
	var fid = $("#selFid").val();
	var content = $("#txtContent").val().trim();
	if(!fid){ alert("请选择讲坛"); return; }
	if(content.length>1000){ alert("内容不能超过1000字"); return; }
	$("#btnSubmit").prop("disabled", true);
	$.ajax({
		url: "lecture/submitReflection.do",
		type: "post",
		dataType: "json",
		data: { fid: fid, content: content },
		success: function(resp){
			alert(resp.message || (resp.status==="SUCCESS" ? "提交成功" : "提交失败"));
			if(resp.status==="SUCCESS"){
				showView("history");
			}
		},
		complete: function(){ $("#btnSubmit").prop("disabled", false); }
	});
});

$("#btnHistory").on("click", function(){ showView("history"); });
$("#btnNew").on("click", function(){ showView("new"); });
if(getUrlParam("fid")) showView("new"); else showView("history");
</script>
</body>
</html>
