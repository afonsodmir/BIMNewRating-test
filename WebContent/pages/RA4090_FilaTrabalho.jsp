<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 
	 <jsp:include page="Notification.jsp"/>
    <div class="main col-sm-11">
   	<%
	String valorCombo = "";
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA409Response ra409Response = (RA409Response) session.getAttribute("RA409Response");
	if(ra409Response == null){
	  ra409Response = new RA409Response();
	}
RA409RequestHeader ra409Request = (RA409RequestHeader) session.getAttribute("RA409RequestHeader");
	if(ra409Request == null){
	  ra409Request = new RA409RequestHeader();
	}
	%>	
		<div class="client_info custom-border-top col-md-12  mt-6">
       							<form action="../RA4090" id='form_RA4090'
						method='Post'>
				<h3 class="m-3"> Fila de Trabalho (Workflow de Aprovações) </h3>
				<div class="col-md-12 d-flex  justify-content-end ">
					<label for="">CIF:</label>
					<input type="text" name="CLI-CIF" class="col-md-2" value="<%= ra409Request != null  ?  ra409Request.getCIF() : "" %>" />
					
					<label>Estado:</label>
									<select name="TIPOACTIVID" class="col-md-3 " maxlength="12"
										style="float: initial" >

							<% RA189Response ra409Listbox = (RA189Response) session.getAttribute("RA409Listbox");
								if (ra409Listbox !=null){ 
									for (RA189Occurs occurs : ra409Listbox.getRA189ListOccurs()) 
									{ 
																
										if(ra409Request != null && ra409Request.getTIPOACTIVID().trim().contentEquals(occurs.getCAMPO().trim())){
											out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
											valorCombo = occurs.getCAMPO();
										}
										else{
											out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
										}
									}
								}
								out.println("</select>");
							%>	
										
									</select>

									<button type='submit' style="margin-left: 1rem;" class="cli-search  w-auto"  name="btt_execute"
								value="listClients">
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
				</form>
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
						<thead>
							<th>IDGR</th>
							<th>Nome</th>
							<th>CIF</th>
							<th>Actividade</th>
							<th>Data Inicio</br> Actividade</th>
							<th>Data Fim</br> Actividade</th>
							<th>Analista </br> Assignado</th>
							<th>Estado</th>							
						</thead>
						<tbody>
							<%
									if(ra409Response != null){
										int count = 0;
										for(RA409Occurs occurs : ra409Response.getRA409ListOccurs()){
											out.println("<tr>");
												String IDGR =  (occurs.getIDGR().isEmpty() ? "SEMDADOS" : occurs.getIDGR());
												String SEQ =  (occurs.getSEQ().isEmpty() ? "SEMDADOS" : occurs.getSEQ());
												String CIF =  (occurs.getCIF().isEmpty() ? "SEMDADOS" : occurs.getCIF());
												String NOME =  (occurs.getNOME().isEmpty() ? "SEMDADOS" : occurs.getNOME());
												String ACTIVIDADE =  (occurs.getACTIVIDADE().isEmpty() ? "SEMDADOS" : occurs.getACTIVIDADE());
												String DTINICIO =  (occurs.getDTINICIO().isEmpty() ? "SEMDADOS" : occurs.getDTINICIO());
												String DTFIM =  (occurs.getDTFIM().isEmpty() ? "SEMDADOS" : occurs.getDTFIM());
												String XNUCASSIG =  (occurs.getXNUCASSIG().isEmpty() ? "SEMDADOS" : occurs.getXNUCASSIG());
												String ESTADO =  (occurs.getESTADO().isEmpty() ? "SEMDADOS" : occurs.getESTADO());
												String IDCOMENT =  (occurs.getIDCOMENT().isEmpty() ? "SEMDADOS" : occurs.getIDCOMENT());
												String SEGMENTO =  (occurs.getSEGMENTO().isEmpty() ? "SEMDADOS" : occurs.getSEGMENTO());
												String CAE =  (occurs.getCAE().isEmpty() ? "SEMDADOS" : occurs.getCAE());
												String SECTOR =  (occurs.getSECTOR().isEmpty() ? "SEMDADOS" : occurs.getSECTOR());
												String GRREVISTO =  (occurs.getGRREVISTO().isEmpty() ? "SEMDADOS" : occurs.getGRREVISTO());
												String DESCPOPUP =  (occurs.getDESCPOPUP().isEmpty() ? "SEMDADOS" : occurs.getDESCPOPUP());
												String DESCBOTAO1 =  (occurs.getDESCBOTAO1().isEmpty() ? "SEMDADOS" : occurs.getDESCBOTAO1());
												String BOTAO1_RD =  (occurs.getBOTAO1_RD().isEmpty() ? "SEMDADOS" : occurs.getBOTAO1_RD());
												String DESCBOTAO2 =  (occurs.getDESCBOTAO2().isEmpty() ? "SEMDADOS" : occurs.getDESCBOTAO2());
												String BOTAO2_RD =  (occurs.getBOTAO2_RD().isEmpty() ? "SEMDADOS" : occurs.getBOTAO2_RD());
												String DESCBOTAO3 =  (occurs.getDESCBOTAO3().isEmpty() ? "SEMDADOS" : occurs.getDESCBOTAO3());
												String BOTAO3_RD =  (occurs.getBOTAO3_RD().isEmpty() ? "SEMDADOS" : occurs.getBOTAO3_RD());											
												out.println("<td>"+occurs.getIDGR()+"</td>");
												out.println("<td>"+occurs.getNOME()+"</td>");
												out.println("<td>"+occurs.getCIF()+"</td>");
												out.println("<td><a  class='linkDownload' href='#"+count+" '  onclick=\" return  buildMenu('"+IDGR+"','"+SEQ+"','"+CIF+"','"+NOME+"','"+ACTIVIDADE+"','"+DTINICIO+"','"+DTFIM+"','"+XNUCASSIG+"','"+ESTADO+"','"+IDCOMENT+"','"+SEGMENTO+"','"+CAE+"','"+SECTOR+"','"+GRREVISTO+"','"+DESCPOPUP+"','"+DESCBOTAO1+"','"+BOTAO1_RD+"','"+DESCBOTAO2+"','"+BOTAO2_RD+"','"+DESCBOTAO3+"','"+BOTAO3_RD+"'); \"  >"+occurs.getACTIVIDADE()+"</a></td>");											
												out.println("<td>"+occurs.getDTINICIO()+"</td>");
												out.println("<td>"+occurs.getDTFIM()+"</td>");
												out.println("<td>"+occurs.getXNUCASSIG()+"</td>");
												out.println("<td>"+occurs.getESTADO()+"</td>");												
											out.println("</tr>");
											count++;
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
							<form class="formIdCliente" method="Get">
							<input type="hidden" name="FASTPATH" value = "S" />
							<input type="hidden" name="IDGR" id="IDGR"  	 />
							<input type="hidden" name="SEQ"  id="SEQ"   	 />
							<input type="hidden" name="CLI-CIF"  id="CIF"   	 />
							<input type="hidden" name="CLI-NOME" id="NOME"  	 />
							<input type="hidden" name="IDCOMENT" id="IDCOMENT" />
							<input type="hidden" name="SEGMENTO" id="SEGMENTO" />
							<input type="hidden" name="CAE" id="CAE"  />
							<input type="hidden" name="SECTOR" id="SECTOR"  />
							<input type="hidden" name="GRREVISTO" id="GRREVISTO"  />
							<input type="hidden" name="ORIGEM" value = "Especial"  />
							<input type="hidden" name="ESTADO" id="ESTADO"   />
							<input type="hidden" name="XNUCASSIG" id="XNUCASSIG"   />
							<input type="hidden" name="DTINICIO" id="DTINICIO"   />
							<input type="hidden" name="DTFIM" id="DTFIM"   />
							<input type="hidden" name="ACTIVIDADE" id="ACTIVIDADE"   />
							
							<div class="modal-dialog modal-lg modal-dialog-centered">
								<div class="modal-content p-3">
								<span onclick="closeTrabalho()" style="cursor: pointer;text-align:right;display:block;padding:10px;">X</span>
									<div class="modal-body">
									<p class="mb-1" id="DESCPOPUP"></p>
										<div class="d-flex justify-content-center gap-5 mt-2 align-items-center">
											<p class="m-0"></p>
											<div>
												<button class="px-4 py-1" type="submit" name="DESCBOTAO1"  id="DESCBOTAO1" ></button>
												<button class="px-4 py-1" type="submit" name="DESCBOTAO2"  id="DESCBOTAO2" ></button>
												<button class="px-4 py-1" type="submit" name="DESCBOTAO3"  id="DESCBOTAO3" ></button>
											</div>
										</div>
									</div>
								</div>
							</div>
							</form>
						</div>
					</div>
							       <form action="../RA4090" id='form_RA4091' method='Post'>
			<input type="hidden" id="input_first_page_RA4090" name="input_first_page_RA4090"  />
			<input type="hidden" id="input_next_page_RA4090" name="input_next_page_RA4090"  />
			<input type="hidden" id="input_combo" name="input_combo" value="<%= valorCombo %>" />
			</form>		
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA409BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA409BeginPage");
				if( session.getAttribute("RA409NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA409NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA4090"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA4090"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
			<jsp:include page="VoltarInicio.jsp" />	
			</div>
    </div>
	<script src="../js/RA4090.js"></script>
  </body>
