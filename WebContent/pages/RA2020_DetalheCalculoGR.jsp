<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
			<jsp:include page="Imports.jsp" />
			<jsp:include page="Header.jsp" />
			<jsp:include page="Loading.jsp" />
			<jsp:include page="Menu.jsp" />

			<jsp:include page="Notification.jsp" />


<%
String IDGR = (String) session.getAttribute("IDGR");
RA202Response ra202Response = (RA202Response) session.getAttribute("RA202Response");
if(ra202Response == null){
  ra202Response = new RA202Response();
  ra202Response.setRA202Output(new RA202Output());
}


RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");

%>					


				<jsp:include page="Notification.jsp" />

				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-md-11 flex-column">

						<div class="client_info search table-client-data mb-5">
							<div class="client_info d-flex flex-wrap table-client-data justify-content-start mb-3 p-3">
								<div class="labels-container-flex-column">
									<label>Aprovação Tácita:</label>
									<input type="text" disabled name="CIF_CLIENT" class="maxw-8" maxlength="12" style="float: initial"
										 value= "<%= ra202Response.getRA202Output() != null  ? ra202Response.getRA202Output().getAPROVTAC() : "" %>"  />
								</div>
								<div class="labels-container-flex-column">
									<label>Aprovado por:</label>
									<input type="text" disabled name="CIF_CLIENT" class="maxw-8" maxlength="12" style="float: initial"
										 value= "<%= ra202Response.getRA202Output() != null  ? ra202Response.getRA202Output().getXNUCAPROV() : "" %>"  />
								</div>
								<div class="labels-container-flex-column">
									<label>Aprovado em:</label>
									<input type="text" disabled name="CIF_CLIENT" class="maxw-8" maxlength="12" style="float: initial"
									 value= "<%= ra202Response.getRA202Output() != null  ? ra202Response.getRA202Output().getDTAPROV() : "" %>"  />
								</div>
								<div class="labels-container-flex-column">
									<label>Nº Dias a aguardar Arpovação:</label>
									<input type="text" disabled name="CIF_CLIENT" class="maxw-8" maxlength="12" style="float: initial"
										 value= "<%= ra202Response.getRA202Output() != null  ? ra202Response.getRA202Output().getNDIASAPROV() : "" %>"  />
								</div>
							</div>

							<div class="col-md-12 d-flex flex-wrap mb-5 justify-content-between">
								<h3 class="m-3 mb-5"> Detalhe do Cálculo de GR </h3>
								<div>
									<label>ID Cálculo Grau de Risco:</label>
									<input type="text" disabled name="CIF_CLIENT" class="col-md-2" maxlength="12"
										style="float: initial" placeholder="0000-00-00" value= "<%= ra202Response.getRA202Output() != null  ? ra202Response.getRA202Output().getIDGR() : "" %>"   />
								</div>
							</div>


							<div class="col-md-12 mt-5 mb-5">
								<table class="col-md-12 " id="">

									<tbody>

									<%	
						 			if (ra202Response !=null){ 
										for (RA202Occurs occurs : ra202Response.getRA202ListOccurs()) { 

												out.println("<tr>");
												out.println("<td>"+occurs.getATRIBUTO()+"</td>");
												out.println("<td>"+occurs.getVALOR()+"</td>");
												out.println("</tr>");
											}
									}
									 %>
									 
									</tbody>
								</table>
							</div>
							<jsp:include page="DadosExternosCliente.jsp" />
							<%	if (ra109Response !=null){ if(ra109Response.getRA109ListOccurs().size() >  2) { %>
							<div class="justify-content-left d-flex labels-container-flex-column gap-4 mx-2 mt-4">
							              <form action="../<%=ra109Response.getRA109ListOccurs().get(7).getCREDIRECT() %>0"  method='Get'>   
<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />	
<input type="hidden" id="IDGR" name="IDGR" value="<%=IDGR  %>" />									  
              <% if(ra109Response.getRA109ListOccurs().get(7).getESTADO().trim().equalsIgnoreCase("E")){  %>
									<button class="btn btn-white w-100 justify-content-center" type="submit" >Lista de Comentários</button>
              <%  }else if(ra109Response.getRA109ListOccurs().get(7).getESTADO().trim().equalsIgnoreCase("D")){ %>
               						<button class="btn btn-white w-100 justify-content-center" type="submit" disabled>Lista de Comentários</button>
              <%  } %>
									</form>
				<form action="../<%=ra109Response.getRA109ListOccurs().get(8).getCREDIRECT() %>0"  method='Get'>      
<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />	
<input type="hidden" id="IDGR" name="IDGR" value="<%=IDGR  %>" />			
              <% if(ra109Response.getRA109ListOccurs().get(8).getESTADO().trim().equalsIgnoreCase("E")){  %>
									<button class="btn btn-white w-100 justify-content-center" type="submit" >Alterar Validade do GR</button>
              <%  }else if(ra109Response.getRA109ListOccurs().get(8).getESTADO().trim().equalsIgnoreCase("D")){ %>
               						<button class="btn btn-white w-100 justify-content-center" type="submit" disabled>Alterar Validade do GR</button>
              <%  } %>
									</form>
			<form action="../<%=ra109Response.getRA109ListOccurs().get(9).getCREDIRECT() %>0"  method='Get'>   
<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />			
<input type="hidden" id="IDGR" name="IDGR" value="<%=IDGR  %>" />
<input type="hidden" name="OPCAO" value="202" />
              <% if(ra109Response.getRA109ListOccurs().get(9).getESTADO().trim().equalsIgnoreCase("E")){  %>
									<button class="btn btn-white w-100 justify-content-center" type="submit" >Export Excel</button>
              <%  }else if(ra109Response.getRA109ListOccurs().get(9).getESTADO().trim().equalsIgnoreCase("D")){ %>
               						<button class="btn btn-white w-100 justify-content-center" type="submit" disabled>Export Excel</button>
              <%  } %>
									</form>
							</div>
							<% }  } %>
						</div>
						<jsp:include page="VoltarInicio.jsp" />
						
				</body>
			</html>