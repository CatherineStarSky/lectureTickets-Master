/**
 * 注册用户（辅导员/学生）
 */
function registerUser() {
	var regType = $("input[name='regType']:checked").val();
	if (regType === "counselor") {
		var cid = $("#registerPanel input[name='cid']").val();
		var name = $("#registerPanel input[name='counselorName']").val();
		var password = $("#registerPanel input[name='regPassword']").val();
		var repassword = $("#registerPanel input[name='regRepassword']").val();
		if (!cid || !name) {
			alert("请填写辅导员ID和姓名！");
			return;
		}
		if (password != repassword) {
			alert("两次输入的密码不同！");
			return;
		}
		if (!validatePassword(password)) {
			alert("密码的长度必须介于6跟12之间");
			return;
		}
		$.ajax({
			url: "user/registerCounselor.do",
			type: "post",
			async: false,
			dataType: "json",
			data: { "cid": cid, "name": name, "password": password },
			success: function(data) {
				if (data.code == 101 || data.code == "101") {
					$("#registerPanel input").val("");
					alert("恭喜您," + data.message);
					switchDiv();
				} else
					alert("很遗憾," + data.message);
			},
			complete: function() {
				$("#registerPanel input[name='regPassword'], #registerPanel input[name='regRepassword'], #registerPanel input[name='studentPassword'], #registerPanel input[name='studentRepassword']").val("");
			}
		});
	} else {
		var sid = $("#registerPanel input[name='sid']").val();
		var name = $("#registerPanel input[name='studentName']").val();
		var email = $("#registerPanel input[name='studentEmail']").val() || "";
		var password = $("#registerPanel input[name='studentPassword']").val();
		var repassword = $("#registerPanel input[name='studentRepassword']").val();
		if (!sid || !name) {
			alert("请填写学生ID和学生姓名！");
			return;
		}
		if (email && !validateEmail(email)) {
			alert("请填写正确的邮箱格式！");
			return;
		}
		if (password != repassword) {
			alert("两次输入的密码不同！");
			return;
		}
		if (!validatePassword(password)) {
			alert("密码的长度必须介于6跟12之间");
			return;
		}
		$.ajax({
			url: "user/registerStudent.do",
			type: "post",
			async: false,
			dataType: "json",
			data: { "sid": sid, "name": name, "password": password, "email": email },
			success: function(data) {
				if (data.code == 101 || data.code == "101") {
					$("#registerPanel input").val("");
					alert("恭喜您," + data.message);
					switchDiv();
				} else
					alert("很遗憾," + data.message);
			},
			complete: function() {
				$("#registerPanel input[type='password']").val("");
			}
		});
	}
}

/**
 * 验证email合法性
 * @param email
 * @returns {Boolean}
 */
function validateEmail(email) {
	var reg = /^([a-zA-Z0-9]+[_|\_|\.]?)*[a-zA-Z0-9]+@([a-zA-Z0-9]+[_|\_|\.]?)*[a-zA-Z0-9]+\.[a-zA-Z]{2,3}$/;
	return reg.test(email);
}

/**
 * 验证密码合法性
 * @param password
 * @returns {Boolean}
 */
function validatePassword(password) {
	return !(password.length<6 || password.length>12)
}

/**
 * 登录（辅导员/学生）
 */
function login(){
	var loginType = $("input[name='loginType']:checked").val();
	var loginId = $("#loginPanel input[name='loginId']").val();
	var password = $("#loginPanel input[name='password']").val();
	if (!loginId || !password) {
		alert("请输入ID和密码！");
		return;
	}
	var url = loginType === "counselor" ? "user/loginCounselor.do" : "user/loginStudent.do";
	var param = loginType === "counselor"
		? { "cid": loginId, "password": password }
		: { "sid": loginId, "password": password };
	$.ajax({
		url: url,
		type: "post",
		async: false,
		dataType: "json",
		data: param,
		success: function(data) {
			if (data.code == 201 || data.code == "201") {
				if (loginType === "counselor")
					location.replace("admin.jsp");
				else
					location.replace("client.jsp");
			} else {
				alert("很遗憾," + data.message);
			}
		},
		complete: function() {
			$("#loginPanel input[name='password']").val("");
		}
	});
}

/**
 * 注销登出
 */
function logout(){
	$.ajax({
		url : "user/logout.do",
		type : "get",
		dataType:"json",
		async : false,
		success : function(data, status) {
			if(data.code == "301"){
				alert("恭喜您," + data.message);
				location.replace("index.jsp");
			}else
				alert("很遗憾," + data.message);
		}
	});
}
