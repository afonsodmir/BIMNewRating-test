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
RA109Response ra109Response = (RA109Response) session.getAttribute("RA109Response");
String IDGR = (String) session.getAttribute("IDGR");
if(ra109Response == null){
  ra109Response = new RA109Response();
}
RA404Request ra404Request = (RA404Request) session.getAttribute("RA404Request");
if(ra404Request == null){
  ra404Request = new RA404Request();
}
%>	
					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12  mt-6">
								<form action="../RA4040" id='form_RA4040' enctype="multipart/form-data" method="Post">
								<h3 class="m-3"> Aprovar Grau de Risco </h3>


								

									<div class="col-md-12 row mb-5 ">
										<div class="col-lg-2 col-md-5 d-flex mb-1">
											<label>CIF:</label>
											<input type="search" name="CIF_CLIENT" class="col-lg-6 col-md-4 " maxlength="12"
											style="float: initial" value="<%=ra404Request.getCIF() %>" readonly />
										</div>
										<div class="col-lg-3 col-md-6  d-flex mb-1">	
											<label>Segmento:</label>
											<input type="search" name="SEGMENTO" class="col-lg-4 col-md-5	" maxlength="12"
											style="float: initial" value="<%=ra404Request.getSEGMENTO() %>" readonly />
										</div>
										<div class="col-lg-3 col-md-6  d-flex mb-1">
											<label>CAE:</label>
											<input type="search" name="CAE" class="col-lg-5 col-md-2 " maxlength="12"
											style="float: initial" value="<%=ra404Request.getCAE() %>" readonly />
										</div>
										<div class="col-lg-2 col-md-6  d-flex mb-1">
											<label>Sector:</label>
											<input type="search" name="SECTOR" class="col-lg-4 col-md-3  " maxlength="12"
											style="float: initial" value="<%=ra404Request.getSECTOR() %>" readonly />
										</div>
										<div class="col-lg-2 col-md-6  d-flex mb-1">
											<label>GR Revisto:</label>
											<input type="search" name="GRREVISTO" class="col-lg-4 col-md-3  " maxlength="12"
											style="float: initial" value="<%=ra404Request.getGRREVISTO() %>" readonly />
										</div>
										
									</div>
									
									<input type="hidden" name="TIPOCOMENT" id="TIPOCOMENT" value="01" />
									<input type="hidden" name="NOME" id="NOME" />
									<input type="hidden" name="IDGR" maxlength="12" style="float: initial" value="<%=ra404Request.getIDGR() %>" readonly />
									<input type="hidden" name="SEQ" id="SEQ"  value="<%=ra404Request.getSEQ() %>" readonly />
									<input type="file" 	 name="fileInput" id="fileInput" hidden /> 
									<div class="col-md-12 mb-5 justify-content-between">
										<label for=""> Parecer:</label>
										<textarea name="COMENTARIO" class="min-height" id=""></textarea>
									</div>
									<div class="col-md-6 col-lg-5 d-flex mb-3 ">
										<button class="btn btn-white" type="button"  id="btupload">Adicionar anexo</button>
									</div>
									<div class="col-md-8 col-lg-5 d-flex  ">
										<button type="submit"  class="btn btn-white">Aprovar GR</button>
										<button type="reset"  class="btn btn-white" value="Cancelar">Cancelar</button>
									</div>
									<input id='fileid' type='file' hidden />
																	</form>	
								<jsp:include page="VoltarInicio.jsp" />
								</div>

							</div>								
				</body>
		<script src="../js/RA4040_AprovarGrauRisco.js"></script>