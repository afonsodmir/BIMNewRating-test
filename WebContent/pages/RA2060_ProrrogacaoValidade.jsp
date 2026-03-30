<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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
			<jsp:include page="Menu.jsp" />

			<jsp:include page="Notification.jsp" />


<%

RA206Response ra206Response = (RA206Response) session.getAttribute("RA206Response");
if(ra206Response == null){
  ra206Response = new RA206Response();
}
%>			
  <body class="demo_body">
    <div class="main col-sm-11">
   
		<div class="client_info custom-border-top col-md-12  mt-6">
    		<form action="../RA2060" id='form_RA2060' method='Post'>   		
				<h3 class="m-3 mb-5"> Alterar Validade do Grau de Risco</h3>
				
				<div class="col-md-12 row mb-5 ">
					<div class="col-lg-3 col-md-6 d-flex mb-1">
						<label>ID Cálculo Grau de Risco:</label>
						<input type="search" name="IDGR" class="w-50 " maxlength="12"
						style="float: initial"  value="<%=ra206Response.getRA206Output().getIDGR() != null  ? ra206Response.getRA206Output().getIDGR() : "" %>" disabled />
					</div>
					
					

				</div>

				<div class="col-md-12 d-flex mb-5 ">	
					<div class="col-lg-4 col-sm-6">
						<label>Validade Actual:</label>
						<input type="search" name="DTVALIDADEA"  class="w-auto " maxlength="12" style="float: initial"
							 value="<%=ra206Response.getRA206Output().getDTVALIDADE() != null  ? ra206Response.getRA206Output().getDTVALIDADE() : "" %>" disabled /> 
					</div>
	
					
				</div>
				<div class="col-md-12 d-flex mb-5 ">	
			
					<div class="col-lg-4 col-sm-6 ">
						<label>Nova Validade:</label>
						<input type="date" name="DTVALIDADE" class="w-auto"  maxlength="12" style="float: initial"
							 />
					</div>
					
				</div>
				
					<div class="col-lg-5 col-md-8 d-flex mb-3 ">	
					<button type='submit' class=" btn btn-white w-auto" style="float: left" name="btt_execute" value="listClients">
						Alterar Validade
					</button>
					
				
				</div>
						</form>	
		<jsp:include page="VoltarInicio.jsp" />				
			</div>
	</div>		


  </body>
  

