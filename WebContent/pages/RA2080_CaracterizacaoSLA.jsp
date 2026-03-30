<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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
			<jsp:include page="Notification.jsp" />\	
	<%
			RA208Request ra208Request = (RA208Request) session.getAttribute("RA208Request");
			if(ra208Request == null){
				ra208Request = new RA208Request();

			}
	%>
					<body class="demo_body">
						<div class="main col-sm-11 pt-5">

							<div class="client_info table-client-data custom-border-top col-md-12  mt-6">
										<form action="../RA2080" id='form_RA2080'
						method='Post'>
						<div class="d-flex flex-column">
							<h3 class="m-3 mt-3 mb-5"> Caracterização de SLA’s</h3>
							<div class="col-md-12  mb-5 ">
								<div class="d-flex labels-container-flex-column flex-wrap gap-3">
								<div class="d-flex flex-row">
									<label>Exercício Fiscal: </label>
									<select  name="SELECT_EXERCICIO" id="SELECT_EXERCICIO"    maxlength="12"
											style="float: initial"  >
											<% RA189Response ra2081Listbox = (RA189Response) session.getAttribute("RA2081Listbox");
											 if (ra2081Listbox !=null){ 
												for (RA189Occurs occurs : ra2081Listbox.getRA189ListOccurs()) 
												{ 
																if(ra208Request != null && ra208Request.getEXERCICIO().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else if(ra208Request != null && ra208Request.getEXERCICIO().trim().contentEquals(occurs.getCAMPO().trim())){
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
								<div class="d-flex flex-row">
									<label>Tipo de Empresa: </label>
									<select  name="SELECT_TIPOE" id="SELECT_TIPOE"    maxlength="12"
											style="float: initial"  >
											<% RA189Response ra2082Listbox = (RA189Response) session.getAttribute("RA2082Listbox");
											 if (ra2082Listbox !=null){ 
												for (RA189Occurs occurs : ra2082Listbox.getRA189ListOccurs()) 
												{ 
																if(ra208Request != null && ra208Request.getTIPOEMPRESA().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else if(ra208Request != null && ra208Request.getTIPOEMPRESA().trim().contentEquals(occurs.getCAMPO().trim())){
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





								<div class="d-flex flex-row">
									<label>Prioridade: </label>
									<select  name="SELECT_PRIO"   maxlength="12"
											style="float: initial" id ="SELECT_PRIO" >
											<% RA189Response ra2083Listbox = (RA189Response) session.getAttribute("RA2083Listbox");
											 if (ra2083Listbox !=null){ 
												for (RA189Occurs occurs : ra2083Listbox.getRA189ListOccurs()) 
												{ 
																if(ra208Request != null && ra208Request.getPRIORIDADE().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else if(ra208Request  != null && ra208Request.getPRIORIDADE().trim().contentEquals(occurs.getCAMPO().trim())){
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
								

									
									<div class="col-lg-5 col-md-8 d-flex mb-3 ">
										<button name="btCaracterizar" class="btn btn-white" value="btCaracterizar" >Caracterizar SLA’s</button>
									
									</div>
								</div>
								<input type="hidden" id="C2COD" name="C2COD"  />
								<input type="hidden" id="C2COD2" name="C2COD2"  />
				</form>								
							<jsp:include page="VoltarInicio.jsp" />								
							</div>
						</div>
					</body>
		<script src="../js/RA2080.js"></script>