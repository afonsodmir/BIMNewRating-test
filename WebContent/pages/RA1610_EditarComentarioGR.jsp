<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
			<jsp:include page="Imports.jsp" />
			<jsp:include page="Header.jsp" />
			<jsp:include page="Loading.jsp" />
			<jsp:include page="Menu.jsp" />

			<jsp:include page="Notification.jsp" />


<%
RA109Response ra109Response = (RA109Response) session.getAttribute("RA109Response");
String IDGR = (String) session.getAttribute("IDGR");
if(ra109Response == null){
  ra109Response = new RA109Response();
}
RA161Response ra161Response = (RA161Response) session.getAttribute("RA161Response");
if(ra161Response == null){
  ra161Response = new RA161Response();
}
%>				
					<body class="demo_body">

						<div class="main col-sm-11">
							
							<div class="  client_info custom-border-top col-md-12  mt-6">
								<form action="../RA1610" id='form_RA1610' enctype="multipart/form-data" method="Post">
								
									<h3 class="m-3  "> Editar Comentário (Cálculo de GR) </h3>
								
								<div class="col-md-12 row mb-5">
								
									<div class="col-md-6 col-lg-4 d-flex ">
									<label>ID Cálculo de Grau de Risco:</label>
										<input type="search" name="IDGR" class="col-md-3  " maxlength="12" style="float: initial" value="<%=IDGR  %>" readonly />
										</div>	
								</div>		
								<input type="hidden" name="IDCOMENT" id="IDCOMENT" value="<%=ra161Response.getRA161Output().getIDCOMENT() %>" />
								<input type="hidden" name="TIPOCOMENT" id="TIPOCOMENT" value="00" />
								<input type="hidden" name="NOME" id="NOME" />
								<input type="file" 	 name="fileInput" id="fileInput" hidden /> 
								<div class="col-md-12  mb-5 float-left">
								<label>Anexo:</label>
									<% if(!ra161Response.getRA161Output().getNPRODIGITA().isEmpty() && !ra161Response.getRA161Output().getNPRODIGITA().contentEquals("0000000000")){   %> 
										<span><a href="../GetDigita?processo=<%=ra161Response.getRA161Output().getNPRODIGITA() %>&filename=<%=ra161Response.getRA161Output().getNOMESERVIDOR() %>" class='linkDownload'><%=ra161Response.getRA161Output().getNOME() %></a></span>
									<%} else { %>
										<span><a href="../LocalFilesDownload?filename=<%=ra161Response.getRA161Output().getNOMESERVIDOR()%>" class="linkDownload" ><%=ra161Response.getRA161Output().getNOME() %></a></span>
									<% }  %>
									<div class="col-md-12  mb-5 mt-5 ">
										<label>Comentário:</label>	
										<% 
													String comentario = ra161Response.getRA161Output().getCOMENTARIO().replaceAll("[\\r\\n]+", "&#013;");
													comentario = ra161Response.getRA161Output().getCOMENTARIO().replaceAll("[\\n]+", "&#013;");
										 %>	
										<textarea name="COMENTARIO" class="min-height" id="comentario" ><%=comentario %></textarea>
										</div>
									<div class="col-md-6 col-lg-4 d-flex mb-3 ">
										<button class="btn btn-white" type="button" id="btupload">Adicionar anexo</button>
									</div>
									<div class="col-md-6 col-lg-4 d-flex mb-5 ">
										<button class="btn btn-white" type="submit" value="Editar" >Editar</button>
										<button class="btn btn-white" type="reset" value="Cancelar" >Cancelar</button>
									</div>

								</div>
								</form>	
								<jsp:include page="VoltarInicio.jsp" />
							</div>								
						</div>
				</body>
		<script src="../js/RA1610_EditarComentarioGR.js"></script>