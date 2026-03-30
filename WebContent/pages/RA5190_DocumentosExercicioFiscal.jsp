<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>

<%@ page import="com.via.app.*"%>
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
   
		<div class="client_info custom-border-top col-md-12  ">
       		
				<h3 class="m-3">Documentos do Exercício Fiscal</h3>
				

				<div class="col-md-12 d-flex  justify-content-between ">
					<div>
					<label>Ano do  Exercício / Versão </label>
					<input type="search" name="CIF_CLIENT" class="col-md-4" maxlength="12"
						style="float: initial" placeholder="0000-00-00" />
					</div>
					<div> <button class="btn btn-white ">Solicitar Validação ROFF</button></div>
					

					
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
							<th>Validar/Rejeitar</th>
							<th>Estado</th>
							
							


						</thead>
						<tbody>
							<tr>
								<td>001</td>
								<td>12345643- Nome Analista</td>
								<td>Processo de Contas</td>
								<td>Sim</td>
								<td>Nome Documento.pdf</td>
								<td>10-12-2024 15:29</td>

								<td> 
									<button class="btn btn-white btn-table validar" alt="Validar">
								   <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#000000"><path d="m424-296 282-282-56-56-226 226-114-114-56 56 170 170Zm56 216q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q134 0 227-93t93-227q0-134-93-227t-227-93q-134 0-227 93t-93 227q0 134 93 227t227 93Zm0-320Z"/></svg>
								</button>
								 <button class="btn btn-white btn-table rejeitar" alt="Rejeitar">
								   <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#000000"><path d="M480-80q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q54 0 104-17.5t92-50.5L228-676q-33 42-50.5 92T160-480q0 134 93 227t227 93Zm252-124q33-42 50.5-92T800-480q0-134-93-227t-227-93q-54 0-104 17.5T284-732l448 448Z"/></svg>
								</button>
							   </td>

								<td>Aprovado</td>
							</tr>

							<tr>
								<td>001</td>
								<td>12345643- Nome Analista</td>
								<td>Processo de Contas</td>
								<td>Sim</td>
								<td>Nome Documento.pdf</td>
								<td>10-12-2024 15:29</td>

								<td> 
									<button class="btn btn-white btn-table validar" alt="Validar">
								   <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#000000"><path d="m424-296 282-282-56-56-226 226-114-114-56 56 170 170Zm56 216q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q134 0 227-93t93-227q0-134-93-227t-227-93q-134 0-227 93t-93 227q0 134 93 227t227 93Zm0-320Z"/></svg>
								</button>
								 <button class="btn btn-white btn-table rejeitar" alt="Rejeitar">
								   <svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#000000"><path d="M480-80q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q54 0 104-17.5t92-50.5L228-676q-33 42-50.5 92T160-480q0 134 93 227t227 93Zm252-124q33-42 50.5-92T800-480q0-134-93-227t-227-93q-54 0-104 17.5T284-732l448 448Z"/></svg>
								</button>
							   </td>

								<td>Aprovado</td>
							</tr>
							<tr>
								<td>001</td>
								<td>12345643- Nome Analista</td>
								<td>Diversos</td>
								<td>Não</td>
								<td>Nome Documento.pdf</td>
								<td>10-12-2024 15:29</td>

								<td> 
									 <button class="btn btn-white btn-table validar" alt="Validar">
									<svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#000000"><path d="m424-296 282-282-56-56-226 226-114-114-56 56 170 170Zm56 216q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q134 0 227-93t93-227q0-134-93-227t-227-93q-134 0-227 93t-93 227q0 134 93 227t227 93Zm0-320Z"/></svg>
								 </button>
								  <button class="btn btn-white btn-table rejeitar" alt="Rejeitar">
									<svg xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" fill="#000000"><path d="M480-80q-83 0-156-31.5T197-197q-54-54-85.5-127T80-480q0-83 31.5-156T197-763q54-54 127-85.5T480-880q83 0 156 31.5T763-763q54 54 85.5 127T880-480q0 83-31.5 156T763-197q-54 54-127 85.5T480-80Zm0-80q54 0 104-17.5t92-50.5L228-676q-33 42-50.5 92T160-480q0 134 93 227t227 93Zm252-124q33-42 50.5-92T800-480q0-134-93-227t-227-93q-54 0-104 17.5T284-732l448 448Z"/></svg>
								 </button>
								</td>

								<td>Rejeitado</td>
							</tr>


						</tbody>
					</table>

					
				</div>
				
			
			</div>
			
	</div>		
			<jsp:include page="VoltarInicio.jsp" />

  </body>
  
 
</html>
