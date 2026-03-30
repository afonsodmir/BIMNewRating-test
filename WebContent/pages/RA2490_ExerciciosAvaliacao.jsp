<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>

<%@ page import="com.via.app.arq.Sessao"%>
<%@ page import="java.lang.String"%>

<jsp:include page="Imports.jsp" />  
<jsp:include page="Header.jsp" /> 
<jsp:include page="Loading.jsp" /> 

<html>
	
	<body>
	<jsp:include page="Notification.jsp"/>
	 
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 

    <div class="main col-sm-11">
   
		<div class="client_info custom-border-top col-md-12  mt-6">
       		
				<h3 class="m-3"> Lista Exercícios de Avaliação </h3>
				

					<div class="col-md-12 d-flex  justify-content-end ">
						<label>Data Início >= </label>
						<input type="search" name="CIF_CLIENT" class="col-md-3 col-lg-2" maxlength="12"
							style="float: initial" placeholder="0000-00-00" />


						<label>Data Fim <= </label>
						<input type="search" name="CIF_CLIENT" class="col-md-3 col-lg-2" maxlength="12"
							style="float: initial" placeholder="0000-00-00" />
						
					</div>
					
				
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 tablesorter" id="doc-tablesort">
						<thead>
							<th>Ano</th>
							<th> Data Início</th>
							<th> Data Fim</th>
							<th>Modelo Vigente</th>
							<th>Data do Modelo</th>
							<th>GR Calculado</th>
							<th>Data Calculo</th>
							<th>GR Aprovado</th>
							<th>Data Apovação</th>
							<th>Aprovado por</th>
							
							
						</thead>
						<tbody>
							<tr>
								
								<td><a href="">2022</a></td>
								<td>0000-00-00 </td>
								<td>0000-00-00 </td>
								<td>AAAA</td>
								<td>0000-00-00 </td>
								<td>123</td>
								<td>0000-00-00 </td>
								<td>123</td>
								<td>0000-00-00 </td>
								<td>X12345 </td>
								
								
								
								
							</tr>
							<tr>
								<td>2022</td>
								<td>0000-00-00 </td>
								<td>0000-00-00 </td>
								<td>AAAA</td>
								<td>0000-00-00 </td>
								<td>123</td>
								<td>0000-00-00 </td>
								<td>123</td>
								<td>0000-00-00 </td>
								<td>X12345 </td>
								
								
							</tr>
							<tr>
								<td>2022</td>
								<td>0000-00-00 </td>
								<td>0000-00-00 </td>
								<td>AAAA</td>
								<td>0000-00-00 </td>
								<td>123</td>
								<td>0000-00-00 </td>
								<td>123</td>
								<td>0000-00-00 </td>
								<td>X12345 </td>
								
							</tr>

							

						</tbody>
					</table>
				</div>
			
				
				
			</div>
    </div>
	<jsp:include page="VoltarInicio.jsp" />
  </body>
  
 
</html>
