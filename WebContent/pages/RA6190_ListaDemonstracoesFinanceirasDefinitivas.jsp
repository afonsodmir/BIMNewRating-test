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

	<%
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA619Response ra619Response = (RA619Response) session.getAttribute("RA619Response");
	if(ra619Response == null){
	  ra619Response = new RA619Response();
	}
	%>	
				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info d-flex flex-column search table-client-data mb-5">
							<div class="d-flex flex-column">
								<div>
									<h3 class="m-3 mt-5 mb-5"> Lista de Demonstrações Financeiras Definitivas (Exercício Fiscal)</h3>
								</div>
								<div class="d-flex mb-1 mobile-input justify-content-start">
									<label>Exercício Fiscal:</label>
									<input type="search" name="CIF_CLIENT" class="" maxlength="12" style="float: initial" value="<%=ra619Response.getRA619Output().getEXERCICIO() %>"  readonly />
								</div>
							</div>



							<div class="col-md-12 mt-5 mb-5 overflow-table-list">
								<table class="col-md-12 tablesorter text-center" id="doc-tablesort">
									<thead>

										<th>Versão DF</th>
										<th>Template</th>
										<th>Estado</th>
										<th>Analista</th>
										<th>Data Última Actualização</th>
										<th>Data de Aprovação</th>
										<th>Data de Validade</th>
										<th>User que Aprovou</th>

									</thead>
									<tbody>
									<%	
						 			if (ra619Response !=null){ 
										for (RA619Occurs occurs : ra619Response.getRA619ListOccurs()) { 

												out.println("<tr>");
												if(occurs.getVERSAO_RD().isEmpty()){
													out.println("<td>"+occurs.getVERSAO()+"</td>");
												} else {
													out.println("<td><a href=\"../"+occurs.getVERSAO_RD()+"0?FASTPATH=S&EXERCICIO="+ra619Response.getRA619Output().getEXERCICIO()+"&ESTADO="+occurs.getESTADO()+"&TEMPLATE="+occurs.getTEMPLATE()+"&VERSAO="+occurs.getVERSAO()+" \">"+occurs.getVERSAO()+"</a></td>");													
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
								<form action="../RA6190" id='form_RA6190'
					method='Post'>
					<input type="hidden" id="input_first_page_RA6190" name="input_first_page_RA6190"  />
					<input type="hidden" id="input_next_page_RA6190" name="input_next_page_RA6190"  />
					</form>
					<ul class="pagination">
						<%
						boolean first_page = false;
						boolean next_page = false;
						if( session.getAttribute("RA619BeginPage") != null) 
						 first_page = (boolean) session.getAttribute("RA619BeginPage");
						if( session.getAttribute("RA619NextPage") != null)  
						 next_page = (boolean) session.getAttribute("RA619NextPage");
						%>
						<% if(first_page) { %>
						<li class="paginate_button page-item previous" id="first_page_RA6190"><a class="page-link"> &#10094; ❘
							</a></li>
						<%} if (next_page){ %>
						<li class="paginate_button page-item next" id="next_page_RA6190"><a class="page-link">&#x276F;</a></li>
						<%} %>
					</ul>
							<jsp:include page="VoltarInicio.jsp" />
							</div>		
								</div>
					</body>
<script src="../js/RA6190.js"></script>

				</html>