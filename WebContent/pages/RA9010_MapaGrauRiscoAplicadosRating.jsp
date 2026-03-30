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

<div class="main col-sm-11">
   	<%
	RA901Response ra901Response = (RA901Response) session.getAttribute("RA901Response");
	if(ra901Response == null){
	  	ra901Response = new RA901Response();
	}
%>
		<div class="client_info search col-md-12  mb-5">
					<form action="../RA9010" id='form_RA6010'
						method='Post'>
						<h3 class="m-3 mb-5">Mapa de Graus de Risco Aplicados no Rating</h3>

						<div class="col-md-8  mb-5 ">
							<div class="col-md-12 d-flex mb-5 ">
								<label>Pesquisa por Nome ou CIF:</label>
								<input type="search" name="XCIF_CLIENT"class="col-md-6 col-lg-4 " maxlength="12"
									style="float: initial" value="<%=ra901Response.getRA901Request() != null  ? ra901Response.getRA901Request().getCIF()   : ""  %>"   />
							</div>
							<div class="col-md-12 d-flex mb-5 ">
								<label>Clientes com o Modelo de Rating:</label>
								<select name="SELECT_MAPA" class="col-md-6 col-lg-4 " maxlength="12" style="float: initial">
											<% RA189Response ra901Listbox = (RA189Response) session.getAttribute("RA901Listbox");
											 if (ra901Listbox != null){ 
												for (RA189Occurs occurs : ra901Listbox.getRA189ListOccurs()) 
												{ 
																		
					
										if(ra901Response.getRA901Request() != null && ra901Response.getRA901Request().getMODELO().trim().contentEquals(occurs.getCAMPO().trim())){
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
						<div class="col-md-12 d-flex mb-5 ">
								<label>Clientes com Cálculo a partir de:</label>
								<input type="date" name="APARTIR" class="col-md-6 col-lg-4 " maxlength="12"
									style="float: initial"  value="<%=ra901Response.getRA901Request() != null  ? ra901Response.getRA901Request().getDATA()   : ""  %>"   />
							</div>

					
					
					
					<div class="col-lg-5 col-md-8 d-flex mb-3 ">
							<button type='submit' class="btn btn-white w-auto" style="float: right" name="btt_execute" value="listClients">
								Solicitar Mapa
							</button>
						</div>
										</div>
					</form>
									<jsp:include page="VoltarInicio.jsp" />
					</div>
				</div>



			</body>

			<script src="../js/RA1190_Alertas.js"></script>