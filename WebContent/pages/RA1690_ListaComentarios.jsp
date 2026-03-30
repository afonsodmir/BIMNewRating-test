<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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


				<html>
					<body class="demo_body">
						<jsp:include page="Menu.jsp" />
						<%
							RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
							if(ra109Response==null){ 
							  ra109Response=new RA109Response(); 
							}
							
							RA162Request ra162Request=(RA162Request) session.getAttribute("RA162Request");
							if(ra162Request==null){ 
							  ra162Request=new RA162Request(); 
							}
						
							RA169Response ra169Response = (RA169Response) session.getAttribute("RA169Response");
							if(ra169Response == null){
	  							ra169Response = new RA169Response();
							}
						%>

						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12  mt-6">

								<h3 class="m-3"> Lista Comentários e Anexos (Cálculos de GR) </h3>

								<div class="col-md-12 d-flex mt-5  ">
									<label>ID Cálculo Grau de Risco:</label>
									<input type="search" name="CIF_CLIENT" class="col-md-2 col-lg-1" maxlength="12"
										style="float: initial"  value="<%=ra169Response.getRA169Output().getIDGR() %>" readonly />

								</div>
								<div class="col-md-12 d-flex justify-content-end   ">
                            <form action="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0"
                              method='Get'>
										<input type="hidden" name="FASTPATH" value="S" />
							  			<input type="hidden" name="IDGR" value="<%=ra169Response.getRA169Output().getIDGR() %>"  />
                              <% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " type="submit">Criar Comentário</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit">Criar Comentário</button>
                                  <% } %>
                            </form>
								</div>


							
				<div class="col-md-12 mt-5 mb-5 overflow-table-list">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
											<thead>
												<th>XNUC</th>
												<th>Natureza do Comentário </th>
												<th>Comentário Reduzido</th>
												<th>Anexo</th>
												<th>Data/Hora</th>
												<th>Comentário Completo</th>
												<th>Editar</th>
												<th>Eliminar</th>
												




											</thead>
											<tbody>
												<%
												if (ra169Response !=null){ 
													int countValOccur = 0;
													for (RA169Occurs occurs : ra169Response.getRA169ListOccurs()) { 
														out.println("<tr>");
															out.println("<td>"+occurs.getXNUC()+"</td>");
															out.println("<td>"+occurs.getORIGCOMENT()+"</td>");
															out.println("<td>"+occurs.getCOMENTARIO()+"</td>");
															out.println("<td>"+occurs.getINDANEXO()+"</td>");
															out.println("<td>"+occurs.getDATAHORA()+"</td>");
															out.println("<td><a href=\"../"+occurs.getCOMCOMP_RD()+"0?FASTPATH=S&IDCOMENT="+occurs.getIDCOMENT()+"&IDGR="+ra169Response.getRA169Output().getIDGR()+" \" class='btn btn-white btn-table'> <svg xmlns='http://www.w3.org/2000/svg' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'> <path d='M320-240h320v-80H320v80Zm0-160h320v-80H320v80ZM240-80q-33 0-56.5-23.5T160-160v-640q0-33 23.5-56.5T240-880h320l240 240v480q0 33-23.5 56.5T720-80H240Zm280-520v-200H240v640h480v-440H520ZM240-800v200-200 640-640Z'/> </svg> </a> </td>"); 
															out.println("<td><a href=\"../"+occurs.getUPDCOMENT_RD()+"0?FASTPATH=S&IDCOMENT="+occurs.getIDCOMENT()+"&IDGR="+ra169Response.getRA169Output().getIDGR()+" \" class='btn btn-white btn-table'> <svg xmlns='http://www.w3.org/2000/svg' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'> <path d='M200-200h57l391-391-57-57-391 391v57Zm-80 80v-170l528-527q12-11 26.5-17t30.5-6q16 0 31 6t26 18l55 56q12 11 17.5 26t5.5 30q0 16-5.5 30.5T817-647L290-120H120Zm640-584-56-56 56 56Zm-141 85-28-29 57 57-29-28Z' /> </svg> </a> </td>"); 
															out.println("<td><a href=\"../"+occurs.getDELCOMENT_RD()+"0?FASTPATH=S&IDCOMENT="+occurs.getIDCOMENT()+"&IDGR="+ra169Response.getRA169Output().getIDGR()+" \" class='btn btn-white btn-table'> <svg xmlns='http://www.w3.org/2000/svg' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'> <path d='m376-300 104-104 104 104 56-56-104-104 104-104-56-56-104 104-104-104-56 56 104 104-104 104 56 56Zm-96 180q-33 0-56.5-23.5T200-200v-520h-40v-80h200v-40h240v40h200v80h-40v520q0 33-23.5 56.5T680-120H280Zm400-600H280v520h400v-520Zm-400 0v520-520Z' /> </svg> </a> </td>"); 
														out.println("</tr>");
													}
												}
												%>
											</tbody>
										</table>
											</div>
						<!-- Modal -->
<% if( session.getAttribute("RA162Request_POPDELETE") != null){ %>	
						<!-- Modal -->
					<div id="popup_alerta">	
					<form action="../RA1620" id='form_RA1620'
					method='Post'>
						<div class="modal fade show d-flex align-items-center justify-content-center bg-secondary bg-opacity-75"
							style="display: block;">
							<div class="modal-dialog modal-lg modal-dialog-centered">
								<div class="modal-content p-3">
									<div class="modal-body">
										<p class="mb-1">Deseja remover o comentário?</p>
										<input type="hidden" id="IDCOMENT" name="IDCOMENT"  value="<%=ra162Request.getIDCOMENT() %>" />
										<input type="hidden" id="IDGR" name="IDGR" value="<%=ra162Request.getIDGR() %>" />
										<div class="d-flex justify-content-center gap-5 mt-2 align-items-center">
											<div>
												<button class="px-4 py-1" type="button" name="btAceita" value="execute" id="btAceita" >Sim</button>
												<button class="px-4 py-1" type="button" name="btRejeita" id="btRejeita" >Não</button>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						</form>
					</div>
<% } %>										
								<form action="../RA1690" id='form_RA1690'
					method='Post'>
					<input type="hidden" id="input_first_page_RA1690" name="input_first_page_RA1690"  />
					<input type="hidden" id="input_next_page_RA1690" name="input_next_page_RA1690"  />
					</form>
					<ul class="pagination">
						<%
						boolean first_page = false;
						boolean next_page = false;
						if( session.getAttribute("RA169BeginPage") != null) 
						 first_page = (boolean) session.getAttribute("RA169BeginPage");
						if( session.getAttribute("RA169NextPage") != null)  
						 next_page = (boolean) session.getAttribute("RA169NextPage");
						%>
						<% if(first_page) { %>
						<li class="paginate_button page-item previous" id="first_page_RA1690"><a class="page-link"> &#10094; ❘
							</a></li>
						<%} if (next_page){ %>
						<li class="paginate_button page-item next" id="next_page_RA1690"><a class="page-link">&#x276F;</a></li>
						<%} %>
					</ul>
							<jsp:include page="VoltarInicio.jsp" />
							</div>		
								</div>
					</body>
<script src="../js/RA1690_ListaComentarios.js"></script>

				</html>