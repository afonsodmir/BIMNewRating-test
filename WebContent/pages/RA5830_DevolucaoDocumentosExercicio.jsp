<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="com.via.app.ws.message.requests.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
			<jsp:include page="Imports.jsp" />
			<jsp:include page="Header.jsp" />
			<jsp:include page="Loading.jsp" />
			<jsp:include page="Menu.jsp" />

			<jsp:include page="Notification.jsp" />

	<%

	RA583Request  ra583request = (RA583Request) session.getAttribute("RA583Request");
	RA583Response ra583Response = (RA583Response) session.getAttribute("RA583Response");
	if(ra583Response == null){
	  ra583Response = new RA583Response();
	}
	if(ra583request == null){
	  ra583request = new RA583Request();
	}
	%>	
					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

								<div class="col-md-12  mb-5 client_info">
								<form action="../RA5830" id='form_RA5830' enctype="multipart/form-data" method="Post">
								<h3 class="m-3"> Devolução de Documentos do Exercicio ao Balcão</h3>

								<div class="col-sm-6 col-lg-4">
										<label>Ano do Exercicio/Versão:</label>
										<input type="search" name="EXERCICIO" class="col-sm-5 col-lg-3" maxlength="12"
											style="float: initial" value= "<%= ra583request.getEXERCICIO() != null  ? ra583request.getEXERCICIO() : "" %>" readonly />
								</div>		
								<div class="col-lg-3 col-md-6  d-flex mb-1">	
												<label>Versão:</label>
												<input type="search" name="VERSAO" class="
												 " maxlength="12"
												style="float: initial" value= "<%= ra583request.getVERSAO() != null  ? ra583request.getVERSAO() : "" %>" readonly />
								</div>								
									<div class="col-md-6 d-flex mb-3 ">
										<label>Motivo:</label>
											<select name="SELECT_MOTIVOS" class="col-md-1 w-50" maxlength="12"
												style="float: initial" >
											 <% 
												RA189Response ra583Listbox = (RA189Response) session.getAttribute("ra583Listbox");
												 if (ra583Listbox != null){ 
													for (RA189Occurs occurs : ra583Listbox.getRA189ListOccurs()) 
														{ 
														if(ra583Response.getRA583Output() != null && ra583Response.getRA583Output().getIDMOTIVODEV().trim().contentEquals(occurs.getDESCRITIVO().trim()) ){
															out.println("<option value=\""+occurs.getCAMPO()+"\" selected>"+occurs.getDESCRITIVO()+"</option>");
														}
														else{
															out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");						
														}
													}
												 }
											%>
											</select>		
									</div>
									<input type="hidden" name="TIPOCOMENT" id="TIPOCOMENT" value="18" />
									<input type="hidden" name="NOME" id="NOME" />
									<input type="file" 	 name="fileInput" id="fileInput" hidden /> 
									<div class="col-md-12  mb-5 justify-content-between">
										<textarea name="COMENTARIO" class="min-height" id="" placeholder="Justifique o parecer da operação (preenchimento obrigatório)"></textarea>
									</div>
									<div class="col-md-6 col-lg-5 d-flex mb-3 ">
										<button class="btn btn-white" type="button"  id="btupload">Adicionar anexo</button>
									</div>									
									<div class="col-md-5 d-flex mb-5 ">
										<button type="submit"  class="btn btn-white">Devolver Documentos</button>
										<button type="reset"  class="btn btn-white" value="Cancelar">Cancelar</button>
									</div>
							</form>
											<jsp:include page="VoltarInicio.jsp" />				
							</div>
						</div>	

						<script src="../js/RA5830_DevolucaoDocumentosExercicio.js"></script>
					</body>
