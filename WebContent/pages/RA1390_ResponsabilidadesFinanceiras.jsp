<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>
<%@ page import="com.via.app.arq.Sessao"%>
<%@ page import="java.lang.String"%>
<%@ page import="com.via.app.ws.message.responses.RA139Response"%>
<%@ page import="com.via.app.ws.message.responses.RA139Occurs"%>

<jsp:include page="Imports.jsp" />  
<jsp:include page="Header.jsp" /> 
<jsp:include page="Loading.jsp" /> 

<html>
	
	<body>
	<jsp:include page="Notification.jsp"/>
	 
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info search col-md-12  mb-5">
       		
				<h3 class="m-3"> Responsabilidades Financeiras </h3>
			
				
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
						<thead>
							<th>Produto</th>
							<th>Descrição</th>
							<th>Operação</th>
							<th>Moeda</th>
							<th>Valor Inicial</th>
							<th>Data Inicial</th>
							<th>Data Final</th>
							<th>Saldo</th>
							<th>Taxa</th>
						</thead>
						<tbody>
							<% 
							RA139Response ra139Response = (RA139Response) session.getAttribute("RA139Response");
							 if (ra139Response !=null  && ra139Response.getRA139ListOccurs().size() > 0){ 
								for (RA139Occurs occurs : ra139Response.getRA139ListOccurs()) 
								{ 
								out.println("<tr><td>"+occurs.getPRODUTO()+"</td>");
								out.println("<td>"+occurs.getDESCPROD()+"</td>");
								out.println("<td>"+occurs.getOPERACAO()+"</td>");
								out.println("<td>"+occurs.getMOEDA()+"</td>");
								out.println("<td>"+occurs.getVALORINICIAL()+"</td>");
								out.println("<td>"+occurs.getDATAINICIO()+"</td>");
								out.println("<td>"+occurs.getDATAFIM()+"</td>");
								out.println("<td>"+occurs.getSALDO()+"</td>");
								out.println("<td>"+occurs.getTAXA()+"</td></tr>");
								} } %>
						</tbody>
					</table>
				</div>
									<form action="../RA1390" id='form_RA1391'
			method='Post'>
			<input type="hidden" id="input_first_page_RA1390" name="input_first_page_RA1390"  />
			<input type="hidden" id="input_next_page_RA1390" name="input_next_page_RA1390"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA139BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA139BeginPage");
				if( session.getAttribute("RA139NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA139NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA1390"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA1390"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				
				<jsp:include page="VoltarInicio.jsp" />
			</div>
    

  </body>
  
  <script src="../js/RA1390.js"></script>
</html>
