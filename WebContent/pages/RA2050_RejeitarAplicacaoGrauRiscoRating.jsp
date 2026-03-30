<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="com.via.app.ws.message.requests.*"%>	
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	<jsp:include page="Imports.jsp" />
	<jsp:include page="Header.jsp" />
	<jsp:include page="Loading.jsp" />
	<jsp:include page="Notification.jsp" />


<%
RA109Response ra109Response = (RA109Response) session.getAttribute("RA109Response");
													
if(ra109Response == null){
  ra109Response = new RA109Response();
}
RA205Request ra205Request = (RA205Request) session.getAttribute("RA205Request");
if(ra205Request == null){
  ra205Request = new RA205Request();
}
%>	
				 <jsp:include page="Notification.jsp"/> 

					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12  mt-6">
    		<form action="../RA2050" id='form_RA2050' enctype="multipart/form-data" method="Post">
								<h3 class="m-3"> Rejeitar Aplicação de Grau de Risco ao Rating</h3>


							

									<div class="col-md-12 row mb-5 ">
										<div class="col-lg-2 col-md-5 d-flex mb-1">
											<label>ID Cláculo Grau de Risco:</label>
											<input type="search" name="IDGR" class="col-lg-4 col-md-5 " maxlength="12"
											style="float: initial" value="<%=ra205Request.getIDGR() %>" readonly />
										</div>
									
									</div>
									<input type="hidden" name="TIPOCOMENT" id="TIPOCOMENT" value="03" />
									<input type="hidden" name="NOME" id="NOME" />
									<input type="file" 	 name="fileInput" id="fileInput" hidden /> 

									<div class="col-md-12 mb-5 justify-content-between">
										<label for=""> Parecer: </label>
										<textarea name="COMENTARIO" class="min-height" id=""></textarea>
									</div>
									<div class="col-md-6 col-lg-5 d-flex mb-3 ">
										<button class="btn btn-white" type="button"  id="btupload">Adicionar anexo</button>
									</div>
									<div class="col-md-8 col-lg-5 d-flex  ">
										<button type="submit" class="btn btn-white">Solicitar Cancelamento</button>
										<button type="reset" class="btn btn-white" value="Cancelar">Cancelar</button>
									</div>
								</form>	
														<jsp:include page="VoltarInicio.jsp" />
							</div>
						</div>
						<script src="../js/RA2050_RejeitarAplicacaoGrauRiscoRating.js"></script>
					</body>
