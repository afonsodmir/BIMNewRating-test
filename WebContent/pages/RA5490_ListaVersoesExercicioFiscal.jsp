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
	<jsp:include page="Notification.jsp" />
	<%
	RA549Response ra549Response = (RA549Response) session.getAttribute("RA549Response");
	if(ra549Response == null){
	  ra549Response = new RA549Response();
	}
	%>	
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info  col-md-12 custom-border-top  mt-6">
       		
				<h3 class="m-3 mt-5 mb-5"> Lista de Versões por Exercício Fiscal (Associação de Documentos) </h3>
				

				<div class="col-md-12 d-flex  justify-content-between ">
					<div class="col-md-6 d-flex">
						<label>Exercício Fiscal: </label>
						<input type="search" name="CIF_CLIENT" class="col-md-4" maxlength="12"
						style="float: initial" value="<%=ra549Response.getRA549Output().getEXERCICIO() %>" disabled   />
					</div>	
				</div>	
				
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter text-center" id="doc-tablesort">
						<thead >
							<th>Versão Documentos</th>
							<th>Data de Criação</th>
							<th> Data Última Alteração</th>
							<th>Estado da Associação de Documentos</th>	
						</thead>
						<tbody>

							<%	
						 		if (ra549Response !=null){ 
									int countValOccur = 0;
									for (RA549Occurs occurs : ra549Response.getRA549ListOccurs()) { 
										out.println("<tr>");
											out.println("<td><a href=\"../"+occurs.getVERSAO_RD()+"0?FASTPATH=S&EXERCICIO="+ra549Response.getRA549Output().getEXERCICIO()+"&VERSAO="+occurs.getVERSAO()+" \">"+occurs.getVERSAO()+"</a></td>");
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
	       <form action="../RA5490" id='form_RA5490' method='Post'>
			<input type="hidden" id="input_first_page_RA5490" name="input_first_page_RA5490"  />
			<input type="hidden" id="input_next_page_RA5490" name="input_next_page_RA5490"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA549BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA549BeginPage");
				if( session.getAttribute("RA549NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA549NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA5490"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA5490"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<jsp:include page="VoltarInicio.jsp" />			
				
				
			</div>
    	</div>
  </body>
  
   
</html>
