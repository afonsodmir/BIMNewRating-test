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
			<body class="demo_body">
	<div class="main col-sm-11">
   	<%
	RA904Response ra904Response = (RA904Response) session.getAttribute("RA904Response");
	if(ra904Response == null){
	  	ra904Response = new RA904Response();
	}
%>	
		<div class="client_info search col-md-12  mb-5">
					<form action="../RA9040" id='form_RA6010'
						method='Post'>

						<h3 class="m-3 mb-5">Mapa de Clientes TRIAD</h3>

						<div class="col-md-8  mb-5 ">
									<div class="col-md-12 d-flex mb-5 ">
								<label class="col-md-2">Pesquisa por Nome ou CIF:</label>
								<input type="search" name="XCIF_CLIENT"  class="col-md-6 col-lg-4 " 
									style="float: initial" value="<%=ra904Response.getRA904Request() != null  ? ra904Response.getRA904Request().getCIF()   : "" %>"   />
							</div>
									<div class="col-md-12 d-flex mb-5 ">
								<label  class="col-md-2">Clientes TRIAD a partir de:</label>
								<input type="date" name="APARTIR"  class="col-md-6 col-lg-4 " maxlength="12"
									style="float: initial" min="2021-12-31" value="<%=ra904Response.getRA904Request() != null  ? ra904Response.getRA904Request().getDATA()   : "" %>"  /> <label  class="col-md-2">(máx 5 anos)</label>
							</div>


					<div class="col-lg-5 col-md-8 d-flex mb-3 ">
							<button type='submit' class="btn btn-white w-auto" style="float: right" name="btt_execute" value="listClients">
								Solicitar Mapa
							</button>
						</div>
					</div>
					</form>
									<jsp:include page="VoltarInicio.jsp" />
					</div>
				</div>



			</body>

			<script src="../js/RA1190_Alertas.js"></script>