<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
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
			<jsp:include page="Notification.jsp" />


<%
	RA959Response ra959Response = (RA959Response) session.getAttribute("RA959Response");
	
	RA959RequestHeader ra959RequestHeader = (RA959RequestHeader) session.getAttribute("RA959RequestHeader");
			if(ra959RequestHeader == null){
				ra959RequestHeader = new RA959RequestHeader();

			}
%>

<html>
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info custom-border-top col-md-12  mt-6">
       			<form action="../RA9590" id='form_RA9591' method="Post">
				<h3 class="m-3 "> Auditoria de Interações </h3>
				
				<div class="col-md-12 row mb-2   ">
					<div class=" col-lg-2 col-md-4 d-flex mb-2">	
						<label for="">CIF:</label>
						<input type="text" name="CIF" class="col-md-8 col-lg-7" value="<%=ra959RequestHeader.getCIF() %>"  />
					</div>
					<div class=" col-lg-2 col-md-6 d-flex mb-2">	
						<label for="">XNUC:</label>
						<input type="text" name="XNUC" class="col-md-5 col-lg-7" value="<%=ra959RequestHeader.getXNUC() %>"  />
					</div>	

					<div class=" col-lg-4 col-md-7 d-flex mb-2">	
						<label for="">Grupo de Acções:</label>
						<select class="	col-lg-8 col-md-8" name="SELECT_GRUPOACAO" id="SELECT_GRUPOACAO">

							<% RA189Response ra9591Listbox = (RA189Response) session.getAttribute("RA9591Listbox");
								if (ra9591Listbox !=null){ 
									for (RA189Occurs occurs : ra9591Listbox.getRA189ListOccurs()) 
									{ 
																
										if(ra959RequestHeader.getGrupoAccoes().trim().contentEquals(occurs.getCAMPO().trim())){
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

					<div class=" col-lg-4 col-md-7 d-flex">	
						<label for="">Tipo de Acção:</label>
						<select class="col-lg-9 col-md-8" name="SELECT_TACAO" >
							<% RA189Response ra9592Listbox = (RA189Response) session.getAttribute("RA9592Listbox");
								if (ra9592Listbox !=null){ 
									for (RA189Occurs occurs : ra9592Listbox.getRA189ListOccurs()) 
									{ 						
										if(ra959RequestHeader.getTipoAccoes().trim().contentEquals(occurs.getCAMPO().trim())){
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
				<div class="col-md-12 row   ">
					<div class=" col-lg-4 col-md-6 d-flex  mb-2	">	
						<label for="">Data Interação >=</label>
						<input type="date" class="col-md-6 col-lg-7"  name="DTACCAOMIN" value="<%=ra959RequestHeader.getDTACCAOMIN()%>"  />

					</div>
					<div class=" col-lg-4 col-md-6 d-flex  mb-2	">	
						<label for="">Data Interação <=</label>
						<input type="date" class="col-md-6 col-lg-7" name="DTACCAOMAX" value="<%=ra959RequestHeader.getDTACCAOMAX() %>"  />
						<button type='submit' class="cli-search"  name="btt_execute"
							value="bt_Pesquisar">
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
					<div class=" col-lg-2 col-md-4 d-flex">			
					</div>
				</div>
				<input type="hidden" id="C2COD" name="C2COD"  />
				</form>
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
						<thead>
							<th>CIF</th>							
							<th>Exercício Fiscal</th>						
							<th>Versao </br> RVA</th>						
							<th>Versao </br> DF</th>
							<th>ID Grau</br> Risco</th>
							<th>Data/Hora</th>
							<th>Utilizador</th>
							<th>Acção</th>
						</thead>
						<tbody>
							<%

								if(ra959Response != null){
									for(RA959Occurs occurs : ra959Response.getRA959ListOccurs()){
										out.println("<tr>");
										out.println("<td>"+ occurs.getCIF() + "</td>");
										out.println("<td>"+ occurs.getEXERCICIO() + "</td>");
										out.println("<td>"+ occurs.getVERSAORVA() + "</td>");
										out.println("<td>"+ occurs.getVERSAODF() + "</td>");										
										out.println("<td>"+ occurs.getIDGR() + "</td>");
										if(!occurs.getDTHORA_RD().isEmpty()){
											out.println("<td><a href=\"../"+occurs.getDTHORA_RD()+"0?FASTPATH=S&CIF="+occurs.getCIF()+"&CHAVEELECT="+occurs.getCHAVEELECT()+"&IDAUDIT="+occurs.getIDAUDIT()+"&EXERCICIO="+occurs.getEXERCICIO()+"&IDGR="+occurs.getIDGR()+"&VERSAODF="+occurs.getVERSAODF()+"&VERSAORVA="+occurs.getVERSAORVA()+"&XNUC="+occurs.getXNUC()+" \"  >"+occurs.getDTHORA()+"</a></td>");
										}
										else{
											out.println("<td>"+occurs.getDTHORA()+"</td>");
										}
										out.println("<td>"+ occurs.getXNUC() + "</td>");
										out.println("<td>"+ occurs.getACCAO() + "</td>");
										out.println("</tr>");
											}
										}

							%>
						</tbody>
					</table>
				</div>
				       <form action="../RA9590" id='form_RA9590' method='Post'>
			<input type="hidden" id="input_first_page_RA9590" name="input_first_page_RA9590"  />
			<input type="hidden" id="input_next_page_RA9590" name="input_next_page_RA9590"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA959BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA959BeginPage");
				if( session.getAttribute("RA959NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA959NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA9590"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA9590"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
			
						<jsp:include page="VoltarInicio.jsp" />
			</div>
		</div>	
				<script src="../js/RA9590.js"></script>
  </body>
  
   
</html>
