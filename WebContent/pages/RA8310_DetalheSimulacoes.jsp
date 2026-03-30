<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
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
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	
	RA831Response ra831Response = (RA831Response) session.getAttribute("RA831Response");
	if(ra831Response == null){
	  ra831Response = new RA831Response();
	}
	%>	
				<html>

				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info search table-client-data mb-5">

							<div class="d-flex flex-column">
								<h3 class="m-3"> Detalhes da Simulação </h3>
							
								<div class="col-md-12 d-flex mb-5 labels-container-flex-column justify-content-end">

									<div class="d-flex labels-container-flex-column">
										<label>ID Calcúlo Grau de Risco:</label>
										<input type="text" name="CIF_CLIENT" maxlength="12" style="float: initial"
											value= "<%= ra831Response.getRA831Output() != null  ? ra831Response.getRA831Output().getIDGR() : "" %>" disabled />
									</div>
							
								</div>
							</div>

							<div class="col-md-12 mt-5 mb-5">
								<table class="custom-w-100" id="">

									<tbody>
									<%	
						 			if (ra831Response !=null){ 
										for (RA831Occurs occurs : ra831Response.getRA831ListOccurs()) { 

												out.println("<tr>");
												out.println("<td>"+occurs.getATRIBUTO()+"</td>");
												out.println("<td>"+occurs.getVALOR()+"</td>");
												out.println("</tr>");
											}
									}
									 %>


									</tbody>
								</table>


								<div class="col-md-12 d-flex labels-container-flex-column mb-5 ">
									<div class="col-md-8 d-flex">
											<form class="formIdCliente"  method="Get">
											<input type="hidden" name="FASTPATH" value="S" />
											<input type="hidden" name="IDGR" value= "<%= ra831Response.getRA831Output() != null  ? ra831Response.getRA831Output().getIDGR() : "" %>" />
											<input type="hidden" name="EXERCICIO" value= "<%= ra831Response.getRA831Output() != null  ? ra831Response.getRA831Output().getEXERCICIO() : "" %>" />
											<input type="hidden" name="VERSAO" value= "<%= ra831Response.getRA831Output() != null  ? ra831Response.getRA831Output().getVERSAO() : "" %>" />											
											<input type="hidden" name="OPCAO" value="831" />
								<% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " formaction="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0" type="submit">Demonstrações Financeiras</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Demonstrações Financeiras</button>
                                  <% } %>
								  
								  
								  
								  
							<% if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " formaction="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0" type="submit">Dados Estatísticos</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Dados Estatísticos</button>
                                  <% } %>
								  
								  
								  
								  
								<% if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " formaction="../<%=ra109Response.getRA109ListOccurs().get(4).getCREDIRECT() %>0" type="submit">Remover Simulação</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Remover Simulação</button>
                                  <% } %>								  
								  
								  
								  
									</div>
									<div class="col-md-4 d-flex just-flex-depending">
									
								<% if(ra109Response.getRA109ListOccurs().get(5).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " formaction="../<%=ra109Response.getRA109ListOccurs().get(5).getCREDIRECT() %>0" type="submit">Export Excel</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(5).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Export Excel</button>
                                  <% } %>										

									</div>
									</form>
								</div>



							</div>
							
						<jsp:include page="VoltarInicio.jsp" />
						</div>
					</div>
					


				</body>
				</html>