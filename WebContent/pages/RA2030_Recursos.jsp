<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>

<%@ page import="com.via.app.*"%>
<%@ page import="java.lang.String"%>
<%@ page import="com.via.app.ws.message.responses.*"%>
<jsp:include page="Imports.jsp" />  
<jsp:include page="Header.jsp" /> 
<jsp:include page="Loading.jsp" /> 

<html>
	<jsp:include page="Notification.jsp"/>
	<%	
	RA203Response ra203Response = (RA203Response) session.getAttribute("RA203Response");
	if(ra203Response == null){
	  ra203Response = new RA203Response();
	}
	%>
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info search col-md-12  mb-5">
       		
				<h3 class="m-3"> Recursos </h3>
			
			
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
						<thead>
						
							<th>Volume de Depósitos a Ordem</th>
							<th>Volume Total Depósitos a Prazo</th>
							<th>Saldo Médio Mensal</th>
							<th>Saldo Médio Trimestral</th>
							<th>Saldo Médio Semestral</th>							
						</thead>
						<tbody>
							<tr>
								<td><%=ra203Response.getRA203Output().getVOLUMEDEP() %></td>
								<td><%=ra203Response.getRA203Output().getVALORTOTDP() %></td>
								<td><%=ra203Response.getRA203Output().getSALDOMEDM() %></td>
								<td><%=ra203Response.getRA203Output().getSALDOMEDT() %></td>
								<td><%=ra203Response.getRA203Output().getSALDOMEDS() %></td>
							

							</tr>
						</tr>
						</tbody>
					</table>
				</div>
									<form action="../RA2030" id='form_RA2030'
			method='Post'>
			<input type="hidden" id="input_first_page_RA2030" name="input_first_page_RA2030"  />
			<input type="hidden" id="input_next_page_RA2030" name="input_next_page_RA2030"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA203BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA203BeginPage");
				if( session.getAttribute("RA203NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA203NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA2030"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA2030"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				
				<jsp:include page="VoltarInicio.jsp" />
			</div>
		</div>    

  </body>
  
  <script src="../js/RA2030_Recursos.js"></script>
</html>
