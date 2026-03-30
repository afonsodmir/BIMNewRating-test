<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page
	import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap, com.via.app.arq.Sessao"%>
	<%@ page import="com.via.app.ws.message.responses.RA209Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA209Occurs"%>

			<h3> Lista de Clientes Rating</h3>
<br></br>
<br></br>

							<div class="col-md-12 mt-5 mb-5 overflow-table-list">
								<table class="col-md-12 tablesorter" id="doc-tablesort">
				<thead>
					<tr>

						<th>CIF</th>

						<th>Nome</th>

						<th>Classificação</th>

						<th>NUIT</th>

						<th>Grupo Econômico</th>

						<th>Sector</th>

						<th>Segmento (ICBS)</th>

						<th>Segmento Rating</th>

						<th>Docs. por Validar</th>

						<th>DFs por Aprovar</th>

						<th>GR por Aprovar</th>
					</tr>
					<thead>
					<tbody>
						<% 
						RA209Response ra209Response = (RA209Response) session.getAttribute("RA209Response");
						 if (ra209Response !=null){ 
						
							for (RA209Occurs occurs : ra209Response.getRA209ListOccurs()) 
							{ 
							out.println("<tr><td><a href=\"../"+occurs.getCIF_RD()+"0?FASTPATH=S&CLI-CIF="+occurs.getCIF()+"&CLI-NOME="+Sessao.encodeValue(occurs.getNOME())+"&ORIGEM=Especial \"> "+occurs.getCIF()+"</a></td>");
							out.println("<td>"+occurs.getNOME()+"</td>");
							out.println("<td>"+occurs.getCLASSIFIC()+"</td>");
							out.println("<td>"+occurs.getNUIT()+"</td>");
							out.println("<td>"+occurs.getGRUPOECON()+"</td>");
							out.println("<td>"+occurs.getSECTOR()+"</td>");
							out.println("<td>"+occurs.getSEGMICBS()+"</td>");
							out.println("<td>"+occurs.getSEGMRAT()+"</td>");
							if(occurs.getDOCSPV().equalsIgnoreCase("S")){
								out.println("<td><a href=\"../"+occurs.getDOCSPV_RD()+"0?FASTPATH=S&CLI-CIF="+occurs.getCIF()+"&CLI-NOME="+Sessao.encodeValue(occurs.getNOME())+"&ORIGEM=Especial&EXERCICIO="+occurs.getEXERCFISCAL()+" \"> Sim</a></td>");
								}
								else{
								out.println("<td>  Não  </td>");
								}
								if(occurs.getDFPA().equalsIgnoreCase("S")){

								out.println("<td><a href=\"../"+occurs.getDFPA_RD()+"0?FASTPATH=S&CLI-CIF="+occurs.getCIF()+"&CLI-NOME="+Sessao.encodeValue(occurs.getNOME())+"&ORIGEM=Especial&EXERCICIO="+occurs.getEXERCFISCAL()+" \"> Sim</a></td>");
								}
								else{
								out.println("<td> Não  </td>");
								}

								if(occurs.getGRPA().equalsIgnoreCase("S")){
								out.println("<td><a href=\"../"+occurs.getGRPA_RD()+"0?FASTPATH=S&CLI-CIF="+occurs.getCIF()+"&CLI-NOME="+Sessao.encodeValue(occurs.getNOME())+"&ORIGEM=Especial&EXERCICIO="+occurs.getEXERCFISCAL()+" \"> Sim</a></td>");
								}
								else{
								out.println("<td> Não </td>");
								}




								out.println("<td>"+occurs.getEXERCFISCAL()+"</td></tr>");




							} } %>
					</tbody>

				</table>
			</div>
			<form action="../RA2091" id='form_RA209_Listacliente'
			method='Post'>
			<input type="hidden" id="input_first_page_RA209_Listacliente" name="input_first_page_RA209_Listacliente"  />
			<input type="hidden" id="input_next_page_RA209_Listacliente" name="input_next_page_RA209_Listacliente"  />
			</form>
			<ul class="pagination">
				<%
				boolean first_page = false;
				boolean next_page = false;
				if( session.getAttribute("RA209BeginPage") != null) 
				 first_page = (boolean) session.getAttribute("RA209BeginPage");
				if( session.getAttribute("RA209NextPage") != null)  
				 next_page = (boolean) session.getAttribute("RA209NextPage");
				%>
				<% if(first_page) { %>
				<li class="paginate_button page-item previous" id="first_page_RA209_Listacliente"><a class="page-link"> &#10094; ❘
					</a></li>
				<%} if (next_page){ %>
				<li class="paginate_button page-item next" id="next_page_RA209_Listacliente"><a class="page-link">&#x276F;</a></li>
				<%} %>
			</ul>


		<script src="../js/RA2091_Listacliente.js"></script>