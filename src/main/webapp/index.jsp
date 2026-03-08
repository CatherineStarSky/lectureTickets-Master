<%@ page language="java" pageEncoding="utf-8"%>
<%@ page import="lab.io.rush.dto.SessionUser" %>
<%
SessionUser _user = (SessionUser)session.getAttribute("user");
if(_user != null){
	if("COUNSELOR".equals(_user.getUserType().name())){
		response.sendRedirect("admin.jsp");
		return;
	}else if("STUDENT".equals(_user.getUserType().name())){
		response.sendRedirect("client.jsp");
		return;
	}
}
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>
<!DOCTYPE html>
<html>
<head>
	<base href="<%=basePath%>">
	<meta charset="utf-8">
	<title>讲坛抢票网</title>
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<link rel="stylesheet" href="css/app.css">
	<script src="js/jquery-1.9.1.min.js"></script>
	<script src="js/operation.js"></script>
	<script src="js/function.js"></script>
</head>
<body>
	<div class="app-header">
		<span class="title">讲坛抢票网</span>
		<a href="javascript:void(0)" onclick="pop_loginBox()">登录</a>
	</div>

	<div class="app-main" style="text-align:center; padding-top:60px;">
		<h2 style="font-size:18px; color:#333;">大学讲坛票务系统</h2>
		<p style="font-size:12px; color:#666; margin-top:8px;">请登录或注册后使用</p>
		<button onclick="pop_loginBox()" class="entry-btn primary" style="margin-top:24px; max-width:200px; margin-left:auto; margin-right:auto;">登录 / 注册</button>
	</div>

	<!-- 登录/注册弹窗：居中、小字体、可滚动 -->
	<div id="cover" class="modal-overlay" style="display:none;" onclick="if(event.target===this)close_loginBox()">
		<div class="modal-box" onclick="event.stopPropagation()">
			<div class="modal-header">
				<span id="modalTitle">登录</span>
				<span class="modal-close" onclick="close_loginBox()">&times;</span>
			</div>
			<div class="modal-body" style="max-height:70vh; overflow-y:auto;">
				<div id="loginPanel">
					<div class="row"><div class="radio-group">
						<label><input type="radio" name="loginType" value="counselor" checked> 辅导员</label>
						<label><input type="radio" name="loginType" value="student"> 学生</label>
					</div></div>
					<div class="row">
						<label id="loginIdLabel">辅导员ID</label>
						<input type="text" name="loginId" placeholder="请输入ID">
					</div>
					<div class="row">
						<label>密码</label>
						<input type="password" name="password" placeholder="请输入密码" autocomplete="off">
					</div>
					<div class="row">
						<button class="btn" onclick="login()">登 录</button>
					</div>
					<a class="link" onclick="switchDiv()">没有帐号？免费注册 &gt;&gt;</a>
				</div>
				<div id="registerPanel" style="display:none;">
					<div class="row"><div class="radio-group">
						<label><input type="radio" name="regType" value="counselor" checked> 辅导员</label>
						<label><input type="radio" name="regType" value="student"> 学生</label>
					</div></div>
					<div id="counselorReg">
						<div class="row"><label>辅导员ID</label><input type="text" name="cid"></div>
						<div class="row"><label>姓名</label><input type="text" name="counselorName"></div>
						<div class="row"><label>密码</label><input type="password" name="regPassword" autocomplete="new-password"></div>
						<div class="row"><label>重复密码</label><input type="password" name="regRepassword" autocomplete="new-password"></div>
					</div>
					<div id="studentReg" style="display:none;">
						<div class="row"><label>学生ID</label><input type="text" name="sid"></div>
						<div class="row"><label>学生姓名</label><input type="text" name="studentName"></div>
						<div class="row"><label>联系邮箱</label><input type="email" name="studentEmail" placeholder="选填，用于抢票提醒"></div>
						<div class="row"><label>密码</label><input type="password" name="studentPassword" autocomplete="new-password"></div>
						<div class="row"><label>重复密码</label><input type="password" name="studentRepassword" autocomplete="new-password"></div>
					</div>
					<div class="row">
						<button class="btn" onclick="registerUser()">注 册</button>
					</div>
					<a class="link" onclick="switchDiv()">&lt;&lt; 返回登录</a>
				</div>
			</div>
		</div>
	</div>

<script>
$(function(){
	$("input[name='loginType']").on("change", function(){
		$("#loginIdLabel").text($(this).val()==="counselor"?"辅导员ID":"学生ID");
	});
	$("input[name='regType']").on("change", function(){
		var isStudent = $(this).val()==="student";
		$("#counselorReg").toggle(!isStudent);
		$("#studentReg").toggle(isStudent);
	});
});
</script>
</body>
</html>
