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
	RA539Response ra539Response = (RA539Response) session.getAttribute("RA539Response");
	if(ra539Response == null){
	  ra539Response = new RA539Response();
	}
	%>	
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info custom-border-top col-md-12  ">
       		
				<h3 class="m-3">Documentos do Exercício Fiscal</h3>
				

				<div class="col-md-12 d-flex  justify-content-between ">
					<div class="col-md-6 d-flex">
						<label> Exercício Fiscal </label>
						<input type="search" name="CIF_CLIENT" class="col-md-4" maxlength="12"
						style="float: initial" value="<%=ra539Response.getRA539Output().getEXERCICIO() %>" disabled   />
					
						<label> Versão </label>
						<input type="search" name="CIF_CLIENT" class="col-md-2" maxlength="12"
							style="float: initial" value="<%=ra539Response.getRA539Output().getVERSAO() %>" disabled />
					</div>
				
					

					
				</div>
					
				
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
						<thead>
							<th>ID</th>
							<th>User Balcão</th>
							<th>Tipo de Documento</th>
							<th>Obrigatório</th>
							<th>Documento</th>
							<th>Data/Hora</th>
							<th>Estado</th>
							
							


						</thead>
						<tbody>
						
						
															<%	
						 			if (ra539Response !=null){ 
											String exercicio;
											exercicio = ra539Response.getRA539Output().getEXERCICIO().replace("/","");
											exercicio = exercicio + ra539Response.getRA539Output().getVERSAO();
										for (RA539Occurs occurs : ra539Response.getRA539ListOccurs()) { 

												out.println("<tr>");
												out.println("<td>"+occurs.getIDCOMENT()+"</td>");
												out.println("<td>"+occurs.getUSER_BALCAO()+"</td>");
												out.println("<td>"+occurs.getGTIPODOC()+"</td>");
												out.println("<td>"+occurs.getINDOBRIG()+"</td>");
												out.println("<td>");
												if(occurs.getCPROCESSO().isEmpty() || occurs.getCPROCESSO().trim().contentEquals("0000000000")){
													out.println("<a  class='linkDownload' href=\"../LocalFilesDownload?filename="+occurs.getNOME_SERVIDOR()+" \">"+occurs.getNOME_ORIGINAL()+"</a>");	
												} else {
													String afterLastSlash;
													String processo;
													processo = occurs.getCPROCESSO().replaceFirst("^0+(?!$)", "");
													int lastSlashIndex = occurs.getNOME_DIGITA().lastIndexOf('/');
													if (lastSlashIndex != -1) {
														afterLastSlash = occurs.getNOME_DIGITA().substring(lastSlashIndex + 1);
													}
													else{
														afterLastSlash =  occurs.getNOME_DIGITA();
													}
													out.println("<a  class='linkDownload' href=\"../GetDigita?processo="+processo+"&filename="+afterLastSlash+" \">"+occurs.getNOME_ORIGINAL()+"</a>");																					
												}
												out.println("</td>");
												out.println("<td>"+occurs.getHTIMEST()+"</td>");
												out.println("<td>"+occurs.getDESCESTADO()+"</td>");
												out.println("</tr>");											
											}
									}
									 %>
						</tbody>
					</table>

					
				</div>
				       <form action="../RA5390" id='form_RA5390' method='Post'>
			<input type="hidden" id="input_first_page_RA5390" name="input_first_page_RA5390"  />
			<input type="hidden" id="input_next_page_RA5390" name="input_next_page_RA5390"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA539BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA539BeginPage");
				if( session.getAttribute("RA539NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA539NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA5390"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA5390"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<div class="col-md-12 d-flex mt-3  justify-content-start ">
					<form action="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0"
                              method='Get'>
							  			<input type="hidden" name="FASTPATH" value="S" />
							  			<input type="hidden" name="EXERCICIO" value="<%=ra539Response.getRA539Output().getEXERCICIO() %>"  />
										<input type="hidden" name="VERSAO" value="<%=ra539Response.getRA539Output().getVERSAO() %>"  />
                              <% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white  col-md-12" type="submit">Lista Comentários do Exercicio Fiscal</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white  col-md-12" type="submit">Lista Comentários do Exercicio Fiscal</button>
                                  <% } %>
                    </form>				
				</div>
			<jsp:include page="VoltarInicio.jsp" />			
			</div>
			
	</div>		


  </body>
    <script src="../js/RA5390.js"></script>