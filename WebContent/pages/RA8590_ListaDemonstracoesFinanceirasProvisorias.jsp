<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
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
RA859Response ra859Response = (RA859Response) session.getAttribute("RA859Response");
if(ra859Response == null){
  ra859Response = new RA859Response();
}
%>	
				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info d-flex flex-column search table-client-data mb-5">

							<div class="d-flex flex-column">
								<div>
									<h3 class="m-3 mt-5 mb-5"> Lista de Demonstrações Financeiras Provisórias (Exercício Fiscal)</h3>
								</div>
								<div class="d-flex gap-3 labels-container-flex-column mb-1 mobile-input justify-content-start">
									<div class="d-flex flex-row">
										<label>Exercício Fiscal:</label>	
										<input disabled type="search" name="CIF_CLIENT" class="" maxlength="12" style="float: initial" value="<%=ra859Response.getRA859Output().getEXERCICIO() %>" readonly />
									</div>
								</div>
							</div>


							<div class="col-md-12 mt-5 mb-5 overflow-table-list">
								<table class="col-md-12 tablesorter text-center" id="doc-tablesort">
									<thead>
										<th>Versão </br> DF</th>
										<th>Template</th>
										<th>Estado</th>
										<th>Analista</th>
										<th>Data Última </br> Actualização</th>
										<th>User que Fechou a DF</th>
									</thead>
									<tbody>
						<%	
						 			if (ra859Response !=null){ 
										int countValOccur = 0;
										for (RA859Occurs occurs : ra859Response.getRA859ListOccurs()) { 

												out.println("<tr>");

												if(!occurs.getVERSAO_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getVERSAO_RD()+"0?FASTPATH=S&EXERCICIO="+ra859Response.getRA859Output().getEXERCICIO()+"&ESTADO="+occurs.getESTADO()+"&TEMPLATE="+occurs.getTEMPLATE()+"&VERSAO="+occurs.getVERSAO()+" \">"+occurs.getVERSAO()+"</a></td>");
												}
												else{
													out.println("<td></td>");
												}
												out.println("<td>"+occurs.getTEMPLATE()+"</td>");
												out.println("<td>"+occurs.getESTADO()+"</td>");
												out.println("<td>"+occurs.getXNUCCRI()+"</td>");												
												out.println("<td>"+occurs.getDTULTALT()+"</td>");		
												out.println("<td>"+occurs.getDTAPROV()+"</td>");		
												out.println("<td>"+occurs.getDTVALID()+"</td>");		
												out.println("<td>"+occurs.getXNUCAPROV()+"</td>");
												out.println("</tr>");
											}
									}
						 %>			
									</tbody>
								</table>
							</div>
														<form action="../RA8590" id='form_RA8590'
					method='Post'>
					<input type="hidden" id="input_first_page_RA8590" name="input_first_page_RA8590"  />
					<input type="hidden" id="input_next_page_RA8590" name="input_next_page_RA8590"  />
					</form>
					<ul class="pagination">
						<%
						boolean first_page = false;
						boolean next_page = false;
						if( session.getAttribute("RA859BeginPage") != null) 
						 first_page = (boolean) session.getAttribute("RA859BeginPage");
						if( session.getAttribute("RA859NextPage") != null)  
						 next_page = (boolean) session.getAttribute("RA859NextPage");
						%>
						<% if(first_page) { %>
						<li class="paginate_button page-item previous" id="first_page_RA8590"><a class="page-link"> &#10094; ❘
							</a></li>
						<%} if (next_page){ %>
						<li class="paginate_button page-item next" id="next_page_RA8590"><a class="page-link">&#x276F;</a></li>
						<%} %>
					</ul>	
					<jsp:include page="VoltarInicio.jsp" />
						</div>
					</div>
				</body>

				<script src="../js/RA8590.js"></script>

				</html>