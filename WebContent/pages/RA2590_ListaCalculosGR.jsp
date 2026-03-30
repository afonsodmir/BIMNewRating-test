<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="com.via.app.ws.message.requests.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	<jsp:include page="Imports.jsp" />
	<jsp:include page="Header.jsp" />
	<jsp:include page="Loading.jsp" />
	<jsp:include page="Notification.jsp" />
	<jsp:include page="Menu.jsp" />
				<html>
			<%
			RA259RequestHeader ra259RequestHeader = (RA259RequestHeader) session.getAttribute("RA259RequestHeader");
			if(ra259RequestHeader == null){
				ra259RequestHeader = new RA259RequestHeader();

			}

			%>


				<body class="demo_body">


					<div class="main col-sm-11">

						<div class="client_info search table-client-data  mb-5">
							<div class="d-flex flex-column">
								<h3 class="m-3 mt-5 mb-5"> Lista de Cálculos de GR no Exercício de Avaliação </h3>
						<div class="col-md-12 d-flex  just-flex-depending ">
																	<form action="../RA2590" id='form_RA2591'
						method='Post'>
									<label>Cálculos de GR:</label>
									<select name="SELECT_GR" id="SELECT_GR" class="col-md-6" maxlength="12"
										style="float: initial" >
											<% RA189Response ra259Listbox = (RA189Response) session.getAttribute("RA259Listbox");
											 if (ra259Listbox !=null){ 
												for (RA189Occurs occurs : ra259Listbox.getRA189ListOccurs()) 
												{ 
																if(ra259RequestHeader != null && ra259RequestHeader.getCPESQUISA().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else{
																	out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
																}
												}
											 }
												%>	
									</select>
						</form>
						</div>

							</div>


							<div class="col-md-12 mt-5 mb-5" style="overflow-x:scroll;width:auto; white-space: nowrap;">
								<table class="col-md-12 tablesorter" id="doc-tablesort">
									<thead>
										<th>ID</th>
										<th>Data Cálcuclo</th>
										<th>Estado</th>
										<th>Exercício </br> Fiscal-Versão</th>
										<th>Versão DF</th>
										<th>PD</th>
										<th>GR Cálculado</th>
										<th>Submeter GR </br> no Rating</th>
										<th>Rejeitar</br>Submissão GR</th>
										<th>GR Submetido</th>
										<th>GR Final</th>
										<th>Modelo</th>
										<th>Nível de Seviço</th>
										<th>Data Limite</th>
										<th>Data Validade</th>
										<th>Cálculo  </br> Online / Batch</th>	
										<th>Cálc. p/ </br> publicação de DF</th>
										<th>Cálc. p/  </br> Alt. Dados Estatísticos</th>
										<th>Cálc. p/ </br> Alt. Dados do Cliente</th>
									</thead>
									<tbody>
										<%
										RA259Response ra259Response = (RA259Response) session.getAttribute("RA259Response");
										if (ra259Response !=null){ 
										   for (RA259Occurs occurs : ra259Response.getRA259ListOccurs()) { 
   
											   out.println("<tr>");
											   out.println("<td>"+occurs.getIDGR()+"</td>");
											   out.println("<td>"+occurs.getDTULTCALCULO()+"</td>");
											   out.println("<td>"+occurs.getDESTADO()+"</td>");											   
											   out.println("<td>"+occurs.getEXERCICIO()+"</td>");
											   out.println("<td>"+occurs.getVERSAO()+"</td>");
											   out.println("<td>"+  occurs.getPD().substring(0,  occurs.getPD().length()-2) + "," + occurs.getPD().substring(occurs.getPD().length()-2)+"</td>");
											   if(!occurs.getGR_RD().isEmpty()){
											   out.println("<td><a href=\"../"+occurs.getGR_RD()+"0?FASTPATH=S&IDGR="+occurs.getIDGR()+" \"> "+occurs.getGR()+"</a></td>");
											   }
											   else{
												   out.println("<td> </td>");
											   }
											   if(!occurs.getINDAPL_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getINDAPL_RD()+"0?FASTPATH=S&IDGR="+occurs.getIDGR()+" \" class='btn btn-white btn-table ' >");
													out.println("<svg fill='#000000' height='24px' width='24px' version='1.1' id='Layer_1' xmlns='http://www.w3.org/2000/svg' xmlns:xlink='http://www.w3.org/1999/xlink' viewBox='0 0 512 512' xml:space='preserve'> ");
													out.println("<g><g><g><path d='M495.736,290.773C509.397,282.317,512,269.397,512,260.796c0-22.4-18.253-47.462-42.667-47.462H349.918 ");
													out.println("	c-4.284-0.051-25.651-1.51-25.651-25.6c0-4.71-3.814-8.533-8.533-8.533s-8.533,3.823-8.533,8.533 ");
													out.println("	c0,33.749,27.913,42.667,42.667,42.667h119.467c14.182,0,25.6,16.631,25.6,30.396c0,4.437,0,17.946-26.53,20.855 ");
													out.println("	c-4.506,0.495-7.834,4.42-7.586,8.951c0.239,4.523,3.985,8.064,8.516,8.064c14.114,0,25.6,11.486,25.6,25.6 ");
													out.println("	s-11.486,25.6-25.6,25.6h-17.067c-4.719,0-8.533,3.823-8.533,8.533s3.814,8.533,8.533,8.533c14.114,0,25.6,11.486,25.6,25.6 ");
													out.println("	s-11.486,25.6-25.6,25.6h-25.6c-4.719,0-8.533,3.823-8.533,8.533s3.814,8.533,8.533,8.533c8.934,0,17.067,8.132,17.067,17.067 ");
													out.println("	c0,8.61-8.448,17.067-17.067,17.067h-128c-35.627,0-48.444-7.074-63.292-15.258c-12.553-6.921-26.786-14.763-54.963-18.79 ");
													out.println("	c-4.668-0.674-8.994,2.577-9.66,7.236c-0.666,4.668,2.569,8.994,7.236,9.66c25.105,3.584,37.325,10.325,49.152,16.845 ");
													out.println("	c15.497,8.542,31.505,17.374,71.526,17.374h128c17.869,0,34.133-16.273,34.133-34.133c0-6.229-1.775-12.134-4.83-17.229 ");
													out.println("	c21.794-1.877,38.963-20.224,38.963-42.505c0-10.829-4.062-20.736-10.735-28.271C500.42,358.212,512,342.571,512,324.267 ");
													out.println("	C512,310.699,505.634,298.59,495.736,290.773z'/> ");
													out.println("<path d='M76.8,443.733c9.412,0,17.067-7.654,17.067-17.067S86.212,409.6,76.8,409.6c-9.412,0-17.067,7.654-17.067,17.067 ");
													out.println("	S67.388,443.733,76.8,443.733z'/> ");
													out.println("<path d='M179.2,247.467c25.353,0,57.429-28.297,74.3-45.167c36.634-36.634,36.634-82.167,36.634-151.1 ");
													out.println("	c0-5.342,3.191-8.533,8.533-8.533c29.508,0,42.667,13.158,42.667,42.667v102.4c0,4.71,3.814,8.533,8.533,8.533 ");
													out.println("	s8.533-3.823,8.533-8.533v-102.4c0-39.083-20.659-59.733-59.733-59.733c-14.831,0-25.6,10.769-25.6,25.6 ");
													out.println("	c0,66.978,0,107.401-31.633,139.034C216.661,215.006,192.811,230.4,179.2,230.4c-4.719,0-8.533,3.823-8.533,8.533 ");
													out.println("	S174.481,247.467,179.2,247.467z'/> ");
													out.println("<path d='M145.067,213.333H8.533c-4.719,0-8.533,3.823-8.533,8.533v256c0,4.71,3.814,8.533,8.533,8.533h136.533 ");
													out.println("	c4.719,0,8.533-3.823,8.533-8.533v-256C153.6,217.156,149.786,213.333,145.067,213.333z M136.533,469.333H17.067V230.4h119.467 ");
													out.println("	V469.333z'/>");
													out.println("</g></g></g></svg>");
													out.println("</a></td>");
												}else{
													out.println("<td> </td>");
												}
												if(!occurs.getINDREJ_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getINDREJ_RD()+"0?FASTPATH=S&IDGR="+occurs.getIDGR()+" \" class='btn btn-white btn-table '>");
													out.println("<svg fill='#000000' height='24px' width='24px' version='1.1' id='Layer_1' xmlns='http://www.w3.org/2000/svg' xmlns:xlink='http://www.w3.org/1999/xlink' viewBox='0 0 512 512' xml:space='preserve'><g><g><g><path d='M76.8,247.467c9.412,0,17.067-7.654,17.067-17.067c0-9.412-7.654-17.067-17.067-17.067 c-9.412,0-17.067,7.654-17.067,17.067C59.733,239.812,67.388,247.467,76.8,247.467z'/>");
													out.println("<path d='M495.736,221.227C505.634,213.41,512,201.301,512,187.733c0-18.295-11.58-33.946-27.802-39.996 c6.673-7.535,10.735-17.434,10.735-28.271c0-22.281-17.169-40.627-38.963-42.505c3.055-5.094,4.83-10.999,4.83-17.229 ");
													out.println("c0-17.86-16.265-34.133-34.133-34.133h-128c-40.021,0-56.03,8.832-71.526,17.374c-11.827,6.519-24.047,13.261-49.152,16.845 ");
													out.println("c-4.668,0.666-7.902,4.992-7.236,9.66c0.666,4.659,4.949,7.885,9.66,7.236c28.177-4.028,42.411-11.87,54.963-18.79 ");
													out.println("c14.848-8.183,27.665-15.258,63.292-15.258h128c8.619,0,17.067,8.456,17.067,17.067c0,8.934-8.132,17.067-17.067,17.067 ");
													out.println("c-4.719,0-8.533,3.823-8.533,8.533s3.814,8.533,8.533,8.533h25.6c14.114,0,25.6,11.486,25.6,25.6s-11.486,25.6-25.6,25.6 ");
													out.println("c-4.719,0-8.533,3.823-8.533,8.533c0,4.71,3.814,8.533,8.533,8.533h17.067c14.114,0,25.6,11.486,25.6,25.6 ");
													out.println("s-11.486,25.6-25.6,25.6c-4.531,0-8.277,3.541-8.516,8.064c-0.247,4.531,3.081,8.457,7.586,8.951 ");
													out.println("c26.53,2.91,26.53,16.418,26.53,20.847c0,13.773-11.418,30.404-25.6,30.404H349.867c-14.763,0-42.667,8.917-42.667,42.667 ");
													out.println("c0,4.71,3.814,8.533,8.533,8.533s8.533-3.823,8.533-8.533c0-24.09,21.367-25.549,25.6-25.6h119.467 ");
													out.println("c24.414,0,42.667-25.054,42.667-47.471C512,242.603,509.397,229.683,495.736,221.227z'/>");
													out.println("<path d='M349.867,315.733c-4.719,0-8.533,3.823-8.533,8.533v102.4c0,29.508-13.158,42.667-42.667,42.667 ");
													out.println("c-5.342,0-8.533-3.192-8.533-8.533c0-68.932,0-114.466-36.634-151.1c-16.87-16.87-48.947-45.167-74.3-45.167 ");
													out.println("c-4.719,0-8.533,3.823-8.533,8.533s3.814,8.533,8.533,8.533c13.611,0,37.461,15.394,62.234,40.166 ");
													out.println("c31.633,31.633,31.633,72.055,31.633,139.034c0,14.831,10.769,25.6,25.6,25.6c39.074,0,59.733-20.651,59.733-59.733v-102.4 ");
													out.println("C358.4,319.556,354.586,315.733,349.867,315.733z'/><path d='M145.067,25.6H8.533C3.814,25.6,0,29.423,0,34.133v256c0,4.71,3.814,8.533,8.533,8.533h136.533 ");
													out.println("c4.719,0,8.533-3.823,8.533-8.533v-256C153.6,29.423,149.786,25.6,145.067,25.6z M136.533,281.6H17.067V42.667h119.467V281.6z'/></g></g></g></svg> ");
													out.println("</a></td>");
													}else{
													out.println("<td> </td>");
												}
											   out.println("<td>"+occurs.getGRREVISTO()+"</td>");
											   out.println("<td class=\"td_GrFinal\">"+occurs.getGRFINAL()+"</td>");	
											   out.println("<td>"+occurs.getMODELO()+"</td>");											   
											   out.println("<td>"+occurs.getNIVELSERV()+"</td>");
											   out.println("<td>"+occurs.getDTLIMITE()+"</td>");
											   out.println("<td>"+occurs.getVALIDADE()+"</td>");
											   out.println("<td>"+occurs.getINDCALCOB()+"</td>");
											   out.println("<td>"+occurs.getINDCALCDF()+"</td>");
											   out.println("<td>"+occurs.getINDCALCDEST()+"</td>");											   
											   out.println("<td>"+occurs.getINDCALCDCLI()+"</td>");
											   out.println("</tr>");
										   }  
									   } %>	
				
									</tbody>
								</table>
							</div>
				<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA259BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA259BeginPage");
				if( session.getAttribute("RA259NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA259NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA2590"><a class="page-link"> &#10094;
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA2590"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<jsp:include page="VoltarInicio.jsp" />
						</div>
					</div>		
						<form action="../RA2590" id='form_RA2590'
			method='Post'>
			<input type="hidden" id="input_first_page_RA2590" name="input_first_page_RA2590"  />
			<input type="hidden" id="input_next_page_RA2590" name="input_next_page_RA2590"  />
			<input type="hidden" id="input_SELECT_GR" name="input_SELECT_GR"  />
			</form>
				</body>

				<script src="../js/RA2590.js"></script>

				</html>