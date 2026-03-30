<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title></title>
</head>
<body>
<%
HttpSession sessao = request.getSession(false);
if(sessao == null){
	response.sendRedirect("./pages/Login.jsp");
}else{
	Boolean isAuth = (Boolean)sessao.getAttribute("isAuthenticated");
	if(isAuth == null || !isAuth){
		response.sendRedirect("./pages/Login.jsp");
	}
	else{
		sessao.removeAttribute("listOccurs");
		response.sendRedirect("./pages/Home.jsp");
	}
}
%>
</body>
</html>