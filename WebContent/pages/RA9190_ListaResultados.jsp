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


<html>
	<%
	RA919Response ra919Response = (RA919Response) session.getAttribute("RA919Response");
	if(ra919Response == null){
	  	ra919Response = new RA919Response();
	}
%>
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info custom-border-top col-md-12  mt-6">
       		
				<h3 class="m-3 mt-5 mb-5">Lista de Resultados </h3>
				     <form action="../RA9190" id='form_RA1600' enctype="multipart/form-data" method="Post">
				<div class="col-md-12 row mt-3" >
					<div class="col-lg-6 col-md-8  justify-content-start ">
						<label>Mapa:</label>
						<input type="hidden" id="IDMAPA" name="IDMAPA" value="<%=ra919Response.getRA919RequestHeader() != null  ? ra919Response.getRA919RequestHeader().getIDMAPA()   : ""  %>" />
						<input type="text" name="DESCMAPA" class="" maxlength="200"
									style="float: initial"  value="<%=ra919Response.getRA919RequestHeader() != null  ? ra919Response.getRA919RequestHeader().getDESCMAPA()   : ""  %>" />
					</div>
					<div class="col-lg-6 col-md-12 d-flex   ">
						<label>Data Inicio >=</label>
						<input type="date" name="DTINICIO" class="col-md-4 col-lg-4" maxlength="12"
							style="float: initial" value="<%=ra919Response.getRA919RequestHeader() != null  ? ra919Response.getRA919RequestHeader().getDTINICIO()   : ""  %>"  />

						<label>Data Fim <=</label>
						<input type="date" name="DTFIM" class="col-md-4 col-lg-4" maxlength="12"
							style="float: initial"   value="<%=ra919Response.getRA919RequestHeader() != null  ? ra919Response.getRA919RequestHeader().getDTFIM()   : ""  %>" />

						<button type='submit'  class="cli-search  w-auto"  name="btt_execute"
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
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter text-center" id="doc-tablesort">
						<thead >
							<th>User</th>
							<th> Data do Pedido</th>
							<th> Estado do Pedido</th>
							<th> Nome / CIF</th>
							<th> Modelo de Rating</th>
							<th> A partir de</th>						
							<th> XNUC</th>
							<th> Grupo de Accões</th>
							<th> Link do Documento</th>						
							
						</thead>
						<tbody>
							<%

								if(ra919Response != null){
									for(RA919Occurs occurs : ra919Response.getRA919ListOccurs()){
										out.println("<tr>");
										out.println("<td>"+ occurs.getCUSERID() + "</td>");
										out.println("<td>"+ occurs.getDPEDIDO() + "</td>");
										out.println("<td>"+ occurs.getESTADO() + "</td>");
										out.println("<td>"+ occurs.getCIFNOME() + "</td>");										
										out.println("<td>"+ occurs.getMODELO() + "</td>");
										out.println("<td>"+ occurs.getDTINIPESQ() + "</td>");
										out.println("<td>"+ occurs.getXNUC() + "</td>");
										out.println("<td>"+ occurs.getGRPACCOES() + "</td>");
										if(occurs.getGLINK().isEmpty()){
												out.println("<td></td>");
										}
										else{		
											out.println("<td><a href=\"../GetMapa?processo="+occurs.getIDPEDIDO()+"&filename="+occurs.getGLINK()+"\"  >"+occurs.getGLINK()+"</a></td>");																											
											
										}
										out.println("</tr>");
											}
										}

							%>						

							

						</tbody>
					</table>
					 <% if(session.getAttribute("DownloadFile") != null){ %>
							<input type="hidden" id="downloadFile" name="downloadFile"  />
					<%	}%>
				</div>
						</form>

						<form action="../RA9190" id='form_RA9190'
			method='Post'>
			<input type="hidden" id="input_first_page_RA9190" name="input_first_page_RA9190"  />
			<input type="hidden" id="input_next_page_RA9190" name="input_next_page_RA9190"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA919BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA919BeginPage");
				if( session.getAttribute("RA919NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA919NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA9190"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA9190"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>			
				
				<jsp:include page="VoltarInicio.jsp" />		
			</div>
    	</div>

  </body>
  
     <script src="../js/RA9190.js">

	 </script>
</html>
