<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
				<%
				RA719Response ra719Response = (RA719Response) session.getAttribute("RA719Response");
				if(ra719Response == null){
				  ra719Response = new RA719Response();
				}
				%>	
				<html>

				<jsp:include page="Notification.jsp" />

				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info search table-client-data mb-5">

							<div class="d-flex flex-column">
								<h3 class="m-3 mt-5 mb-5"> Lista de Relatórios de Visita Anual </h3>
								<div class="d-flex labels-container-flex-column mobile-input">
									<div class="d-flex flex-row my-3">
										<label>Exercício Fiscal:</label>
										<input type="search" name="CIF_CLIENT" class="mobile-input maxw-8" maxlength="12" style="float: initial" value="<%=ra719Response.getRA719Output().getEXERCICIO() %>" disabled />
									</div>
								</div>
								<div class="col-md-12 overflow-table-list mt-5 mb-5">
									<table class="col-md-12 tablesorter" id="doc-tablesort">
										<thead>
											<th>Versão RVA</th>
											<th>CAE</th>
											<th>Template</th>
											<th>Estado</th>
											<th>Analista</th>
											<th>Data Última</br> Actualização</th>
											<th>User que </br>Fechou o RVA</th>

										</thead>
										<tbody>
										<%	
										if (ra719Response != null){ 
										   int countValOccur = 0;
										   for (RA719Occurs occurs : ra719Response.getRA719ListOccurs()) { 
											   out.println("<tr>");
											   out.println("<td><a href=\"../"+occurs.getVERSAO_RD()+"0?FASTPATH=S&VERSAO="+occurs.getVERSAO()+"&CAE="+occurs.getCAE()+"&TEMPLATE="+occurs.getTEMPLATE()+"&ESTADO="+occurs.getESTADO()+"&EXERCICIO="+ra719Response.getRA719Output().getEXERCICIO()+" \">"+occurs.getVERSAO()+"</a></td>");
											   out.println("<td>"+occurs.getCAE()+"</td>");
											   out.println("<td>"+occurs.getTEMPLATE()+"</td>");
											   out.println("<td>"+occurs.getESTADO()+"</td>");
											   out.println("<td>"+occurs.getXNUCCRI()+"</td>");
											   out.println("<td>"+occurs.getDTULTALT()+"</td>");
											   out.println("<td>"+occurs.getXNUCFECHO()+"</td>");
											   out.println("</tr>");
										   }
									   }
								   %>	
										</tbody>
									</table>
								</div>
							</div>
							
							       <form action="../RA7190" id='form_RA7190' method='Post'>
			<input type="hidden" id="input_first_page_RA7190" name="input_first_page_RA7190"  />
			<input type="hidden" id="input_next_page_RA7190" name="input_next_page_RA7190"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA719BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA719BeginPage");
				if( session.getAttribute("RA719NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA719NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA7190"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA7190"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<jsp:include page="VoltarInicio.jsp" />	
						</div>
					</div>


				</body>

				<script src="../js/RA7190.js"></script>

				</html>