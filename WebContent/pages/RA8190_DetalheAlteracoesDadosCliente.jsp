<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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

	RA819Response ra819Response = (RA819Response) session.getAttribute("RA819Response");
	if(ra819Response == null){
	  ra819Response = new RA819Response();
	}
	%>	
				<body class="demo_body d-flex flex-column">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info  col-md-12 custom-border-top  mt-6">

							<div class="col-md-12 mt-5 mb-5">
					<form action="../RA8190" id="form_RA8191" method='Post'>
								<div class="d-flex flex-column">
									<h3 class="m-3"> Detalhe de Alterações aos Dados do Cliente </h3>
									<div class="col-md-12 pt-4 pb-4 d-flex justify-content-between labels-container-flex-column">
										<div class="justify-content-start d-flex">
											<label>Data Última Alteração:</label>
											<input type="search" name="IN_DTULTALT" class="col-md-8 " maxlength="12"
												style="float: initial" value="<%=ra819Response.getRA819Output().getDTULTALT() %>" readonly />
										</div>
									<div class="d-flex flex-row just-flex-depending align-items-center m-2">
											<label>Atributos:</label>
											<select name="SELECT_ALTERADOS" id="Atributos"  maxlength="12"
												style="float: initial">
										<% RA189Response ra209Listbox = (RA189Response) session.getAttribute("RA819Listbox");
											 if (ra209Listbox !=null){ 
												for (RA189Occurs occurs : ra209Listbox.getRA189ListOccurs()) 
												{ 
																		
					
												if(ra819Response != null &&  ra819Response.getRA819Output().getATRIBUTOS().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
														}	
																else{
																	out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
																}
																
												}
											 }
										%>
											</select>
									</div>
									</div>

								</div>
					</form>
								<div class="overflow-table-list">

									<table class="col-md-12 tablesorter" id="doc-tablesort">
										<thead>
											<th>Dados do Cliente</th>
											<th>Valor Anterior</th>
											<th>Valor Actual</th>
											<th>Indicador de</br>Alteração Modelo</th>
											<th>Indicador de</br>Novo Calculo</th>
										</thead>
										<tbody>
									<%	
						 			if (ra819Response !=null){ 
										int countValOccur = 0;
										for (RA819Occurs occurs : ra819Response.getRA819ListOccurs()) { 

												out.println("<tr>");
												out.println("<td>"+occurs.getATRIBUTO()+"</td>");
												out.println("<td>"+occurs.getVALORANT()+"</td>");
												out.println("<td>"+occurs.getVALORACT()+"</td>");
												out.println("<td>"+occurs.getINDALTMOD()+"</td>");
												out.println("<td>"+occurs.getINDCALCGR()+"</td>");
												out.println("</tr>");
											}
									}
									 %>

									</tbody>
									</table>
								</div>
							</div>


							<div class="col-md-12 mt-5 mb-5">


							</div>
						</div>

					</div>
			
						<form action="../RA8190" id='form_RA8190'
			method='Post'>
			<input type="hidden" id="input_first_page_RA8190" name="input_first_page_RA8190"  />
			<input type="hidden" id="input_next_page_RA8190" name="input_next_page_RA8190"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA819BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA819BeginPage");
				if( session.getAttribute("RA819NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA819NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA8190"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA8190"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<jsp:include page="VoltarInicio.jsp" />
			</div>

				</body>
  
  <script src="../js/RA8190.js"></script>
