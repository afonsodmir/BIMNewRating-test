<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA419Response ra419Response = (RA419Response) session.getAttribute("RA419Response");
	if(ra419Response == null){
	  ra419Response = new RA419Response();
	}
	%>	
				<body class="demo_body d-flex flex-column">
					<jsp:include page="Menu.jsp" />

				<div class="main col-sm-11 mt-5 flex-column">

				<div class="d-flex second-main-block table-client-data">
					<div class="col-lg-2 col-md-5 d-flex mb-1">
						<label>Aprovação Tácita:</label>
						<input type="search" name="CIF_CLIENT" class="col-lg-4 col-md-3 " maxlength="12"
						style="float: initial" value= "<%= ra419Response.getRA419Output() != null  ? ra419Response.getRA419Output().getAPROVTAC() : "" %>" readonly />
					</div>
					<div class="col-lg-4 col-md-6  d-flex mb-1">	
						<label>Aprovado por:</label>
						<input type="search" name="CIF_CLIENT" class="w-auto	" maxlength="12"
						style="float: initial" value= "<%= ra419Response.getRA419Output() != null  ? ra419Response.getRA419Output().getXNUCAPROV() : "" %>" readonly />
					</div>
					<div class="col-lg-3 col-md-6  d-flex mb-1">
						<label>Aprovado em:</label>
						<input type="search" name="CIF_CLIENT" class="col-lg-5 col-md-5 " maxlength="12"
						style="float: initial"  value= "<%= ra419Response.getRA419Output() != null  ? ra419Response.getRA419Output().getDTAPROV() : "" %>" readonly />
					</div>
					<div class="col-lg-2 col-md-6  d-flex mb-1">
						<label>Nº Dias a aguardar Arpovação:</label>
						<input type="search" name="CIF_CLIENT" class="col-lg-4 col-md-3  " maxlength="12"
						style="float: initial"  value= "<%= ra419Response.getRA419Output() != null  ? ra419Response.getRA419Output().getNDIASAPROV() : "" %>" readonly />
					</div>
					
				</div>

       		
			
					
		<div class="client_info mt-3 search table-client-data mb-5 d-flex flex-column">

					<div class="labels-container-flex-column d-flex justify-content-between align-items-center">
						<h3 class="m-3 mb-5"> Detalhe do Cálculo de GR </h3>

					<div class="d-flex flex-row">
						<label>Data Última Alteração:</label>
						<input type="text" name="CIF_CLIENT" class="col-md-6 col-lg-6 " maxlength="12" style="float: initial"  value= "<%= ra419Response.getRA419Output() != null  ? ra419Response.getRA419Output().getDTULTALT() : "" %>" readonly />
					</div>	
				
					</div>	
				
						<div class="col-md-12 mt-5 mb-5 overflow-table-list">
							<table class="custom-w-100 tablesorter" id="doc-tablesort">
									<th></th>
									<th></th>
						<tbody>
									<%	
						 			if (ra419Response !=null){ 
										for (RA419Occurs occurs : ra419Response.getRA419ListOccurs()) { 

												out.println("<tr>");
												out.println("<td>"+occurs.getATRIBUTO()+"</td>");
												out.println("<td>"+occurs.getVALOR()+"</td>");
												out.println("</tr>");
											}
									}
									 %>

											
						 </tbody>
					</table>
							<div class="mt-3 d-flex justify-content-end">
							<form class="formIdCliente"  method="Get" >
							    <input type="hidden" name="FASTPATH" value="S" />
								<input type="hidden" name="IDGR" value="<%= ra419Response.getRA419Output().getIDGR() %>" />
								<input type="hidden" name="OPCAO" value="419" />
								<% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white float-right" formaction="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0" type="submit">Export Excel</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white float-right " type="submit" button >Export Excel</button>
                                  <% } %>
							</form>
							</div>
						</div>

							<jsp:include page="VoltarInicio.jsp" />
		</div>
		
    </div>

  </body>

