<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	<jsp:include page="Imports.jsp" />
	<jsp:include page="Header.jsp" />
	<jsp:include page="Loading.jsp" />
	<jsp:include page="Notification.jsp" />
	<%
	RA569Response ra569Response = (RA569Response) session.getAttribute("RA569Response");
	if(ra569Response == null){
	  ra569Response = new RA569Response();
	}
	%>		
	
					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12 mt-6 mb-5">

								<h3 class="m-3"> Lista de Comentários (Documentos do Exercício Fiscal)</h3>

				<div class="col-md-12 d-flex  justify-content-between ">
					<div>
					<label>Ano do Exercício Fiscal (Ano/Mês) </label>
					<input type="search" name="EXERCICIO" class="col-md-4" 
						style="float: initial"  value="<%=ra569Response.getRA569Output().getEXERCICIO() %>" disabled  />
					</div>
					<div>
					<label>Versão</label>
					<input type="search" name="VERSAO" class="col-md-4" 
						style="float: initial"  value="<%=ra569Response.getRA569Output().getVERSAO() %>" disabled  />
					</div>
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
											</thead>
											<tbody>
																							<%	
						 			if (ra569Response !=null){ 
										for (RA569Occurs occurs : ra569Response.getRA569ListOccurs()) { 
												out.println("<tr>");
												out.println("<td>"+occurs.getXNUC()+"</td>");
												out.println("<td>"+occurs.getORIGCOMENT()+"</td>");
												out.println("<td>"+occurs.getCOMENTARIO()+"</td>");
												out.println("<td>"+occurs.getINDANEXO()+"</td>");
												out.println("<td>"+occurs.getDATAHORA()+"</td>");
												out.println("<td>");
												out.println("<a href=\"../"+occurs.getCOMCOMP_RD()+"0?FASTPATH=S&IDCOMENT="+occurs.getIDCOMENT()+"&VERSAO="+ra569Response.getRA569Output().getVERSAO()+"&XNUC="+occurs.getXNUC()+"&ORIGCOMENT="+occurs.getORIGCOMENT()+"&DATAHORA="+occurs.getDATAHORA()+"&EXERCICIO="+ra569Response.getRA569Output().getEXERCICIO()+" \"  class='btn btn-white btn-table validar' ><svg xmlns='http://www.w3.org/2000/svg' height='24px' viewBox='0 -960 960 960' width='24px' fill='#000000'><path d='M480-320q75 0 127.5-52.5T660-500q0-75-52.5-127.5T480-680q-75 0-127.5 52.5T300-500q0 75 52.5 127.5T480-320Zm0-72q-45 0-76.5-31.5T372-500q0-45 31.5-76.5T480-608q45 0 76.5 31.5T588-500q0 45-31.5 76.5T480-392Zm0 192q-146 0-266-81.5T40-500q54-137 174-218.5T480-800q146 0 266 81.5T920-500q-54 137-174 218.5T480-200Zm0-300Zm0 220q113 0 207.5-59.5T832-500q-50-101-144.5-160.5T480-720q-113 0-207.5 59.5T128-500q50 101 144.5 160.5T480-280Z'/></svg></a>");
												out.println("</td>");
												out.println("</tr>");											
											}
									}
									 %>
						</tbody>
					</table>																 
					</div>

										<jsp:include page="VoltarInicio.jsp" />
				</div>
				</div>
						
					</body>