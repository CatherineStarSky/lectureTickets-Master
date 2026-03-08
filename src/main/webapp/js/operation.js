function pop_loginBox(){
	$("#cover").show();
	$("#loginPanel").show();
	$("#registerPanel").hide();
	$("#modalTitle").text("登录");
}

function close_loginBox(){
	$("#cover").hide();
}

function switchDiv(){
	if($("#registerPanel").is(":visible")){
		$("#loginPanel").show();
		$("#registerPanel").hide();
		$("#modalTitle").text("登录");
	}else{
		$("#loginPanel").hide();
		$("#registerPanel").show();
		$("#modalTitle").text("注册");
		var isStudent = $("input[name='regType']:checked").val()==="student";
		$("#counselorReg").toggle(!isStudent);
		$("#studentReg").toggle(isStudent);
	}
}
