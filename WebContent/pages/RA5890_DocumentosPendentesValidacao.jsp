<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap, com.via.app.arq.Sessao"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	<jsp:include page="Imports.jsp" />
	<jsp:include page="Header.jsp" />
	<jsp:include page="Loading.jsp" />
<html>
	 <jsp:include page="Notification.jsp"/> 	 
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 
	<%
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA589Response ra589Response = (RA589Response) session.getAttribute("RA589Response");
	if(ra589Response == null){
	  ra589Response = new RA589Response();
	}
	%>	
    <div class="main col-sm-11">
   
		<div class="client_info custom-border-top mt-5 col-md-12 ">
				<div class="d-flex flex-column">
				<h3 class="m-3">Documentos Pendentes de Validação pelo ROFF</h3>
				

					<div class="d-flex flex-row ">
					<div class="">
					<label>Ano do Exercício Fiscal (Ano/Mês) </label>
					<input type="search" name="EXERCICIO" class="col-md-4" 
						style="float: initial"  value="<%=ra589Response.getRA589Output().getEXERCICIO() %>" disabled   />
					</div>
					<div class="">
					<label>Versão</label>
					<input type="search" name="VERSAO" class="col-md-4" 
						style="float: initial"  value="<%=ra589Response.getRA589Output().getVERSAO() %>" disabled  />
					</div>
					<div class="">
							<%  	
							RA584Response ra584Response=(RA584Response) session.getAttribute("RA584Response");   
							if(ra584Response == null){
							  ra584Response = new RA584Response();
							}

							%>
							<form action="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0"
                              method='Post' id="tClientForm">
							<input type="hidden" name="EXERCICIO" value="<%=ra589Response.getRA589Output().getEXERCICIO() %>"  />
							<input type="hidden" name="VERSAO" value="<%=ra589Response.getRA589Output().getVERSAO() %>"  />
                              <% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
							 <input type="radio" id="clienttriad" name="tipoCli" value="1"  <%  if(ra584Response.getRA584Output() != null && ra584Response.getRA584Output().getCARACTCLI().contains("01")){ %> checked <%} %> >
							  <label for="clienttriad">Cliente Triad</label>
							  <input type="radio" id="rating" name="tipoCli" value="0" <%  if(ra584Response.getRA584Output() != null && ra584Response.getRA584Output().getCARACTCLI().contains("00")){ %> checked <%} %> >
							  <label for="rating">Cliente Rating</label>					
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
							  <input type="radio" id="clienttriad" name="tipoCli" value="1" <%  if(ra584Response.getRA584Output() != null && ra584Response.getRA584Output().getCARACTCLI().contains("01")){ %> checked <%} %> disabled>
							  <label for="clienttriad">Cliente Triad</label>
							  <input type="radio" id="clienttriad" name="tipoCli" value="0" <%  if(ra584Response.getRA584Output() != null && ra584Response.getRA584Output().getCARACTCLI().contains("00")){ %> checked <%} %> disabled>
							  <label >Cliente Rating</label>
                                                        <% } %>
                            </form>  
					</div>
					<div class="">
							<form action="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0"
                              method='Get'>
										<input type="hidden" name="FASTPATH" value="S" />
							  			<input type="hidden" name="EXERCICIO" value="<%=ra589Response.getRA589Output().getEXERCICIO() %>"  />
										<input type="hidden" name="VERSAO" value="<%=ra589Response.getRA589Output().getVERSAO() %>"  />
                              <% if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " type="submit">Devolução ao Balcão</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit">Devolução ao Balcão</button>
                                  <% } %>
                            </form>
					</div>
					

					
				</div>
				</div>
					
				
				<div class="col-md-12 mt-5 mb-5 overflow-table-list">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
						<thead>
							<th>ID</th>
							<th>User Balcão</th>
							<th>Tipo de Documento</th>
							<th>Obrigatório</th>
							<th>Documento</th>
							<th>Data/Hora</th>
							<th>Validar</th>
							<th>Rejeitar</th>
							<th>Estado</th>
							
							


						</thead>
						<tbody>
						
						
															<%	
						 			if (ra589Response !=null){ 
										for (RA589Occurs occurs : ra589Response.getRA589ListOccurs()) { 

												out.println("<tr>");
												out.println("<td>"+occurs.getIDCOMENT()+"</td>");
												out.println("<td>"+occurs.getUSER_BALCAO()+"</td>");
												out.println("<td>"+occurs.getGTIPODOC()+"</td>");
												out.println("<td>"+occurs.getINDOBRIG()+"</td>");
												out.println("<td>");
												String processo = occurs.getCPROCESSO().replaceFirst("^0+(?!$)", "");
												if(!occurs.getCPROCESSO().isEmpty() && !occurs.getCPROCESSO().equalsIgnoreCase("0000000000")){
													String afterLastSlash;
													int lastSlashIndex = occurs.getNOME_DIGITA().lastIndexOf('/');
													if (lastSlashIndex != -1) {
														afterLastSlash = occurs.getNOME_DIGITA().substring(lastSlashIndex + 1);
													}
													else{
														afterLastSlash =  occurs.getNOME_DIGITA();
													}
													out.println("<a target='_blank'  class='linkDownload' href=\"../GetDigita?processo="+processo+"&filename="+Sessao.encodeValue(afterLastSlash)+" \">"+occurs.getNOME_ORIGINAL()+"</a>");
												} else {
													out.println("<a target='_blank' class='linkDownload' href=\"../LocalFilesDownload?filename="+Sessao.encodeValue(occurs.getNOME_SERVIDOR())+" \">"+occurs.getNOME_ORIGINAL()+"</a>");													
												}
												out.println("</td>");
												out.println("<td>"+occurs.getHTIMEST()+"</td>");
												out.println("<td>");
												if(occurs.getIBOTAPROV().equalsIgnoreCase("S")){
													out.println("<a onclick='showLoading()' href=\"../RA0011?FASTPATH=S&IDCOMENT="+occurs.getIDCOMENT()+"&EXERCICIO="+ra589Response.getRA589Output().getEXERCICIO()+"&sGFICHEIRO="+Sessao.encodeValue(occurs.getNOME_SERVIDOR())+"&VERSAO="+ra589Response.getRA589Output().getVERSAO()+"\"  class='btn btn-white btn-table validar' ><svg xmlns='http://www.w3.org/2000/svg' onclick='showLoading()' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'><path d='m424-296 282-282-56-56-226 226-114-114-56 56 170 170Zm56 216q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q134 0 227-93t93-227q0-134-93-227t-227-93q-134 0-227 93t-93 227q0 134 93 227t227 93Zm0-320Z'/></svg></a>");
													
												}
												out.println("</td>");
												out.println("<td>");
												if(occurs.getIBOTREJECT().equalsIgnoreCase("S")){
													out.println("<a onclick='showLoading()' class='btn btn-white btn-table rejeitar' href=\"../"+occurs.getIBOTREJECT_RD()+"0?FASTPATH=S&IDCOMENT="+occurs.getIDCOMENT()+"&CPROCESSO="+occurs.getCPROCESSO()+"&EXERCICIO="+ra589Response.getRA589Output().getEXERCICIO()+"&VERSAO="+ra589Response.getRA589Output().getVERSAO()+"  \"><svg xmlns='http://www.w3.org/2000/svg'  height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'><path d='M480-80q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q54 0 104-17.5t92-50.5L228-676q-33 42-50.5 92T160-480q0 134 93 227t227 93Zm252-124q33-42 50.5-92T800-480q0-134-93-227t-227-93q-54 0-104 17.5T284-732l448 448Z'/></svg></a>");
												}
												out.println("</td>");

												out.println("<td>"+occurs.getDESCESTADO()+"</td>");
												out.println("</tr>");											
											}
									}
									 %>
						</tbody>
					</table>

					


				</div>
																			<!-- Modal -->
					<div id="popup_alerta" style="display: none;">
						<div class="modal fade show d-flex align-items-center justify-content-center bg-secondary bg-opacity-75"
							style="display: block;">
							<div class="modal-dialog modal-lg modal-dialog-centered">
								<div class="modal-content p-3">
								<span onclick="close()" style="cursor: pointer;text-align:right;display:block;padding:10px;">X</span>
									<div class="modal-body">
									<p class="mb-1" id="DESCPOPUP">Deseja efetuar operação?</p>
										<div class="d-flex justify-content-center gap-5 mt-2 align-items-center">
											<p class="m-0"></p>
											<div>
												<button class="px-4 py-1" type="button" name="btt1"  id="btt1" >Sim</button>
												<button class="px-4 py-1" type="button" name="btt2"  id="btt2" >Não</button>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				
				<div class="col-md-12 d-flex mt-3  justify-content-start ">
                            <form action="../<%=ra109Response.getRA109ListOccurs().get(4).getCREDIRECT() %>0"
                              method='Get'>
										<input type="hidden" name="FASTPATH" value="S" />
							  			<input type="hidden" name="EXERCICIO" value="<%=ra589Response.getRA589Output().getEXERCICIO() %>"  />
										<input type="hidden" name="VERSAO" value="<%=ra589Response.getRA589Output().getVERSAO() %>"  />
                              <% if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
												<button class="btn btn-white w-auto " type="submit" >Lista de Comentários do Exercicio Fiscal</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
													<button class="btn btn-white w-auto " type="submit" >Lista de Comentários do Exercicio Fiscal</button>
                                  <% } %>
                            </form>				
				</div>
       <form action="../RA5890" id='form_RA5890' method='Post'>
			<input type="hidden" id="input_first_page_RA5890" name="input_first_page_RA5890"  />
			<input type="hidden" id="input_next_page_RA5890" name="input_next_page_RA5890"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA589BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA589BeginPage");
				if( session.getAttribute("RA589NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA589NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA5890"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA5890"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
			
				<jsp:include page="VoltarInicio.jsp" />				
			</div>
	</div>		
				</body>
  
  <script src="../js/RA5890_DocumentosPendentesValidacao.js"></script>
  
   
</html>
