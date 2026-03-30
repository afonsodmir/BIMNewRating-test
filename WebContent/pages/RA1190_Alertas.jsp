<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>
<%@ page import="com.via.app.arq.Sessao"%>
<%@ page import="java.lang.String"%>
<%@ page import="com.via.app.ws.message.responses.RA119Response"%>
<%@ page import="com.via.app.ws.message.responses.RA119Occurs"%>


<jsp:include page="Imports.jsp" />  
<jsp:include page="Header.jsp" /> 
<jsp:include page="Loading.jsp" /> 

	
	<body>
	 <jsp:include page="Notification.jsp"/>
	 
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info search col-md-12  mb-5">
       		
				<h3 class="m-3"> Alertas </h3>
			
				
						<div class="col-md-12 mt-5 mb-5 overflow-table-list">
							<table class="custom-w-100 tablesorter" id="doc-tablesort">
						<thead>
							
							<th>ID</th>
							<th>Data/Hora</th>
							<th>Código</th>
							<th>Descrição</th>
							
						</thead>
						<tbody>
<% 
						RA119Response ra119Response = (RA119Response) session.getAttribute("RA119Response");
						 if (ra119Response !=null  && ra119Response.getRA119ListOccurs().size() > 0){ 
							for (RA119Occurs occurs : ra119Response.getRA119ListOccurs()) 
							{ 
							out.println("<tr><td>"+occurs.getIDALERTA()+"</td>");
							out.println("<td>"+occurs.getDATAOCORRENCIA()+"</td>");
							out.println("<td>"+occurs.getCODIGO()+"</td>");
							out.println("<td>"+occurs.getDESCRICAO()+"</td></tr>");
							} } %>
						</tbody>
					</table>
				</div>
									<form action="../RA1190" id='form_RA1190'
			method='Post'>
			<input type="hidden" id="input_first_page_RA1190" name="input_first_page_RA1190"  />
			<input type="hidden" id="input_next_page_RA1190" name="input_next_page_RA1190"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA119BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA119BeginPage");
				if( session.getAttribute("RA119NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA119NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA1190"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA1190"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
			 <jsp:include page="VoltarInicio.jsp" />				
			</div>
    </div>

  </body>
  
  <script src="../js/RA1190_Alertas.js"></script>
