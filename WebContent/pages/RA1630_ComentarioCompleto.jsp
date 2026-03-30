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
			<jsp:include page="Notification.jsp" />


<%

RA163Response ra163Response = (RA163Response) session.getAttribute("RA163Response");
if(ra163Response == null){
  ra163Response = new RA163Response();
}
%>					

					<body class="demo_body">
					<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12 mt-6  ">

								<h3 class="m-3"> Detalhe Comentário Completo (Cálculo de GR) </h3>

								<div class="col-md-12 justify-content-start row mb-3">
									<div class="col-sm-6 col-lg-3">
										<label>XNUC:</label>
										<input type="search" class="w-auto" name="CIF_CLIENT" maxlength="12"
											style="float: initial" value="<%=ra163Response.getRA163Output().getXNUC() %>"  disabled />
									</div>
									<div class="col-sm-7 col-lg-4">		
										<label>Origem do Comentário:</label>
										<input type="search" class="w-auto" name="CIF_CLIENT"  maxlength="12"
											style="float: initial" value="<%=ra163Response.getRA163Output().getORIGCOMENT() %>"  disabled />
									</div>
									<div class="col-sm-4 col-lg-4">
									<label>Data/Hora:</label>
									<input type="search" class="w-auto" name="CIF_CLIENT" maxlength="12"
										style="float: initial" value="<%=ra163Response.getRA163Output().getDATAHORA() %>"  disabled />
									</div>

								</div>

								<div class="col-md-12 ">
									<div class="col-md-12 d-flex justify-content-end mt-2">
										

										<label>ID Cálculo Grau de Risco:</label>
										<input type="search" name="CIF_CLIENT" class="col-md-3 col-lg-1" maxlength="12"
											style="float: initial" value="<%=ra163Response.getRA163Output().getIDGR() %>"  disabled />
	
									</div>
									<label>Anexo:</label>
									<% 
													String processo = ra163Response.getRA163Output().getNPRODIGITA().replaceFirst("^0+(?!$)", "");
												 if(!ra163Response.getRA163Output().getNPRODIGITA().isEmpty() && !ra163Response.getRA163Output().getNPRODIGITA().contentEquals("0000000000")){  
													String afterLastSlash;
													int lastSlashIndex = ra163Response.getRA163Output().getNOMEDIGITA().lastIndexOf('/');
													if (lastSlashIndex != -1) {
														afterLastSlash = ra163Response.getRA163Output().getNOMEDIGITA().substring(lastSlashIndex + 1);
													}
													else{
														afterLastSlash = ra163Response.getRA163Output().getNOMEDIGITA();
													}
									 %>
											<span><a target='_blank' class='linkDownload' href="../GetDigita?processo=<%=processo %>&filename=<%=afterLastSlash %>" class='linkDownload'><%=ra163Response.getRA163Output().getNOME() %></a></span>
									<%} else { %>
											<span><a target='_blank' class='linkDownload' href="../LocalFilesDownload?filename=<%=ra163Response.getRA163Output().getNOMESERVIDOR()%>"  class="linkDownload" ><%=ra163Response.getRA163Output().getNOME() %></a></span>										
									<% } %>
									
									<div class="col-md-12  mb-5 justify-content-between">
										
										<label>Comentário:</label>
										<textarea name="" class="min-height" id="comentario"  disabled><%=ra163Response.getRA163Output().getCOMENTARIO() %></textarea>
									</div>
									
								</div>
							<jsp:include page="VoltarInicio.jsp" />

							</div>
						</div>
					</body>
		<script src="../js/RA1630.js"></script>