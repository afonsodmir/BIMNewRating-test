<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
<%@ page import="com.via.app.ws.message.responses.RA609Response"%>
<%@ page import="com.via.app.ws.message.responses.RA609Occurs"%>
<%@ page import="com.via.app.ws.message.responses.*"%>
<%@ page import="java.util.List"%>
<%@ page import="com.via.app.*"%>
				<jsp:include page="Imports.jsp" />
				<jsp:include page="Header.jsp" />
				<jsp:include page="Loading.jsp" />


				<html>

				<jsp:include page="Notification.jsp" />

						<%
							RA609Response ra609Response = (RA609Response) session.getAttribute("RA609Response");
							if(ra609Response == null){
	  							ra609Response = new RA609Response();
							}
						%>
				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info d-flex flex-column search table-client-data mb-5">

							<h3 class="m-3 mt-5 mb-5"> Lista de Demonstrações Financeiras </h3>



				<div class="col-md-12 mt-5 mb-5 overflow-table-list">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
									<thead>
										<th>Ano /Versão </br> Documentos</th>
										<th>Documentos </br> do Exercício</th>
										<th> Versão DF </br> Vigente</th>
										<th> Versão DF </br> em Curso</th>
										<th>Template</th>
										<th>Estado</th>
										<th>Analista</th>
										<th>Data Ultima </br> Atualização</th>
										<th>Data </br> Aprovação</th>
										<th>Data de</br> Validade</th>
										<th>User que </br>Aprovou</th>
										<th>Criar DF </br>Exercício Fiscal</th>

									</thead>
									<tbody>
															<%	
						 			if (ra609Response !=null){ 
										int countValOccur = 0;
										for (RA609Occurs occurs : ra609Response.getRA609ListOccurs()) { 

												out.println("<tr>");
												 if(!occurs.getEXERCICIO_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getEXERCICIO_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+" \">"+occurs.getEXERCICIO()+"</a></td>");
												}
												else{
													out.println("<td>"+occurs.getEXERCICIO()+"</td>");
												}
												out.println("<td>");	
												out.println("<a href=\"../"+occurs.getDOCUM_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getDOCUMEXERC()+"&VERSAO="+occurs.getDOCUMVERSAO()+" \" class='btn btn-white btn-table'>");
												out.println("<svg xmlns='http://www.w3.org/2000/svg' xmlns:xlink='http://www.w3.org/1999/xlink' viewBox='0,0,256,256' width='64px' height='64px' fill-rule='nonzero'><defs><linearGradient x1='17' y1='46.25' x2='17' y2='55.004' gradientUnits='userSpaceOnUse' id='color-1'><stop offset='0' stop-color='#5c5c5c'>");
												out.println("</stop><stop offset='1' stop-color='#838383'></stop>");
												out.println("</linearGradient><linearGradient x1='32' y1='5.333' x2='32' y2='58.343' gradientUnits='userSpaceOnUse' id='color-2'>");
												out.println("<stop offset='0' stop-color='#7f8183'></stop><stop offset='1' stop-color='#6c6c6c'></stop></linearGradient>");
												out.println("<linearGradient x1='28' y1='5.333' x2='28' y2='58.343' gradientUnits='userSpaceOnUse' id='color-3'>");
												out.println("<stop offset='0' stop-color='#7f8183'></stop><stop offset='1' stop-color='#6c6c6c'></stop>");
												out.println("</linearGradient><linearGradient x1='28' y1='5.333' x2='28' y2='58.343' gradientUnits='userSpaceOnUse' id='color-4'>");
												out.println("<stop offset='0' stop-color='#7f8183'></stop><stop offset='1' stop-color='#6c6c6c'></stop>");
												out.println("</linearGradient><linearGradient x1='32' y1='5.333' x2='32' y2='58.343' gradientUnits='userSpaceOnUse' id='color-5'>");
												out.println("<stop offset='0' stop-color='#7f8183'></stop><stop offset='1' stop-color='#6c6c6c'></stop></linearGradient>");
												out.println("<linearGradient x1='32' y1='5.333' x2='32' y2='58.343' gradientUnits='userSpaceOnUse' id='color-6'>");
												out.println("<stop offset='0' stop-color='#7f8183'></stop><stop offset='1' stop-color='#6c6c6c'></stop>");
												out.println("</linearGradient></defs><g fill='none' fill-rule='nonzero' stroke='none' stroke-width='1' stroke-linecap='butt' stroke-linejoin='miter' stroke-miterlimit='10' stroke-dasharray='' stroke-dashoffset='0' font-family='none' font-weight='none' font-size='none' text-anchor='none' style='mix-blend-mode: normal'><g transform='scale(4,4)'><path d='M13,46v6c0,1.105 0.895,2 2,2h6z' fill='url(#color-1)'></path>");
												out.println("<path d='M52,37v-25c0,-1.302 -0.839,-2.402 -2,-2.816v-0.184c0,-1.654 -1.346,-3 -3,-3h-30c-1.654,0 -3,1.346 -3,3v0.184c-1.161,0.414 -2,1.514 -2,2.816v12c-1.654,0 -3,1.346 -3,3v26c0,2.757 2.243,5 5,5h37v0c0.071,0 0.142,-0.002 0.214,-0.005c2.123,-0.111 3.786,-1.941 3.786,-4.165v-13.83c0,-1.654 -1.346,-3 -3,-3zM44,11h5c0.552,0 1,0.448 1,1v6h-5c-0.552,0 -1,-0.448 -1,-1zM17,8h30c0.552,0 1,0.448 1,1h-32c0,-0.552 0.448,-1 1,-1zM11,53v-26c0,-0.552 0.448,-1 1,-1h7.93c0.335,0 0.646,0.166 0.832,0.445l2.812,4.216c0.557,0.839 1.491,1.339 2.499,1.339h19.927c0.552,0 1,0.448 1,1v21c0,0.709 0.209,1.394 0.56,2h-33.56c-1.654,0 -3,-1.346 -3,-3zM53,53.83c0,1.141 -0.849,2.112 -1.891,2.167c-0.552,0.025 -1.084,-0.165 -1.486,-0.547c-0.401,-0.382 -0.623,-0.896 -0.623,-1.45v-21c0,-1.654 -1.346,-3 -3,-3h-19.927c-0.337,0 -0.649,-0.167 -0.836,-0.447l-2.812,-4.217c-0.557,-0.837 -1.49,-1.336 -2.495,-1.336h-5.93v-12c0,-0.552 0.448,-1 1,-1h27v6c0,1.654 1.346,3 3,3h5v34c0,0.553 0.447,1 1,1c0.553,0 1,-0.447 1,-1v-15c0.552,0 1,0.448 1,1z' fill='url(#color-2)'>");
												out.println("</path><path d='M18,14h20v2h-20z' fill='url(#color-3)'></path><path d='M18,18h20v2h-20z' fill='url(#color-4)'></path>");
												out.println("<path d='M26,22h12v2h-12z' fill='url(#color-5)'></path><path d='M26,26h12v2h-12z' fill='url(#color-6)'></path>");
												out.println("</g></g></svg>");
												out.println("</a>");
												out.println("</td>");	
												if(!occurs.getVERSAOVIG_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getVERSAOVIG_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&ESTADO="+occurs.getESTADO()+"&TEMPLATE="+occurs.getTEMPLATE()+"&VERSAO="+occurs.getVERSAOVIG()+" \">"+occurs.getVERSAOVIG()+"</a></td>");
												}
												else{
													out.println("<td></td>");
												}
													if(!occurs.getVERSAOCUR_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getVERSAOCUR_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&ESTADO="+occurs.getESTADO()+"&TEMPLATE="+occurs.getTEMPLATE()+"&VERSAO="+occurs.getVERSAOCUR()+" \">"+occurs.getVERSAOCUR()+"</a></td>");
												}
												else{
													out.println("<td></td>");
												}
												out.println("<td>"+occurs.getTEMPLATE()+"</td>");
												out.println("<td>"+occurs.getESTADO()+"</td>");
												out.println("<td>"+occurs.getXNUC()+"</td>");												
												out.println("<td>"+occurs.getDTULTALT()+"</td>");		
												out.println("<td>"+occurs.getDTAPROV()+"</td>");		
												out.println("<td>"+occurs.getDTVALID()+"</td>");		
												out.println("<td>"+occurs.getXNUCAPROV()+"</td>");
												out.println("<td>");													
												if(occurs.getCRIACAODF().equalsIgnoreCase("S")){
													out.println("<a href=\"../"+occurs.getCRIACAODF_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+" \" class='btn btn-white btn-table'>");
													out.println("<svg xmlns='http://www.w3.org/2000/svg' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'>");
													out.println("<path d='M560-320h80v-80h80v-80h-80v-80h-80v80h-80v80h80v80ZM160-160q-33 0-56.5-23.5T80-240v-480q0-33 23.5-56.5T160-800h240l80 80h320q33 0 56.5 23.5T880-640v400q0 33-23.5 56.5T800-160H160Zm0-80h640v-400H447l-80-80H160v480Zm0 0v-480 480Z' />");
													out.println("</svg>");
													out.println("</a>");
												}
												out.println("</td>");												
												out.println("</tr>");
											}
									}
						 %>			
								</tbody>
								</table>
							</div>
														<form action="../RA6090" id='form_RA6090'
					method='Post'>
					<input type="hidden" id="input_first_page_RA6090" name="input_first_page_RA6090"  />
					<input type="hidden" id="input_next_page_RA6090" name="input_next_page_RA6090"  />
					</form>
					<ul class="pagination">
						<%
						boolean first_page = false;
						boolean next_page = false;
						if( session.getAttribute("RA609BeginPage") != null) 
						 first_page = (boolean) session.getAttribute("RA609BeginPage");
						if( session.getAttribute("RA609NextPage") != null)  
						 next_page = (boolean) session.getAttribute("RA609NextPage");
						%>
						<% if(first_page) { %>
						<li class="paginate_button page-item previous" id="first_page_RA6090"><a class="page-link"> &#10094; ❘
							</a></li>
						<%} if (next_page){ %>
						<li class="paginate_button page-item next" id="next_page_RA6090"><a class="page-link">&#x276F;</a></li>
						<%} %>
					</ul>	
					<jsp:include page="VoltarInicio.jsp" />
						</div>
					</div>
				</body>

				<script src="../js/CriaAtribuicao.js"></script>
