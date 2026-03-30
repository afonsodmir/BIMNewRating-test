<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	<jsp:include page="Imports.jsp" />
	<jsp:include page="Header.jsp" />
	<jsp:include page="Loading.jsp" />
	<jsp:include page="Notification.jsp" />

	<%
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA529Response ra529Response = (RA529Response) session.getAttribute("RA529Response");
	if(ra529Response == null){
	  ra529Response = new RA529Response();
	}
	%>	
  <html>
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11 pt-5">
   
		<div class="client_info table-client-data custom-border-top col-md-12">
       		<div class="d-flex flex-column">       		
				<h3 class="m-3">Documentos do Exercício Fiscal</h3>
				

				<div class="col-md-12 d-flex  justify-content-between ">
					<div class="col-md-6 d-flex">
						<label> Exercício Fiscal </label>
						<input type="search" name="CIF_CLIENT" class="col-md-4" maxlength="12"
						style="float: initial" value="<%=ra529Response.getRA529Output().getEXERCICIO() %>" disabled   />
					
						<label> Versão </label>
						<input type="search" name="CIF_CLIENT" class="col-md-2" maxlength="12"
							style="float: initial" value="<%=ra529Response.getRA529Output().getVERSAO() %>" disabled />
					</div>
					<div> 
					
								      <form action="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0"
                              method='Get'>
							  			<input type="hidden" name="FASTPATH" value="S" />
							  			<input type="hidden" name="EXERCICIO" value="<%=ra529Response.getRA529Output().getEXERCICIO() %>"  />
										<input type="hidden" name="VERSAO" value="<%=ra529Response.getRA529Output().getVERSAO() %>"  />
                              <% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white  col-md-12" type="submit">Solicitar Validação ROFF</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white  col-md-12" type="submit" disabled>Solicitar Validação ROFF</button>
                                  <% } %>
                    </form >
					</div>
					
				<form  action="../RA5510" id="form_RA5510" enctype="multipart/form-data" method="Post">
					<input type="hidden" name="NOME" id="NOME" />
					<input type="hidden" name="EXERCICIO" value="<%=ra529Response.getRA529Output().getEXERCICIO() %>"  />
					<input type="hidden" name="VERSAO" value="<%=ra529Response.getRA529Output().getVERSAO() %>"  />					
					<input type="file" 	 name="fileInput" id="fileInput" style="display:none"/> 
					<input type="hidden" name="ROW" id="rowTB" /> 
			    </form>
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
							<th>Upload</th>
							<th>Adicionar</th>
							<th>Eliminar</th>
							<th>Estado</th>
						</thead>
						<tbody>
															<%	
						 			if (ra529Response !=null){ 
										for (RA529Occurs occurs : ra529Response.getRA529ListOccurs()) { 

												out.println("<tr onclick='getRow(this)'>");
												out.println("<td>"+occurs.getIDCOMENT()+"</td>");
												out.println("<td>"+occurs.getUSER_BALCAO()+"</td>");
												out.println("<td>"+occurs.getGTIPODOC()+"</td>");
												out.println("<td>"+occurs.getINDOBRIG()+"</td>");
												out.println("<td>");
												if(occurs.getCPROCESSO().isEmpty()){
													out.println("<a  class='linkDownload' href=\"../GetDigita?processo="+occurs.getCPROCESSO()+"&filename="+occurs.getNOME_DIGITA()+" \">"+occurs.getNOME_ORIGINAL()+"</a>");
												} else {
													out.println("<a  class='linkDownload' href=\"../LocalFilesDownload?filename="+occurs.getNOME_SERVIDOR()+" \">"+occurs.getNOME_ORIGINAL()+"</a>");													
												}
												out.println("</td>");
												out.println("<td>"+occurs.getHTIMEST()+"</td>");
												if(occurs.getIBOTUPLOAD().equalsIgnoreCase("S")){
												out.println("<td onclick='getUpload()'>");
												out.println("<button class='btn btn-white btn-table upload' id='btUpload' alt='Upload'>");
												out.println("<svg xmlns='http://www.w3.org/2000/svg' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'>");
												out.println("<path id='bttSVG' d='M440-320v-326L336-542l-56-58 200-200 200 200-56 58-104-104v326h-80ZM240-160q-33 0-56.5-23.5T160-240v-120h80v120h480v-120h80v120q0 33-23.5 56.5T720-160H240Z' />");
												out.println("</svg>");
												out.println("</td>");	
												}
												else{
													out.println("<td></td>");
												}
												out.println("<td>");
												if(occurs.getIBOTADICIONAR().equalsIgnoreCase("S")){
												out.println("<a href=\"../"+occurs.getIBOTADICIONAR_RD()+"0?FASTPATH=S&IDCOMENT="+occurs.getIDCOMENT()+"&EXERCICIO="+ra529Response.getRA529Output().getEXERCICIO()+"&IDTIPODOC="+occurs.getIDTIPODOC()+"&VERSAO="+ra529Response.getRA529Output().getVERSAO()+"\"  class='btn btn-white btn-table validar' ><svg xmlns='http://www.w3.org/2000/svg' onclick='showLoading()' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'><path  d='m424-296 282-282-56-56-226 226-114-114-56 56 170 170Zm56 216q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q134 0 227-93t93-227q0-134-93-227t-227-93q-134 0-227 93t-93 227q0 134 93 227t227 93Zm0-320Z'/></svg></a>");
												}
												out.println("</td>");
												out.println("<td>");
												if(occurs.getIBOTELIMINAR().equalsIgnoreCase("S")){
												out.println("<a href=\"../"+occurs.getIBOTELIMINAR_RD()+"0?FASTPATH=S&IDCOMENT="+occurs.getIDCOMENT()+"&EXERCICIO="+ra529Response.getRA529Output().getEXERCICIO()+"&IDTIPODOC="+occurs.getIDTIPODOC()+"&VERSAO="+ra529Response.getRA529Output().getVERSAO()+"\" class='btn btn-white btn-table rejeitar' ><svg xmlns='http://www.w3.org/2000/svg' onclick='showLoading()' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'><path d='M480-80q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q54 0 104-17.5t92-50.5L228-676q-33 42-50.5 92T160-480q0 134 93 227t227 93Zm252-124q33-42 50.5-92T800-480q0-134-93-227t-227-93q-54 0-104 17.5T284-732l448 448Z'/></svg></a>");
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
				       <form action="../RA5290" id='form_RA5290' method='Post'>
			<input type="hidden" id="input_first_page_RA5290" name="input_first_page_RA5290"  />
			<input type="hidden" id="input_next_page_RA5290" name="input_next_page_RA5290"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA529BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA529BeginPage");
				if( session.getAttribute("RA529NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA529NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA5290"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA5290"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<div class="col-md-12 d-flex mt-3  justify-content-start ">
					<form action="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0"
                              method='Get'>
							  			<input type="hidden" name="FASTPATH" value="S" />
							  			<input type="hidden" name="EXERCICIO" value="<%=ra529Response.getRA529Output().getEXERCICIO() %>"  />
										<input type="hidden" name="VERSAO" value="<%=ra529Response.getRA529Output().getVERSAO() %>"  />
                              <% if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white  col-md-12" type="submit">Lista Comentários do Exercicio Fiscal</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white  col-md-12" type="submit">Lista Comentários do Exercicio Fiscal</button>
                                  <% } %>
                    </form>				
				</div>
				<jsp:include page="VoltarInicio.jsp" />
			</div>
	</div>		
				<script src="../js/RA5290_DocumentosExercicioFiscal.js"></script>
  </body>
  </html>