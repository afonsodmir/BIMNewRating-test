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
	RA509Response ra509Response = (RA509Response) session.getAttribute("RA509Response");
	if(ra509Response == null){
	  ra509Response = new RA509Response();
	}
	%>	
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info col-md-12 custom-border-top mt-6">
       		

				<h3 class="m-3 mt-5 mb-5"> Lista de Exercícios Fiscais (Associação de Documentos) </h3>
				
				<div class="col-md-12 d-flex  mt-3 mb-5 ">
			      <form action="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0"
                              method='Get'>
                              <% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " type="submit">Criar Associação de Documentos</button>
                                <% }else
                                  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white" type="submit" disabled>Criar Associação de Documentos</button>
                                  <% } %>
                   </form>				
				</div>

					
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter text-center" id="doc-tablesort">
						<thead >
							<th>Ano/Mês</th>
							<th> Versão Vigente</th>
							<th> Versão em Curso</th>
							<th> Data de Criação</br> (Associação de Documentos)</th>
							<th> Data Última Alteração</br> (Associação de Documentos)</th>
							<th>Estado da Associação de Documentos</th>						
						</thead>
						<tbody>
						
								<%	
						 			if (ra509Response !=null){ 
										int countValOccur = 0;
										for (RA509Occurs occurs : ra509Response.getRA509ListOccurs()) { 

												out.println("<tr>");
												 if(!occurs.getEXERCICIO_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getEXERCICIO_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+" \">"+occurs.getEXERCICIO()+"</a></td>");
												}
												else{
													out.println("<td>"+occurs.getEXERCICIO()+"</td>");
												}

												if(!occurs.getVERSAOVIG_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getVERSAOVIG_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&VERSAO="+occurs.getVERSAOVIG()+" \">"+occurs.getVERSAOVIG()+"</a></td>");
												}
												else{
													out.println("<td></td>");
												}
													if(!occurs.getVERSAOCUR_RD().isEmpty()){
													out.println("<td><a href=\"../"+occurs.getVERSAOCUR_RD()+"0?FASTPATH=S&EXERCICIO="+occurs.getEXERCICIO()+"&VERSAO="+occurs.getVERSAOCUR()+" \">"+occurs.getVERSAOCUR()+"</a></td>");
												}
												else{
													out.println("<td></td>");
												}
												out.println("<td>"+occurs.getDTCRIACAO()+"</td>");
												out.println("<td>"+occurs.getDTULTALT()+"</td>");
												out.println("<td>"+occurs.getDESCESTADO()+"</td>");												
												out.println("</tr>");
											}
									}
						 %>		
											 
						</tbody>
					</table>
				</div>
	       <form action="../RA5090" id='form_RA5090' method='Post'>
			<input type="hidden" id="input_first_page_RA5090" name="input_first_page_RA5090"  />
			<input type="hidden" id="input_next_page_RA5090" name="input_next_page_RA5090"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA509BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA509BeginPage");
				if( session.getAttribute("RA509NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA509NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA5090"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA5090"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>
				<jsp:include page="VoltarInicio.jsp" />			
				
						<script src="../js/RA5090.js"></script>
			</div>
    	</div>
  </body>
  
   
</html>
