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


	<%

	RA829Response ra829Response = (RA829Response) session.getAttribute("RA829Response");
	if(ra829Response == null){
	  ra829Response = new RA829Response();
	}
	%>	
					<jsp:include page="Notification.jsp"/>

					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info  col-md-12 custom-border-top  mt-6">
					<form action="../RA8290" id='form_RA8291' method='Post'>
								<h3 class="m-3"> Detalhe de Alterações de Dados Estatísiticos </h3>
								<div class="col-md-12 row mt-3" >
									<div class="col-lg-4 col-md-12 d-flex  justify-content-start  mb-2">
										<label>Data Última Alteração:</label>
											<input type="search" name="DTULTALT" class="col-md-3 col-lg-4" maxlength="12"
												style="float: initial"  value="<%=ra829Response.getRA829Output().getDTULTALT() != null? ra829Response.getRA829Output().getDTULTALT().substring(0, 10):"" %>" readonly />
											<input type="hidden" id="IDDEST" name="IDDEST" value="<%=ra829Response.getRA829Output().getIDDEST() %>"  />
									</div>
									<div class="col-lg-8 col-md-12 row   ">
										<div class="col-md-9 col-lg-4 d-flex">
											<label >Atributos:</label>
											<select name="SELECT_ALTERADOS" id="SELECT_ALTERADOS" class="col-md-1 w-50" maxlength="12"
												style="float: initial" >
											<% RA189Response ra829Listbox = (RA189Response) session.getAttribute("RA829Listbox");
											 if (ra829Listbox !=null){ 
												for (RA189Occurs occurs : ra829Listbox.getRA189ListOccurs()) 
												{ 
																if(ra829Response != null && ra829Response.getRA829Output().getATRIBUTOS().trim().contentEquals(occurs.getCAMPO().trim())){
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
									<div class="col-md-6 col-lg-4 d-flex" >
										<label>Data Extração Anterior:</label>
										<input type="search" name="DTEXTANT" class="col-md-3 col-lg-4" maxlength="12"
											style="float: initial;"  value="<%=ra829Response.getRA829Output().getDTEXTANT() %>" disabled />
									</div>
										<div class="col-md-6 col-lg-4 d-flex" >
										<label>Data Extração Actual:</label>
										<input type="search" name="DTEXTACT" class="col-md-3 col-lg-4" maxlength="12"
											style="float: initial;"  value="<%=ra829Response.getRA829Output().getDTEXTACT() %>" disabled />
										</div>

									</div>
								<div class="col-md-12 mt-5 mb-5">
									<table class="col-md-12 tablesorter" id="doc-tablesort">
										<thead>
											<th>Dados Estatísticos</th>
											<th>Valores Anteriores</th>
											<th>Valores Actuais</th>
										</thead>
										<tbody>
									<%
						 			if (ra829Response !=null){ 
										int countValOccur = 0;
										for (RA829Occurs occurs : ra829Response.getRA829ListOccurs()) { 

											out.println("<tr>");
											out.println("<td>"+occurs.getATRIBUTO()+"</td>");
											out.println("<td>"+occurs.getVALORANT()+"</td>");
											out.println("<td>"+occurs.getVALORACT()+"</td>");
											out.println("</tr>");
										
		
										}

										
									} %>	
									</tbody>
									</table>
								</div>
						</div>
						</form>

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
						</div>

				</body>
  
  <script src="../js/RA8290.js"></script>