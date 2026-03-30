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

	RA501Response ra501Response = (RA501Response) session.getAttribute("RA501Response");

	%>
					<body class="demo_body">
						<div class="main col-sm-11 pt-5">

							<div class="client_info table-client-data custom-border-top col-md-12  mt-6">
										<form action="../RA5010" id='form_RA5010'
						method='Post'>
						<div class="d-flex flex-column">
							<h3 class="m-3 mt-3 mb-5"> Criar Associação de Documnetos</h3>
							<div class="col-md-12  mb-5 ">
								<div class="d-flex labels-container-flex-column flex-wrap gap-3">
									<div class="d-flex flex-row">
									<label>Ano:</label>
									<select  name="SELECT_ANO"   maxlength="12"
											style="float: initial" >
											<% RA189Response ra5011Listbox = (RA189Response) session.getAttribute("RA5011Listbox");
											 if (ra5011Listbox !=null){ 
												for (RA189Occurs occurs : ra5011Listbox.getRA189ListOccurs()) 
												{ 
																
																if(ra501Response != null && ra501Response.getRA501Output().getANO().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else{
																	out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
																}
												}
											 }
											out.println("</select>");
												%>	
									</select>
									
									
								</div>
								<div class="d-flex flex-row">
									<label>Mês:</label>
									<select  name="SELECT_MES"  maxlength="12"
											style="float: initial" >
											<% RA189Response ra5012Listbox = (RA189Response) session.getAttribute("RA5012Listbox");
											 if (ra5012Listbox !=null){ 
												for (RA189Occurs occurs : ra5012Listbox.getRA189ListOccurs()) 
												{ 
																if(ra501Response != null && ra501Response.getRA501Output().getMES().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else{
																	out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
																}
												}
											 }
											out.println("</select>");
												%>	
									</select>
								</div>


								<div class="d-flex flex-row">
									<label>Tipo de Empresa: </label>
									<select  name="SELECT_TIPOE" id="SELECT_TIPOE"    maxlength="12"
											style="float: initial"  >
											<% RA189Response ra5013Listbox = (RA189Response) session.getAttribute("RA5013Listbox");
											 if (ra5013Listbox !=null){ 
												for (RA189Occurs occurs : ra5013Listbox.getRA189ListOccurs()) 
												{ 
																if(ra501Response != null && ra501Response.getRA501Output().getTIPOEMPRESA().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else{
																	out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
																}
												}
											 }
											out.println("</select>");
												%>	
									</select>
									
																	</div>





								<div class="d-flex flex-row">
									<label>Prioridade: </label>
									<select  name="SELECT_PRIO"   maxlength="12"
											style="float: initial"  >
											<% RA189Response ra5014Listbox = (RA189Response) session.getAttribute("RA5014Listbox");
											 if (ra5014Listbox !=null){ 
												for (RA189Occurs occurs : ra5014Listbox.getRA189ListOccurs()) 
												{ 
																if(ra501Response != null && ra501Response.getRA501Output().getPRIORIDADE().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else{
																	out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
																}
												}
											 }
											out.println("</select>");
												%>	
									</select>
								</div>
							</div>	
						</div>
								

									
									<div class="col-lg-5 col-md-8 d-flex mb-3 ">
										<button name="btCriarAss" class="btn btn-white" value="Criar" >Criar Associação</button>
									
									</div>
								</div>
								<input type="hidden" id="C2COD" name="C2COD"  />
								<input type="hidden" id="AceitaCriarAss" name="AceitaCriarAss"  />	
				</form>								
							<jsp:include page="VoltarInicio.jsp" />								
							</div>
						</div>
					<%
					if(ra501Response != null && ra501Response.getRA501Output().getINDPOPUP().trim().contentEquals("S")){
					%>
						<!-- Modal -->
					<div id="popup_alerta">
						<div class="modal fade show d-flex align-items-center justify-content-center bg-secondary bg-opacity-75"
							style="display: block;">
							<div class="modal-dialog modal-lg modal-dialog-centered">
								<div class="modal-content p-3">
									<div class="modal-body">
										<p class="mb-1">Já existem documentos carregados para o Exercício Fiscal <%= ra501Response != null  ? ra501Response.getRA501Output().getANO().trim()+"/"+ra501Response.getRA501Output().getMES().trim() : "AAAA/MM"   %> .</p>
										<div class="d-flex justify-content-center gap-5 mt-2 align-items-center">
											<p class="m-0">Pretende criar nova versão de documentação para o Exercício?</p>
											<div>
												<button class="px-4 py-1" type="button" name="btAceitaCriarAss" value="execute" id="btAceitaCriarAss" >Sim</button>
												<button class="px-4 py-1" type="button" name="btRejeita" id="btRejeita" >Não</button>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				<%} %>
					</body>
		<script src="../js/RA5010_CriarExercicioFiscal.js"></script>