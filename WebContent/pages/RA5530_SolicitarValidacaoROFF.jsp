<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.requests.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	<jsp:include page="Imports.jsp" />
	<jsp:include page="Header.jsp" />
	<jsp:include page="Loading.jsp" />
	<jsp:include page="Notification.jsp" />

					<%

RA553Request ra553Request = (RA553Request) session.getAttribute("RA553Request");
if(ra553Request == null){
  ra553Request = new RA553Request();
}
%>

					<body class="demo_body">
					<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11 pt-5">

							<div class="client_info table-client-data custom-border-top mt-4 col-md-12  ">
    		<form action="../RA5530" id='form_RA5530' enctype="multipart/form-data" method="Post">
														 


								

				<div class="d-flex flex-column">
					<h3 class="m-3"> Solicitar Validação ROFF </h3>
					<div class="d-flex flex-column gap-3">
					
					<div class="col-md-6 d-flex">
							<label>Ano Fiscal:</label>
							<input type="search" name="EXERCICIO" class="col-lg-2 col-sm-6 " maxlength="12" value="<%=ra553Request.getEXERCICIO() %>" readonly
								style="float: initial" />
							<label>Versão:</label>
							<input type="search" name="VERSAO" class="col-lg-2 col-sm-6 " maxlength="12" value="<%=ra553Request.getVERSAO() %>" readonly
							style="float: initial" />	
					</div>
		
						<input type="hidden" name="TIPOCOMENT" id="TIPOCOMENT" value="19" />
						<input type="hidden" name="NOME" id="NOME" />
						<div class="col-md-12  mb-5 justify-content-between">
							<label for=""> Solicitar Validação de documento do Exercício: </label>
							<textarea name="COMENTARIO" class="min-heigth" id=""></textarea>
						</div>
						<div class="col-lg-5 d-flex mb-3 ">
							<button  type="submit" class="btn btn-white">Solicitar Validação</button>
							<button  type="reset"  class="btn btn-white">Limpar</button>
						</div>
					</div>
				</div>
				</form>	
						<jsp:include page="VoltarInicio.jsp" />															  
							</div>
						</div>
						

					</body>