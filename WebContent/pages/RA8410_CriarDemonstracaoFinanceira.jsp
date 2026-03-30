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
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA841Response ra841Response = (RA841Response) session.getAttribute("RA841Response");

	%>
					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12  mt-6">
							
					<form action="../RA8410" id='form_RA8410'
						method='Post'>
						
								<h3 class="m-3 mb-5"> Criar Demonstração Financeira (Provisória)</h3>

								<div class="col-md-12  ">

									<div class="col-md-12 d-flex mb-5 ">

										<label>Exercício/Versão:</label>
										<input type="search" name="EXERCICIO" class="col-md-2" maxlength="12"
											style="float: initial" value="<%=ra841Response.getRA841Output().getEXERCICIO() %>" readonly   />

										
										<label>Template:</label>
										<select name="TEMPLATE" class="col-md-3 " maxlength="12"
											style="float: initial" placeholder="Analista -1234">
													<% RA189Response ra841Listbox = (RA189Response) session.getAttribute("RA841Listbox");
													 if (ra841Listbox !=null){ 
														for (RA189Occurs occurs : ra841Listbox.getRA189ListOccurs()) 
														{ 
														if(ra841Response != null && ra841Response.getRA841Output().getIDTEMPLATE().trim().contentEquals(occurs.getCAMPO().trim())){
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

									
									<div class="col-lg-5 col-md-6 d-flex  ">
						<% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white w-auto" name="btCriarDF" formaction="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0" value="Criar">Criar DF Provisória</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white w-auto" name="btCriarDF" formaction="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0" value="Criar">Criar DF Provisória</button>
                                  <% } %>



                              <% if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
									<button class="btn btn-white w-auto" name="btCopiarDF" formaction="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0" value="Copiar">Criar cópia da última DF</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
					<button class="btn btn-white w-auto" name="btCopiarDF" formaction="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0" value="Copiar">Criar cópia da última DF</button>
                                  <% } %>								  
									
									</div>
								</div>
								<input type="hidden" id="C2COD" name="C2COD"  />
								<input type="hidden" id="AceitaCriar" name="AceitaCriar"  />	
								</form>
								<jsp:include page="VoltarInicio.jsp" />
							</div>
						</div>	
					<%
					if(ra841Response != null && ra841Response.getRA841Output().getINDPOPUP().trim().contentEquals("S")){
					%>
						<!-- Modal -->
					<div id="popup_alerta">
						<div class="modal fade show d-flex align-items-center justify-content-center bg-secondary bg-opacity-75"
							style="display: block;">
							<div class="modal-dialog modal-lg modal-dialog-centered">
								<div class="modal-content p-3">
									<div class="modal-body">
										<p class="mb-1">Já existem Demonstração Financeira para o Exercício.</p>
										<div class="d-flex justify-content-center gap-5 mt-2 align-items-center">
											<p class="m-0">Pretende criar nova versão DF?</p>
											<div>
												<button class="px-4 py-1" name="btAceitaCriarDF" value="execute" id="btAceitaCriarAss" type="button">Sim</button>
												<button class="px-4 py-1" name="btRejeita" id="btRejeita" type="button">Não</button>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				<%
					}
					%>
					</body>
		<script src="../js/RA8410_CriarDemonstracaoFinanceira.js"></script>