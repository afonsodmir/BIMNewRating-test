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
   
		<div class="client_info custom-border-top col-md-12 mt-6  ">

				<div class="col-md-12 row mb-5 ">
					<div class="col-lg-2 col-md-5 d-flex mb-1">
						<label>Aprovação Tácita:</label>
						<input type="search" name="CIF_CLIENT" class="col-lg-4 col-md-3 " maxlength="12"
						style="float: initial" placeholder="Sim/Não" />
					</div>
					<div class="col-lg-4 col-md-6  d-flex mb-1">	
						<label>Aprovado por:</label>
						<input type="search" name="CIF_CLIENT" class="w-auto	" maxlength="12"
						style="float: initial" placeholder="0X00000 - Nome Analista" />
					</div>
					<div class="col-lg-3 col-md-6  d-flex mb-1">
						<label>Aprovado em:</label>
						<input type="search" name="CIF_CLIENT" class="col-lg-5 col-md-5 " maxlength="12"
						style="float: initial" placeholder="00/00/0000" />
					</div>
					<div class="col-lg-2 col-md-6  d-flex mb-1">
						<label>Nº Dias a aguardar Arpovação:</label>
						<input type="search" name="CIF_CLIENT" class="col-lg-4 col-md-3  " maxlength="12"
						style="float: initial" placeholder="00" />
					</div>
					
				</div>

       		
			
					
				<div class="col-md-12 row mb-5 ">
					<div class="col-lg-6 col-md-8  d-flex mb-1">
						<h3 class="m-3 mb-5"> Detalhe do Cálculo de GR </h3>
					</div>	
					
					<div class="col-lg-6 col-md-12  justify-content-end d-flex mb-1">
						<label>Data Última Alteração:</label>
						<input type="text" name="CIF_CLIENT" class="col-md-3 col-lg-3 " maxlength="12" style="float: initial" placeholder="0000-00-00" />
					</div>	
				</div>
					
				
				<div class="col-md-12 mt-5 mb-5">	
					<table class="col-md-12 table " id="">
					
						<tbody>
							<tr>
								<td>Cálculo efectuado por publicação de Demonstrações Financeiras:</td>
								<td>Sim</td>
							</tr>
							<tr>
								<td>Cálculo efectuado por Alteração de Dados Estatísticos:</td>
								<td>Sim</td>
							</tr>
							<tr>
								<td>Cálculo efectuado por Alteração de Dados do Cliente:</td>
								<td>Sim</td>
							</tr>
							<tr>
								<td>Cálculo efectuado por Pedido de Simulação:</td>
								<td>Não</td>
							</tr>
							<tr>	

								<td>Data / Hora do Calculo :</td>
								<td>2024-05-27-05.31.10</td>
							</tr>
							<tr>	

								<td>Segmento do Cliente :</td>
								<td>CO</td>
							</tr>
							<tr>
								<td>Com ou Sem DF:</td>
								<td>Com DF</td>
							</tr>
							<tr>
								<td>Novo Cliente:</td>
								<td>Não</td>
							</tr>
							
							<tr>	

								<td>Modelo de Rating aplicado :</td>
								<td>Modelo Global</td>
							</tr>
							<tr>	

								<td>Valor do PD:</td>
								<td>02,45%</td>
							</tr>

							<tr>	

								<td>Valor do GR:</td>
								<td>107</td>
							</tr>

							<tr>	

								<td>Valor do GR + Floors:</td>
								<td>114</td>
							</tr>

							
						

							
							 </tbody>
					</table>
				</div>
				
			
				<div class="col-md-12 d-flex   justify-content-end">
					<button class="btn btn-white col-md-5 col-lg-3">Export Excel</button>
					
					
				</div>

				
				
		</div>
    </div>
	<jsp:include page="VoltarInicio.jsp" />
  </body>

</html>
