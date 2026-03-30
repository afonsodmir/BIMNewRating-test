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
			
	<%
	RA902Response ra902Response = (RA902Response) session.getAttribute("RA902Response");
	if(ra902Response == null){
	  	ra902Response = new RA902Response();
	}
%>			
			<body class="demo_body">
<div class="main col-sm-11">
   
		<div class="client_info search col-md-12  mb-5">
										<form action="../RA9020" id='form_RA9020'
						method='Post'>
							<h3 class="m-3 mb-5">Mapa de Audit Trail</h3>

		<div class="col-md-8  mb-5 ">
									<div class="col-md-12 d-flex mb-5 ">
								<label class="col-md-2">CIF:</label>
								<input type="search" name="XCIF_CLIENT"   class="col-md-6 col-lg-4 " maxlength="12"
									style="float: initial" value="<%=ra902Response.getRA902Request() != null  ?  ra902Response.getRA902Request().getCIF() : ""  %>"   />
					</div>

									<div class="col-md-12 d-flex mb-5 ">
								<label class="col-md-2">XNUC:</label>
								<input type="search" name="XNUC"   class="col-md-6 col-lg-4 " maxlength="12"
									style="float: initial" value="<%=ra902Response.getRA902Request() != null  ?  ra902Response.getRA902Request().getXNUC() : "" %>"   />
									</div>
									<div class="col-md-12 d-flex mb-5 ">
								<label class="col-md-2">Grupo de Acções:</label>
								<select name="SELECT_GRUPO_ACCOES"   class="col-md-6 col-lg-4 " maxlength="12" style="float: initial">
											<% RA189Response ra902Listbox = (RA189Response) session.getAttribute("ra902Listbox");
											 if (ra902Listbox !=null){ 
												for (RA189Occurs occurs : ra902Listbox.getRA189ListOccurs()) 
												{ 
																		
					
										if(ra902Response.getRA902Request() != null && ra902Response.getRA902Request().getGRPACCOES().trim().contentEquals(occurs.getCAMPO().trim())){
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
								<label class="col-md-2">Auditoria a partir de:</label>
								<input type="date" name="APARTIR"   class="col-md-6 col-lg-4 " maxlength="12"
									style="float: initial" value="<%=ra902Response.getRA902Request() != null  ?  ra902Response.getRA902Request().getDATA()  : "" %>"    />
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