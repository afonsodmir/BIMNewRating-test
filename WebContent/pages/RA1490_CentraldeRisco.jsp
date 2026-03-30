<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>
<%@ page import="com.via.app.arq.Sessao"%>
<%@ page import="java.lang.String"%>
<%@ page import="com.via.app.ws.message.responses.RA149Response"%>
<%@ page import="com.via.app.ws.message.responses.RA149Occurs"%>

<jsp:include page="Imports.jsp" />  
<jsp:include page="Header.jsp" /> 
<jsp:include page="Loading.jsp" /> 

<html>
	
	<body>
	<jsp:include page="Notification.jsp"/> 
	 
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

		<div class="main col-sm-11 flex-column mt-5">
   
		<div class="client_info search table-client-data mb-5">
							<div class="col-md-12  mb-5  mt-2">
								<h3 class=""> Central de Risco </h3>
							</div>
			
							<div class="col-md-12 mt-5 mb-5">
								<div class="col-md-12  mb-5 ">
									<h2 class="mb-5">Número Central de Risco: <b>12345678910</b></h2>
								</div>
								<div class="overflow-table-list">
									<table class="col-md-12 tablesorter" id="doc-tablesort">
						<thead>
						
							<th>Tipo</th>
							<th>Descrição</th>
							<th>Valor OCI</th>
							<th>Valor BIM</th>
							<th>Nr Cent Risco</th>
							<th>Quota</th>							
						</thead>
						<tbody>
							<% 
							RA149Response ra149Response = (RA149Response) session.getAttribute("RA149Response");
							 if (ra149Response !=null  && ra149Response.getRA149ListOccurs().size() > 0){ 
								for (RA149Occurs occurs : ra149Response.getRA149ListOccurs()) 
								{ 
								out.println("<tr><td>"+occurs.getTIPO()+"</td>");
								out.println("<td>"+occurs.getTIPODESC()+"</td>");
								out.println("<td>"+occurs.getVALOROIC()+"</td>");
								out.println("<td>"+occurs.getVALORBIM()+"</td>");
								out.println("<td>"+occurs.getNCENTRISCO()+"</td>");
								out.println("<td>"+occurs.getQUOTA()+"</td></tr>");
								} } %>
						</tbody>
					</table>
				</div>
			<form action="../RA1490" id='form_RA1490'
			method='Post'>
			<input type="hidden" id="input_first_page_RA1490" name="input_first_page_RA1490"  />
			<input type="hidden" id="input_next_page_RA1490" name="input_next_page_RA1490"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA149BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA149BeginPage");
				if( session.getAttribute("RA149NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA149NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA1490"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA1490"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				
				<jsp:include page="VoltarInicio.jsp" />
				</div>
			</div>
			</div>    

  </body>
  
  <script src="../js/RA1490_CentraldeRisco.js"></script>
</html>
