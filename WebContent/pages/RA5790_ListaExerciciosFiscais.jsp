<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	<jsp:include page="Imports.jsp" />
	<jsp:include page="Header.jsp" />
	<jsp:include page="Loading.jsp" />
	<jsp:include page="Menu.jsp" />

	<jsp:include page="Notification.jsp" />
	<%

	RA579Response ra579Response = (RA579Response) session.getAttribute("RA579Response");
	if(ra579Response == null){
	  ra579Response = new RA579Response();
	}
	%>	
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info custom-border-top col-md-12  mt-6">
       		
				<h3 class="m-3 mt-5 mb-5"> Lista de Exercícios Fiscais (Documentos Pendentes de Validação) </h3>
				

					
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter text-center" id="doc-tablesort">
						<thead >
							<th>Ano do Exercício</th>
							<th> Versão do Exercício</th>
							<th> Data de Criação</br> (Associação de Documentos)</th>
							<th> Data Última Alteração</br> (Associação de Documentos)</th>
							<th>Estado da Associação de Documentos</th>
						</thead>
						<tbody>
						
						<%	
						 			if (ra579Response !=null){ 
										int countValOccur = 0;
										for (RA579Occurs occurs : ra579Response.getRA579ListOccurs()) { 

												out.println("<tr>");
												out.println("<td>"+occurs.getEXERCICIO()+"</td>");
												if(!occurs.getVERSAO().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getVERSAO_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&VERSAO="+occurs.getVERSAO()+" \">"+occurs.getVERSAO()+"</a></td>");
												}
												else{
													out.println("<td></td>");
												}
												out.println("<td>"+occurs.getDTCRIACAO()+"</td>");
												out.println("<td>"+occurs.getDTULTALT()+"</td>");
												out.println("<td>"+occurs.getDESCESTADO()+"</td>");
												out.println("</tr>");
											}
									}
						 %>
						</tbody>
					</table>
				</div>
       <form action="../RA5790" id='form_RA5790' method='Post'>
			<input type="hidden" id="input_first_page_RA5790" name="input_first_page_RA5790"  />
			<input type="hidden" id="input_next_page_RA5790" name="input_next_page_RA5790"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA579BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA579BeginPage");
				if( session.getAttribute("RA579NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA579NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA5790"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA5790"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<jsp:include page="VoltarInicio.jsp" />				
				
						<script src="../js/RA5790.js"></script>		
			</div>
    	</div>
  </body>
  
   
</html>
