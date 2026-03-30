<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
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
			<jsp:include page="FastNav_DF.jsp" />
	<link rel="stylesheet" type="text/css" href="../css/rva_df.css">
<script>
	var RM190Output = "";
<%HttpSession sess = request.getSession(false);%>
	RM190Output = <%=sess.getAttribute("RM190Output")%>
	console.log(RM190Output)
	
	var check_pag = <%=sess.getAttribute("RM709_pag")%>;

	
	var RM709List = <%=sess.getAttribute("RM709ListOccurs")%>	
	console.log('Lista check bal ')
	console.log(RM709List)
	
</script>			
	<%

	RA629Response ra629Response = (RA629Response) session.getAttribute("RA629Response");

	%>
					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">

						<div class="client_info d-flex flex-column search table-client-data mb-5">
								<form id='form_RA6290' class="bal-form " class=".bal-form " enctype="multipart/form-data" method="Post">
								<h3 class="m-3 mb-3"> Carregamento de Demonstração Financeira (Definitiva)
								</h3>

										<div class="col-md-12 row mb-5 ">
											<input type="hidden" name="idCampo">
											<input type="hidden" name="col1">
											<input type="hidden" name="col2">
											<input type="hidden" name="col3">
											<div class="col-lg-3 col-md-6 d-flex mb-1">
												<label>Exercício:</label>
												<input type="search" name="EXERCICIO" class="w-auto " maxlength="12"
												style="float: initial" value="<%=ra629Response.getRA629Output().getEXERCICIO() %>"  readonly />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">	
												<label>Versão:</label>
												<input type="search" name="VERSAO" class="
												 " maxlength="12"
												style="float: initial" value="<%=ra629Response.getRA629Output().getVERSAO() %>" readonly  />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">
												<label>Template:</label>
												<input type="search" name="TEMPLATE" class="w-auto " maxlength="12"
												style="float: initial" value="<%=ra629Response.getRA629Output().getTEMPLATE() %>" readonly  />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">
												<label>Estado:</label>
												<input type="search" name="ESTADO" class="w-auto  " maxlength="12"
												style="float: initial" value="<%=ra629Response.getRA629Output().getESTADO() %>" readonly  />
											</div>

										</div>

										<div class="col-md-12 justify-content-between row mb-5 ">
											<div class="col-sm-7  col-lg-3 d-flex mb-5 ">
												<input type="file" accept="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" id="fileBal" name="fileBal"  class="d-none">
												<button class="btn btn-white d-none" type="submit" formaction="../RA0013"  id="executeUpload"></button>
												<button class="btn w-50 btn-white" type="button"  id="btupload">Upload Template
												<svg xmlns="http://www.w3.org/2000/svg" height="24px"
														viewBox="0 -960 960 960" width="24px" fill="#000000">
														<path
															d="M440-320v-326L336-542l-56-58 200-200 200 200-56 58-104-104v326h-80ZM240-160q-33 0-56.5-23.5T160-240v-120h80v120h480v-120h80v120q0 33-23.5 56.5T720-160H240Z" />
													</svg>
												</button>
											</div>
											<div class="col-lg-4 col-sm-7 d-flex mb-5 ">
												<select class="col-md-8" name="SELECT_STATUS_BAL" id="" >
												<option value="" selected="selected"> Status Balanço &#x21E9;</option>
													<% RA639Response ra639Listbox = (RA639Response) session.getAttribute("RA639Response");
													 if (ra639Listbox !=null){ 
														for (RA639Occurs occurs : ra639Listbox.getRA639ListOccurs()) 
														{ 
																		if(occurs.getVALIDADO().trim().equalsIgnoreCase("S")){
																			
																			out.println("<option disabled >&#10004;  "+occurs.getCHECKPOINT()+"</option>");
																			
																		}
																		else{
																			
																			out.println("<option disabled >&#10060;  "+occurs.getCHECKPOINT()+"</option>");
																		}
													
																		
														}
													 }
														%>
												</select>


											</div>



											<div class="col-lg-3 col-sm-6 d-flex  ">
												<button class="btn btn-white validation" formaction="../RA6210"  value="Validar" >Validar </button>
												<button class="btn btn-white Guardar guardarBtn" formaction="../RA6220" value="Guardar" >Guardar</button>
												<button class="btn btn-white Fechar" formaction="../RA6230"  value="Fechar" >Fechar</button>

											</div>

			<p class="bal-info-success" style="display: none">Campos preenchidos correntamente, validação concluída com sucesso</p>
			<p class="bal-info-error" style="display: none">Há inconsistências nos valores inseridos. Certifique-se que os campos obrigatórios estão preenchidos e que o montante de Amortiz. e Provisões é menor que o Activo Bruto.</p>

										</div>
  	</form>										
	<div class="col-sm-12 bal-table hide d-none">
		<table style="width: 100%">
			<tbody>
				<c:forEach var="item" items="${RM190Output}">
					<tr class="balanco-row" data-id-campo="${item.IDCAMPO}">
						<c:choose>
							<c:when test="${item.TIPO == '1'}">
								<td></td>
								<td><h3>${item.DESCRICAO}</h3></td>
							</c:when>
							<c:when test="${item.TIPO == '2'}">
								<td></td>
								<td><h5>${item.DESCRICAO}</h5></td>
							</c:when>
							<c:when test="${item.TIPO == '3'}">
								<th>${item.ALINEA}</th>
								<th>${item.DESCRICAO}</th>
							</c:when>
							<c:when test="${item.TIPO == '4'}">
								<td><b>${item.ALINEA}</b></td>
								<td><b>${item.DESCRICAO}</b></td>
							</c:when>
							<c:when test="${item.TIPO == '5'}">
								<td>${item.ALINEA}</td>
								<td>${item.DESCRICAO}</td>
							</c:when>
							<c:when test="${item.TIPO == '6'}">
								<td><b>${item.ALINEA}</b></td>
								<td><b>${item.DESCRICAO}</b></td>
							</c:when>
						</c:choose>
						<c:choose>
							<c:when test="${item.TIPO == '3'}">
								<th>${item.LABELCOL1}</th>
								<th>${item.LABELCOL2}</th>
								<th>${item.LABELCOL3}</th>
							</c:when>
							<c:otherwise>
								<td><c:if test="${item.COL1VISIVEL == 'S' || item.COL1VISIVEL == 'O' || item.COL1VISIVEL == 'B'}">
										<input value="${item.VALCOL1}" class="bal-input-1" maxlength="22" ${item.COL1VISIVEL == 'B' || RM108Output.ESTADOBALANCO == 'S' ? 'disabled' : ''} ${item.COL1VISIVEL == 'O' ? 'required' : ''} />
									</c:if></td>
								<td><c:if test="${item.COL2VISIVEL == 'S' || item.COL2VISIVEL == 'O' || item.COL2VISIVEL == 'B'}">
										<input value="${item.VALCOL2}" class="bal-input-2" maxlength="22" ${item.COL2VISIVEL == 'B' || RM108Output.ESTADOBALANCO == 'S' ? 'disabled' : ''} ${item.COL2VISIVEL == 'O' ? 'required' : ''} />
									</c:if></td>
								<td><c:if test="${item.COL3VISIVEL == 'S' || item.COL3VISIVEL == 'O' || item.COL3VISIVEL == 'B'}">
										<input value="${item.VALCOL3}" class="bal-input-3" maxlength="22" ${item.COL3VISIVEL == 'B' || RM108Output.ESTADOBALANCO == 'S' ? 'disabled' : ''} ${item.COL3VISIVEL == 'O' ? 'required' : ''} />
									</c:if></td>
							</c:otherwise>
						</c:choose>
						<td class="d-none">${item }</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
									<div class="col-md-12 justify-content-between row mb-5 ">
											<div class="col-sm-7  col-lg-3 d-flex mb-5 ">
											</div>
											<div class="col-lg-4 col-sm-7 d-flex mb-5 ">
											</div>
											<div class="col-lg-3 col-sm-6 d-flex  ">
												<button class="btn btn-white Validation2" >Validar </button>
												<button class="btn btn-white Guardar2" >Guardar</button>
												<button class="btn btn-white Fechar2" >Fechar</button>

											</div>
									</div>
							
									<jsp:include page="VoltarInicio.jsp" />									
							</div>	
						</div>	
				<button title="Voltar ao topo" id="toTop" type="button" style="   position: fixed;   right: 0;   bottom: 3rem; display:none;" class="btn btn-white">
				<svg version="1.1" id="Capa_1"  xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" x="0px" y="0px"
					 viewBox="0 0 284.9 284.9" style="enable-background:new 0 0 284.9 284.9; rotate:180deg;" xml:space="preserve">
				<g>
					<path d="M6.9,92.1l129,126.3c1.8,1.8,4,2.7,6.4,2.7s4.6-0.9,6.4-2.6l131.2-124c1.9-1.8,2.8-3.8,2.8-6.2c0-2.3-0.9-4.4-2.7-6.2
						l-13.8-13.5c-1.8-1.8-4-2.7-6.4-2.7c-2.4,0-4.6,0.9-6.4,2.6L142.7,173.1L33.9,66.5c-1.8-1.8-4-2.7-6.4-2.7c-2.4,0-4.6,0.9-6.4,2.6
						L7,79.7c-1.9,1.8-2.8,3.8-2.8,6.2C4.1,88.2,5.1,90.3,6.9,92.1z"/>
				</g>
				</svg>
				</button>
				<button title="Ir para o Fim" id="toBottom" type="button" style="   position: fixed;   right: 0;   bottom: 0;" class="btn btn-white">
<svg version="1.1" id="Capa_1" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" x="0px" y="0px"
	 viewBox="0 0 284.9 284.9" style="enable-background:new 0 0 284.9 284.9;" xml:space="preserve">
<g>
	<path d="M6.9,92.1l129,126.3c1.8,1.8,4,2.7,6.4,2.7s4.6-0.9,6.4-2.6l131.2-124c1.9-1.8,2.8-3.8,2.8-6.2c0-2.3-0.9-4.4-2.7-6.2
		l-13.8-13.5c-1.8-1.8-4-2.7-6.4-2.7c-2.4,0-4.6,0.9-6.4,2.6L142.7,173.1L33.9,66.5c-1.8-1.8-4-2.7-6.4-2.7c-2.4,0-4.6,0.9-6.4,2.6
		L7,79.7c-1.9,1.8-2.8,3.8-2.8,6.2C4.1,88.2,5.1,90.3,6.9,92.1z"/>
</g>
</svg>
				</button>
				<script src="../js/balanco.js"></script>
				<script src="../js/RA6290.js"></script>
					</body>


				</html>