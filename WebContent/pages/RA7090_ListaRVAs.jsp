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
				RA709Response ra709Response = (RA709Response) session.getAttribute("RA709Response");
				if(ra709Response == null){
				  ra709Response = new RA709Response();
				}
				%>	
				<html>

				<jsp:include page="Notification.jsp" />

				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info search table-client-data mb-5">

							<div class="col-md-12 mt-5 mb-5 overflow-table-list">
								<h3 class="m-3 mt-5 mb-5"> Lista de Relatórios de Visita Anual </h3>

								<table class="col-md-12 tablesorter" id="doc-tablesort">
									<thead>
										<th>Exercício </br> Fiscal - Versão</th>
										<th> Versão RVA </br> Vigente</th>
										<th> Versão RVA </br> em Curso</th>
										<th>CAE</th>
										<th>Template</th>
										<th>Estado</th>
										<th>Analista</th>
										<th>Data Última</br> Actualização</th>
										<th>Criar RVA </br> Exercício Fiscal</th>

									</thead>
									<tbody>
										<%	
										if (ra709Response !=null){ 
										   int countValOccur = 0;
										   for (RA709Occurs occurs : ra709Response.getRA709ListOccurs()) { 
											   out.println("<tr>");
												   out.println("<td><a href=\"../"+occurs.getEXERCICIO_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+" \">"+occurs.getEXERCICIO()+"</a></td>");
												 	if(!occurs.getVERSAOVIG_RD().trim().isEmpty()){
														out.println("<td><a href=\"../"+occurs.getVERSAOVIG_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&CAE="+occurs.getCAE()+"&TEMPLATE="+occurs.getTEMPLATE()+"&ESTADO="+occurs.getESTADO()+"&VERSAO="+occurs.getVERSAOVIG()+" \">"+occurs.getVERSAOVIG()+"</a></td>");
												 	} else{
													out.println("<td></td>");
													}
													if(!occurs.getVERSAOCUR_RD().trim().isEmpty()){
														out.println("<td><a href=\"../"+occurs.getVERSAOCUR_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&CAE="+occurs.getCAE()+"&TEMPLATE="+occurs.getTEMPLATE()+"&ESTADO="+occurs.getESTADO()+"&VERSAO="+occurs.getVERSAOCUR()+" \">"+occurs.getVERSAOCUR()+"</a></td>");
												 	} else{
													out.println("<td></td>");
													}
												   out.println("<td>"+occurs.getCAE()+"</td>");
												   out.println("<td>"+occurs.getTEMPLATE()+"</td>");
												   out.println("<td>"+occurs.getESTADO()+"</td>");
												   out.println("<td>"+occurs.getXNUC()+"</td>");
												   out.println("<td>"+occurs.getDTULTALT()+"</td>");
												   out.println("<td>");
													if(!occurs.getCRIACAORVA_RD().trim().isEmpty()){
														out.println("<a href=\"../"+occurs.getCRIACAORVA_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&CAE="+occurs.getCAE()+"&TEMPLATE="+occurs.getTEMPLATE()+"&ESTADO="+occurs.getESTADO()+" \"  class='btn btn-white btn-table criar' ><svg xmlns='http://www.w3.org/2000/svg' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'><path d='M560-320h80v-80h80v-80h-80v-80h-80v80h-80v80h80v80ZM160-160q-33 0-56.5-23.5T80-240v-480q0-33 23.5-56.5T160-800h240l80 80h320q33 0 56.5 23.5T880-640v400q0 33-23.5 56.5T800-160H160Zm0-80h640v-400H447l-80-80H160v480Zm0 0v-480 480Z'/></svg></a>");
													} else{
														out.println("</td>");
													}
											   out.println("</tr>");
										   }
									   }
								   %>	
										
									</tbody>
								</table>
							</div>
							       <form action="../RA7090" id='form_RA7090' method='Post'>
			<input type="hidden" id="input_first_page_RA7090" name="input_first_page_RA7090"  />
			<input type="hidden" id="input_next_page_RA7090" name="input_next_page_RA7090"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA709BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA709BeginPage");
				if( session.getAttribute("RA709NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA709NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA7090"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA7090"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<jsp:include page="VoltarInicio.jsp" />	
						</div>
					</div>
				</body>

				</html>