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
				<html>
	<%
	RA951Response ra951Response = (RA951Response) session.getAttribute("RA951Response");
	if(ra951Response == null){
	  	ra951Response = new RA951Response();
	}
%>	
					<body class="demo_body">
						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12  mt-6">

								<h3 class="m-3"> Auditoria - Detalhe da Iteração </h3>
								<div class="col-md-12 row mt-3" >
									<div class="col-lg-6 col-ms-12 d-flex  justify-content-start mb-2 ">
										<label>Chave Eletrônica:</label>
										<input type="search" name="CHAVEELECT" class=" col-lg-6 col-md-9" maxlength="12"
											style="float: initial"  value="<%=ra951Response.getRA951RequestHeader() != null  ? ra951Response.getRA951RequestHeader().getCHAVEELECT()   : "" %>" disabled />

										
									</div>
									<div class="col-lg-6 col-md-12 d-flex   ">
										<label>CIF:</label>
										<input type="search" name="XCIF_CLIENT" class="col-md-4 col-lg-4" maxlength="12"
											style="float: initial" value="<%=ra951Response.getRA951RequestHeader() != null  ? ra951Response.getRA951RequestHeader().getCIF()   : "" %>"  disabled />

										<label>XNUC:</label>
										<input type="search" name="XNUC" class="col-md-4 col-lg-4" maxlength="12"
											style="float: initial" value="<%=ra951Response.getRA951RequestHeader() != null  ? ra951Response.getRA951RequestHeader().getXNUC()   : "" %>"  disabled />


									</div>
								</div>
								<div class="col-md-12 mt-5 mb-5">
									<table class="col-md-12 tablesorter" id="doc-tablesort">
										<thead>
											<th>Dados Alterados</th>
											<th>Valor Anterior</th>
											<th>Valor Actual</th>

										</thead>
										<tbody>
										<%
										
									if(ra951Response != null){
											for(RA951Occurs occurs : ra951Response.getRA951ListOccurs()){
												out.println("<tr>");
												out.println("<td>"+ occurs.getATRIBUTO() + "</td>");
												out.println("<td>"+ occurs.getVALORANT() + "</td>");
												out.println("<td>"+ occurs.getVALORACT() + "</td>");
												out.println("</tr>");
													}
									}

							%>
										
										</tbody>
									</table>
								</div>

							<jsp:include page="VoltarInicio.jsp" />
								
							</div>
					</div>		
					</body>
				</html>