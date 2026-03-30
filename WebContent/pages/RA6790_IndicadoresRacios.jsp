<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="com.via.app.ws.message.requests.*"%>	
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
			<jsp:include page="Imports.jsp" />
			<jsp:include page="Header.jsp" />
			<jsp:include page="Loading.jsp" />
			<jsp:include page="Menu.jsp" />
			<jsp:include page="Notification.jsp" /> 
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 
  	<%
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA679Response ra679Response = (RA679Response) session.getAttribute("RA679Response");
	if(ra679Response == null){
	  ra679Response = new RA679Response();
	}
	%>
				<div class="main col-sm-11 mt-5 flex-column">

				<div class="d-flex second-main-block-left table-client-data">
						
					<div class="">
								<label>Exercício Fiscal:</label>
								<input type="search" name="CIF_CLIENT"   class="col-md-6 col-lg-6 " class="col-md-6 col-lg-6 " maxlength="12" style="float: initial"  value="<%=ra679Response.getRA679Output().getEXERCICIO() %>" disabled  />
							</div>
					<div class="">
								<label>Versão DF:</label>
								<input type="search" name="CIF_CLIENT"  class="col-lg-4 col-md-3 " maxlength="12" style="float: initial"  value="<%=ra679Response.getRA679Output().getVERSAO() %>" disabled  />
							</div>
						
					<div class="">
								<label>DF Fechada a:</label>
								<input type="search" name="CIF_CLIENT"  class="col-md-6 col-lg-6 " maxlength="12" style="float: initial"  value="<%=ra679Response.getRA679Output().getDTFECHO() %>" disabled />
							</div>
					<div class="">
								<label>DF Aprovada a:</label>
								<input type="search" name="CIF_CLIENT"  class="col-md-6 col-lg-6 " maxlength="12" style="float: initial" value="<%=ra679Response.getRA679Output().getDTAPROV() %>" disabled  />
							</div>
					</div>
		<div class="client_info mt-3 search table-client-data mb-5 d-flex flex-column">

					<div class="labels-container-flex-column d-flex justify-content-between align-items-center">
							<h3 class="m-3"> Indicadores e Rácios </h3>


						</div>


						<div class="col-md-12 mt-5 mb-5 overflow-table-list">
							<table class="custom-w-100 tablesorter" id="doc-tablesort">
									<th></th>
									<th></th>
						<tbody>
									<%	
						 			if (ra679Response !=null){ 
										for (RA679Occurs occurs : ra679Response.getRA679ListOccurs()) { 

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
								<input type="hidden" name="EXERCICIO" value="<%=ra679Response.getRA679Output().getEXERCICIO() %>" />
								<input type="hidden" name="VERSAO" value="<%=ra679Response.getRA679Output().getVERSAO() %>" />
								<input type="hidden" name="OPCAO" value="679" />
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