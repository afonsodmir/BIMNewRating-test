<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
<%@ page import="com.via.app.ws.message.responses.*"%>
<%@ page import="java.util.List"%>
<%@ page import="com.via.app.*"%>
				<jsp:include page="Imports.jsp" />
				<jsp:include page="Header.jsp" />
				<jsp:include page="Loading.jsp" />


				<html>

				<jsp:include page="Notification.jsp" />
	<%
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA839Response ra839Response = (RA839Response) session.getAttribute("RA839Response");
	if(ra839Response == null){
	  ra839Response = new RA839Response();
	}
	%>	
				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info custom-border-top table-client-data  col-md-12 mt-6">

							<div class="d-flex flex-column">
								<h3 class="m-3 mt-5 mb-5"> Lista de Simulações (DF's Provisórias) </h3>
								<div class="col-md-12 d-flex  justify-content-start ">
						<form action="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0"
                              method='Get'>
							  			<input type="hidden" name="FASTPATH" value="S" />
                              <% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white btn-size-22" type="submit"> Demonstrações Financeiras Provisórias</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white btn-size-22" disabled > Demonstrações Financeiras Provisórias</button>
                                  <% } %>
                    </form >
								</div>
							</div>
							<form id='form_RA6490' class="bal-form " class=".bal-form " method="Post">
							<div class="col-md-12 d-flex just-flex-depending align-items-center">
								<label>Data Simulações >=</label>
								<input type="date" name="DTALTMIN" class="col-md-2 select-style-right" maxlength="12"
									style="float: initial" value="<%=ra839Response.getRA839Output().getDTALTMIN() %>"  />

									<label>Data Simulações <=</label>
									<input type="date" name="DTALTMAX" class="col-md-2 select-style-right" maxlength="12"
										style="float: initial" value="<%=ra839Response.getRA839Output().getDTALTMAX() %>"  />	
					<div class=" col-lg-2 col-md-4 d-flex">	
						<button type='submit' class="cli-search  btn  m-0 p-1 "  name="btt_execute"
							value="">
							<svg version="1.1" id="search-icon" xmlns="http://www.w3.org/2000/svg"
								xmlns:xlink="http://www.w3.org/1999/xlink" x="0px" y="0px"
								viewBox="0 0 118.783 118.783" style="enable-background: new 0 0 118.783 118.783"
								xml:space="preserve">
								<g>
									<path
										d="M115.97,101.597L88.661,74.286c4.64-7.387,7.333-16.118,7.333-25.488c0-26.509-21.49-47.996-47.998-47.996		S0,22.289,0,48.798c0,26.51,21.487,47.995,47.996,47.995c10.197,0,19.642-3.188,27.414-8.605l26.984,26.986		c1.875,1.873,4.333,2.806,6.788,2.806c2.458,0,4.913-0.933,6.791-2.806C119.72,111.423,119.72,105.347,115.97,101.597z		 M47.996,81.243c-17.917,0-32.443-14.525-32.443-32.443s14.526-32.444,32.443-32.444c17.918,0,32.443,14.526,32.443,32.444		S65.914,81.243,47.996,81.243z" />
								</g>
							</svg>
						</button>
					</div>
												</div>		
						</form>

							<div class="col-md-12 mt-5 mb-5 overflow-table-list">
								<table class="col-md-12 tablesorter" id="doc-tablesort">
									<thead>
										<th class="table-elements">Exercício</br>Fiscal - Versão</th>
										<th class="table-elements">DF</br> Provisória </th>
										<th class="table-elements">Modelo Rating</th>
										<th class="table-elements">ID GR</th>
										<th class="table-elements">GR </br> Calculado</th>
										<th class="table-elements">PD</th>
										<th class="table-elements">Utilizador que solicitou</th>
										<th class="table-elements">Data/Hora</br> Simulação</th>
									</thead>
									<tbody>
											<%	
											if (ra839Response !=null){ 
												for (RA839Occurs occurs : ra839Response.getRA839ListOccurs()) { 
														out.println("<tr>");
														out.println("<td>"+occurs.getEXERCICIO()+"</td>");
														out.println("<td>"+occurs.getVERSAO()+"</td>");
														out.println("<td>"+occurs.getMODELO()+"</td>");
														if(occurs.getIDGR().contentEquals("00000")){
															out.println("<td></td>");
														}
														else{
															out.println("<td>"+occurs.getIDGR()+"</td>");
														}
														if(occurs.getGR_RD().isEmpty()){
																if(occurs.getGR().contentEquals("000")){
																	out.println("<td></td>");
																}
																else{
																	out.println("<td>"+occurs.getGR()+"</td>");
																}
														} else {
															out.println("<td><a href=\"../"+occurs.getGR_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&VERSAO="+occurs.getVERSAO()+"&IDGR="+occurs.getIDGR()+" \">"+occurs.getGR()+"</a></td>");											
														}
														if(occurs.getPD().contentEquals("000")){
															out.println("<td></td>");
														}
														else{
															out.println("<td>"+occurs.getPD()+"</td>");
														}
														out.println("<td>"+occurs.getXNUCSIM()+"</td>");
														out.println("<td>"+occurs.getDTSIMULACAO()+"</td>");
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