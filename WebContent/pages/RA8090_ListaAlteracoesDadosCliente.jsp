<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page
	import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.RA809Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA809Occurs"%>

<jsp:include page="Imports.jsp" />  
<jsp:include page="Header.jsp" /> 
<jsp:include page="Loading.jsp" /> 
<jsp:include page="Notification.jsp"/> 
	 
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
 <%
						RA809Response ra809Response = (RA809Response) session.getAttribute("RA809Response");
						

%> 
		<div class="client_info search col-md-12  mb-5">
       		<form action="../RA8090" method='Post'>
				<h3 class="m-3"> Histórico de Alterações de Dados do Cliente </h3>

				<div class="col-md-12 d-flex  justify-content-end ">
					<label>Data Alterações >=</label>
					<input type="date" name="DTALTMIN" class="col-md-1" maxlength="12"
						style="float: initial" min="2018-01-01" value = "<%=ra809Response.getRA809RequestHeader().getDTALTMIN() != null ? ra809Response.getRA809RequestHeader().getDTALTMIN() : "" %>" />
					<label>Data Alterações <=</label>
					<input type="date" name="DTALTMAX" class="col-md-1" maxlength="12"
						style="float: initial" min="2018-01-01" value = "<%=ra809Response.getRA809RequestHeader().getDTALTMAX() != null ? ra809Response.getRA809RequestHeader().getDTALTMAX() : "" %>" />			

							<button type='submit' style="margin-left: 1rem;" class="cli-search  w-auto"  name="btt_execute">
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
							
							<th>Grupo Econômico</th>
							<th>NUIT</th>
							<th>CAE</th>
							<th>Sector</th>
							<th>Segmento ICBS</th>
							<th>Segmento Rating</th>
							<th>Balcão</th>
							<th>Data Ult. Alteração</th>
							<th>Actualização(Batch/Online)</th>
							<th>Ind. Alt. Dados Estat</th>
							<th>Ind. Novo Modelo</th>
							<th>Ind. Novo Cálculo GR</th>				
							<th>Modelo Anterior</th>
							<th>Modelo Novo</th>
							<th>Detalhe GR</th>
						</thead>
						<tbody>
						<% 					

						 if (ra809Response !=null){ 
							for (RA809Occurs occurs : ra809Response.getRA809ListOccurs()) 
							{ 
							out.println("<tr><td>"+occurs.getGRUPOECON()+"</td>");
							out.println("<td>"+occurs.getNUIT()+"</td>");
							out.println("<td>"+occurs.getCAE()+"</td>");
							out.println("<td>"+occurs.getSECTOR()+"</td>");
							out.println("<td>"+occurs.getSEGMICBS()+"</td>");
							out.println("<td>"+occurs.getSEGMRAT()+"</td>");
							out.println("<td>"+occurs.getBALCAO()+"</td>");							
							out.println("<td><a href=\"../"+occurs.getDTULTALT_RD()+"0?FASTPATH=S&DTULTALT="+occurs.getDTULTALT()+"&VERSAO="+occurs.getVERSAO()+" \"> "+occurs.getDTULTALT()+"</a></td>");
							out.println("<td>"+occurs.getINDAMBALT()+"</td>");
							if(occurs.getINDALTDEST().equalsIgnoreCase("S") || occurs.getINDALTDEST().equalsIgnoreCase("sim")){
								out.println("<td><a href=\"../"+occurs.getINDALTDEST_RD()+"0?FASTPATH=S&DTULTALT="+occurs.getDTULTALT()+"&IDDEST="+occurs.getIDDEST()+" \"> Sim</a></td>");
							}
							else{
								out.println("<td>  Não  </td>");
							}
							out.println("<td>"+occurs.getINDALTMOD()+"</td>");	
							out.println("<td>"+occurs.getINDCALCGR()+"</td>");	
							out.println("<td>"+occurs.getMODANT()+"</td>");	
							out.println("<td>"+occurs.getMODACT()+"</td>");	
							
							if(occurs.getINDCALCGR().equalsIgnoreCase("S") || occurs.getINDCALCGR().equalsIgnoreCase("sim")){
								out.println("<td><a href=\"../"+occurs.getIDGR_RD()+"0?FASTPATH=S&DTULTALT="+occurs.getDTULTALT()+"&IDGR="+occurs.getIDGR()+" \"> Sim</a></td></tr>");
							}
							else{
								out.println("<td></td></tr>");
							}

							} } %>
						</tbody>
					</table>
				</div>
			
							<form action="../RA8090" id='form_RA8090'
			method='Post'>
			<input type="hidden" id="input_first_page_RA8090" name="input_first_page_RA8090"  />
			<input type="hidden" id="input_next_page_RA8090" name="input_next_page_RA8090"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA809BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA809BeginPage");
				if( session.getAttribute("RA809NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA809NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA8090"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA8090"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<jsp:include page="VoltarInicio.jsp" />
			</div>
    

  </body>
  
  <script src="../js/RA8090_ListaAlteracoesDadosCliente.js"></script>

