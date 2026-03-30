<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	<jsp:include page="Imports.jsp" />
	<jsp:include page="Header.jsp" />
	<jsp:include page="Loading.jsp" />
	<jsp:include page="Notification.jsp" />

			<body class="demo_body">
				<jsp:include page="Menu.jsp" />
<%
	RA909Response ra909Response = (RA909Response) session.getAttribute("RA909Response");
	if(ra909Response == null){
	  	ra909Response = new RA909Response();
	}
%>
				<div class="main col-sm-11 mt-5 flex-column">

					<div class="client_info mt-3 search table-client-data mb-5 d-flex flex-column">

						<div>
							<h3 class="m-3">Pedido de Mapas</h3>
						</div>


						<div class="col-md-12 mt-5 mb-5 overflow-table-list">
							<table class="custom-w-100 tablesorter" id="doc-tablesort">
								<thead>

									<th>Descrição</th>
									<th></th>
									<th>Solicitar Mapa</th>
									<th>Lista de Resultados</th>

								</thead>
								<tbody>
								
								<%

								if(ra909Response != null){
									for(RA909Occurs occurs : ra909Response.getRA909ListOccurs()){
										out.println("<tr>");
										out.println("<td>"+ occurs.getDESCMAPA() + "</td>");
										out.println("<td></td>");
										if(!occurs.getSOLICITMAPA_RD().isEmpty()){
											out.println("<td><a class='cli-search  btn  m-0 p-1' href=\"../"+occurs.getSOLICITMAPA_RD()+"0?FASTPATH=N&IDMAPA="+occurs.getIDMAPA()+"&DESCMAPA="+occurs.getDESCMAPA()+"\"  >");
											out.println("<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 512 512' style='fill: #3366BB'><path d='M288 32c0-17.7-14.3-32-32-32s-32 14.3-32 32l0 242.7-73.4-73.4c-12.5-12.5-32.8-12.5-45.3 0s-12.5 32.8 0 45.3l128 128c12.5 12.5 32.8 12.5 45.3 0l128-128c12.5-12.5 12.5-32.8 0-45.3s-32.8-12.5-45.3 0L288 274.7 288 32zM64 352c-35.3 0-64 28.7-64 64l0 32c0 35.3 28.7 64 64 64l384 0c35.3 0 64-28.7 64-64l0-32c0-35.3-28.7-64-64-64l-101.5 0-45.3 45.3c-25 25-65.5 25-90.5 0L165.5 352 64 352zm368 56a24 24 0 1 1 0 48 24 24 0 1 1 0-48z' /></svg>");
											out.println("</a></td>");
										}
										else{
											out.println("<td></td>");
										}
										if(!occurs.getRESULTMAPA_RD().isEmpty()){
											out.println("<td><a class='cli-search  btn  m-0 p-1 ' href=\"../"+occurs.getRESULTMAPA_RD()+"0?FASTPATH=S&IDMAPA="+occurs.getIDMAPA()+"&DESCMAPA="+occurs.getDESCMAPA()+"\"  >");
											out.println("<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 384 512' style='fill: #3366BB'><path d='M64 0C28.7 0 0 28.7 0 64L0 448c0 35.3 28.7 64 64 64l256 0c35.3 0 64-28.7 64-64l0-288-128 0c-17.7 0-32-14.3-32-32L224 0 64 0zM256 0l0 128 128 0L256 0zM80 64l64 0c8.8 0 16 7.2 16 16s-7.2 16-16 16L80 96c-8.8 0-16-7.2-16-16s7.2-16 16-16zm0 64l64 0c8.8 0 16 7.2 16 16s-7.2 16-16 16l-64 0c-8.8 0-16-7.2-16-16s7.2-16 16-16zm16 96l192 0c17.7 0 32 14.3 32 32l0 64c0 17.7-14.3 32-32 32L96 352c-17.7 0-32-14.3-32-32l0-64c0-17.7 14.3-32 32-32zm0 32l0 64 192 0 0-64L96 256zM240 416l64 0c8.8 0 16 7.2 16 16s-7.2 16-16 16l-64 0c-8.8 0-16-7.2-16-16s7.2-16 16-16z' /></svg>");
											out.println("</a></td>");
											out.println("</tr>");
										 }
										else{
											out.println("<td></td>");
										}
											
											}
										}

							%>
								
								</tbody>
							</table>
						</div>

				<jsp:include page="VoltarInicio.jsp" />

					</div>
				</div>

			</body>

			<script src="../js/RA1190_Alertas.js"></script>