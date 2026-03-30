<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="com.via.app.ws.message.requests.*"%>	
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
			<jsp:include page="Imports.jsp" />
			<jsp:include page="Header.jsp" />
			<jsp:include page="Loading.jsp" />
			<jsp:include page="Menu.jsp" />
			<jsp:include page="Notification.jsp" />
				<html>
					<%
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA702Response ra702Response = (RA702Response) session.getAttribute("RA702Response");
	if(ra702Response == null){
	  ra702Response = new RA702Response();
	}
	%>	
	<script>
		var DataRVA = [];
		var estadorva;
		var rm219ListOccurs = null;
		var rm239ListOccurs = null;
		var rm259ListOccurs = null;
		var RM108Outputs = null;
		var rvaSector = null;
		var indexGrid1 = ''
		var nameGrid1List = '';
		var captalSocial = '';
		var clienteBim = '';
		var clienteDesde = '';

		var nomeGrid2 = '';
		var pesoGrid2 = '';
		var indexGrid2 = '';

		var nomeGrid3 = '';
		var pesoGrid3 = '';
		var indexGrid3 = '';

		<% HttpSession sess = request.getSession(false); %>

		estadorva = 'A';
		rvaSector = '<%= ra702Response.getRA702Output().getTEMPLATE() %>';
	    

	    DataRVA = <%= sess.getAttribute("180Output")%>
	    rm219ListOccurs = <%= sess.getAttribute("RM219ListOccurs")%>
	    rm239ListOccurs = <%= sess.getAttribute("RM239ListOccurs")%>
	    rm259ListOccurs = <%= sess.getAttribute("RM259ListOccurs")%>
		//FillRVA(DataRVA);

	</script>	

	
    <script type="text/javascript" src="../js/clientIdentificatorGrid.js"></script>
    <script type="text/javascript" src="../js/billingConcentrationGrid.js"></script>
    <script type="text/javascript" src="../js/invoicingForExportGrid.js"></script>
    <script type="text/javascript" src="../js/jsonToCSV.js"></script>	
	<link rel="stylesheet" type="text/css" href="../css/rva_df.css">
					<body class="demo_body">
					<div class="main col-sm-11">
					
						<div class="client_info  col-md-12 custom-border-top  mt-6">
							<form class="formIdCliente"  enctype="multipart/form-data"  accept-charset="UTF-8" method="Post" >
								<h3 class="m-3 mb-3"> Carregamento de Relatório de Visita Anual	</h3>

										<div class="col-md-12 row mb-5 ">
											<div class="col-lg-3 col-md-6 d-flex mb-1">
												<label>Exercício Fiscal:</label>
										<input type="search" name="EXERCICIO" class="w-auto " maxlength="12"
											style="float: initial"  value="<%=ra702Response.getRA702Output().getEXERCICIO() %>" readonly   />
											</div>
											<div class="col-lg-2 col-md-6  d-flex mb-1">	
												<label>Versão:</label>
										<input type="search" name="VERSAO" class="w-auto " maxlength="12"
											style="float: initial" value="<%=ra702Response.getRA702Output().getVERSAO() %>" readonly   />
											</div>
											<div class="col-lg-2 col-md-6  d-flex mb-1">
												<label>CAE:</label>
										<input type="search" name="CAE" class="w-auto " maxlength="12"
											style="float: initial"  value="<%=ra702Response.getRA702Output().getCAE() %>" readonly    />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">
												<label>Template:</label>
										<input type="search" name="TEMPLATE" class="w-auto " maxlength="12"
											style="float: initial"  value="<%=ra702Response.getRA702Output().getTEMPLATE() %>" readonly    />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">
												<label>Estado:</label>
										<input type="search" name="ESTADO" class="w-auto " maxlength="12"
											style="float: initial"  value="<%=ra702Response.getRA702Output().getESTADO() %>" readonly    />
											</div>

										</div>


										<input type="hidden" name="sCIF" value="${cli-cif}"/> 
										<input type="hidden" name="sIDAVALIACAO" value="${sIDAVALIACAO}"/>
										<input type="hidden" name="SECTOR" value="<%=ra702Response.getRA702Output().getTEMPLATE() %>" /> 
										<input type="hidden" name="CAE" value="<%=ra702Response.getRA702Output().getCAE() %>"/>
										<div class="col-md-12 justify-content-between row mb-5 ">
											<div class="col-sm-7  col-lg-3 d-flex mb-5 ">
												<input type="file" accept="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" id="fileRva" name="fileRva"  class="d-none">
												<button class="btn btn-white d-none" type="submit" formaction="../RA0012"  id="executeUpload"></button>
												<button class="btn w-50 btn-white" type="button"  id="btupload">Upload Temlate
												<svg xmlns="http://www.w3.org/2000/svg" height="24px"
														viewBox="0 -960 960 960" width="24px" fill="#000000">
														<path
															d="M440-320v-326L336-542l-56-58 200-200 200 200-56 58-104-104v326h-80ZM240-160q-33 0-56.5-23.5T160-240v-120h80v120h480v-120h80v120q0 33-23.5 56.5T720-160H240Z" />
													</svg>
												</button>
											</div>
											


											<div class="col-lg-3 col-sm-6 d-flex  ">
								<% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white validation" formaction="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0" type="button">Validar</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" button >Validar</button>
                                  <% } %>
                          




								<% if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " formaction="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0" type="submit">Guardar</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Guardar</button>
                                  <% } %>
                          
						  



								<% if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " formaction="../<%=ra109Response.getRA109ListOccurs().get(4).getCREDIRECT() %>0" type="submit">Fechar</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Fechar</button>
                                  <% } %>                          
											</div>
									<p class="rva-info-success" style="display: none">Campos preenchidos correntamente, validação concluída com sucesso</p>
									<p class="rva-info-error" style="display: none">Há inconsistências nos valores inseridos. Certifique-se que os campos obrigatórios estão preenchidos</p>
										</div>
	<div class="formIdCliente">
	<div class="client_info_RVA">
      <div class="formContent " id="formContent">
      
        <h4>I - Identificação do Cliente</h4>
        

        
        <input type="hidden" name="sCIF" value="<%=session.getAttribute("cli-cif") %>"/> 
		<input type="hidden" name="sIDAVALIACAO" value="${sIDAVALIACAO}"/>
		<input type="hidden" name="SECTOR" value="${sSECTOR}"/> 
		<input type="hidden" name="CAE" value="<%=ra702Response.getRA702Output().getCAE() %>"/>

		<% sess.setAttribute("has180", sess.getAttribute("180Output") != null); %>
          <div class="teste123">
            <label for="NameClient">Nome</label>
            <input type="text" name="NomeClient" value="<%=session.getAttribute("cli-name") %>" disabled>
          </div>
  
          <div>
            <label for="CIF">CIF</label>
            <input type="text" name="CIF" value="<%=session.getAttribute("cli-cif") %>" disabled> 
          </div>
  
          <div class="textareaContainer">
            <label for="rva000">Actividade Principal</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva000" id="firstLine"></textarea>
          </div>
  
          <div>
            <label for="CAE">CAE</label>
            <input type="number" name="CAE" class="smallInput" value="<%=ra702Response.getRA702Output().getCAE() %>" disabled>
          </div>
  
          <div class="mask-number">
            <label for="rva001">Número de Trabalhadores</label>
            <input name="rva001" class="smallInput" value="">
          </div>
  
          <div class="mask-money">
            <label for="rva002">Capital Social do Cliente</label>
            <input name="rva002" class="smallInput" value="">
          </div>
  
          <div class="mask-ano">
            <label for="rva003">Ano de Constituição</label>
            <input name="rva003" class="smallInput" value="">
          </div>
     
	 <div id="clientIdentificatorGrid" class="rva-grid">
        <span class="float-right mb-3 mr-2">
           <button type="button" class="clientIdentificatorGrid-add btn btn-white">
          	Adicionar linha
          </button>
        </span>
        <span style="display: none;" class="float-right mb-3 mr-2" id="export-btn-1">
          <button type="button" class="table-export btn btn-white">
          	Salvar temporariamente
          </button>
        </span>
        <table class="table table-bordered table-responsive-md table-striped text-center">
          <thead>
            <tr>
              <th class="text-center fs-10">Nome</th>
              <th class="text-center">% Capital Social</th>
              <th class="text-center">É cliente BIM?</th>
              <th class="text-center">Desde</th>
              <th class="text-center">Remover</th>
            </tr>
          </thead>
          <tbody>
          </tbody>
        </table>
      </div>
      <input type="hidden" name="indicegrid1" value="${indexGrid1}"/>
      <input type="hidden" name="nomegrid1" value="${nameGrid1List}">
      <input type="hidden" name="capsocial" value="${captalSocial}"/>
      <input type="hidden" name="clientebim" value="${clienteBim}"/>
      <input type="hidden" name="datagrid1" value="${clienteDesde}"/>
      
          <div>
            <fieldset>
              <legend> Houve alterações nestes itens nos últimos 12 meses? </legend>
              <label> <input type="radio" name="rva008" class="yesOption" value="1"> Sim</label>
              <label> <input type="radio" name="rva008" class="noOption" value="2"> Não</label>
            </fieldset>
          </div>
  
          <div class="extraQuestion textareaContainer" style="display: none;">
            <label for="rva009">Indique a situação anterior:</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva009"></textarea>
          </div>
  
          <div>
            <fieldset>
              <legend>A empresa está inserida em Grupo Económico?</legend>
              <label> <input type="radio" name="rva010" class="yesOption" value="1"> Sim</label>
              <label> <input type="radio" name="rva010" class="noOption" value="2"> Não</label>
            </fieldset>
          </div>
  
          <div class="extraQuestion textareaContainer" style="display: none;">
            <label for="rva011">Identificação do grupo:</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva011" value=" "></textarea>
          </div>
  
          <h4>II - Relações da empresa e sócios com o Mbim, a banca em geral e outras entidades.</h4>
          
          <div>
            <fieldset>
              <legend>É cliente do Mbim?</legend>
              <label> <input type="radio" name="rva012" class="yesOption14" value="1"> Sim</label>
              <label> <input type="radio" name="rva012" class="noOption14" value="2"> Não</label>
            </fieldset>
          </div>
  
          <div class="extraQuestion14" style="display: none;">
            <fieldset>
              <legend>Há quanto tempo?</legend>
              <label><input type="radio" name="rva013" value="1"> < 1 ano </label>
              <label><input type="radio" name="rva013" value="2"> 3-5 anos </label>
              <label><input type="radio" name="rva013" value="3"> > 5 ano </label>
            </fieldset>
          </div>
  
          <div class="mask-two-digits">
            <label for="rva014">Nº de Instituições Bancárias (para alem do MBim) com que a empresa e sócios têm relacionamento activo:</label>
            <input type="number" id="rva014" name="rva014">
          </div>
  
          <div class="extraQuestion extra-rva014 textareaContainer" style="display: none;">
            <label for="rva015">Quais as Principais</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva015"></textarea>
          </div>
  
          <div class="extraQuestion14 mask-two-digits" style="display: none;">
            <label for="rva016">Que lugar ocupa o MBim como banqueiro da empresa? Posição:</label>
            <input type="number" id="rva016" name="rva016">
          </div>
  
          <div class="extraQuestion14 mask-percent" style="display: none;">
            <label for="rva017">Quota aproximada:</label>
            <input id="rva017" name="rva017">%
          </div>
  
          <div class="extraQuestion14" style="display: none;">
          	<div>
	            <fieldset>
	              <legend>Recorre a crédito no MBim?</legend>
	              <label> <input type="radio" name="rva018" class="yesOption" value="1"> Sim</label>
	              <label> <input type="radio" name="rva018" class="noOption" value="2"> Não</label>
	            </fieldset>
            </div>
            
            <div class="extraQuestion" style="display: none;">
	            <fieldset>
	              <legend>A experiencia é positiva (sem quaisquer incumprimentos ainda que regularizados)?</legend>
	              <label> <input type="radio" name="rva019" value="1"> Sim</label>
	              <label> <input type="radio" name="rva019" value="2"> Não</label>
	            </fieldset>
          	</div>
          </div>
  
       
  
          <div class="extraQuestionNo14" style="display: none;">
          	<div>
	            <fieldset>
	              <legend>Já recorreu a crédito no MBim?</legend>
	              <label> <input type="radio" name="rva020" class="yesOption" value="1"> Sim</label>
	              <label> <input type="radio" name="rva020" class="noOption" value="2"> Não</label>
	            </fieldset>
            </div>
            
            <div class="extraQuestion" style="display: none;">
	            <fieldset>
	              <legend>A experiencia foi positiva (sem quaisquer incumprimentos ainda que regularizados)?</legend>
	              <label> <input type="radio" name="rva021" value="1"> Sim</label>
	              <label> <input type="radio" name="rva021" value="2"> Não</label>
	            </fieldset>
          	</div>
          </div>
  
    
  
          <div class="extraQuestion14" style="display: none;">
            <fieldset>
              <legend>Nos últimos 12 meses, recorreu a descobertos não negociados (sem limite pré-atribuido)?</legend>
              <label><input type="radio" name="rva022" value="1"> Não </label>
              <label><input type="radio" name="rva022" value="2"> Pontualmente </label>
              <label><input type="radio" name="rva022" value="3"> Com bastante frequencia </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>São conhecidas dificuldades no cumprimento das responsabilidades perante a Banca?</legend>
              <label> <input type="radio" name="rva023" class="yesOption" value="1"> Sim</label>
              <label> <input type="radio" name="rva023" class="noOption" value="2"> Não</label>
            </fieldset>
          </div>
  
          <div class="extraQuestion textareaContainer" style="display: none;">
            <label for="rva024">Indique situações concretas:</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva024"></textarea>
          </div>
  
          <div>
            <fieldset>
              <legend>Nos últimos 12 meses existiram incumprimentos perante o Fisco e/ou Segurança Social?</legend>
              <label> <input type="radio" name="rva025" class="yesOption" value="1"> Sim</label>
              <label> <input type="radio" name="rva025" class="noOption" value="2"> Não</label>
            </fieldset>
          </div>
  
          <div class="extraQuestion" style="display: none;">
          	<div>
	            <fieldset>
	              <legend>Ainda existem actualmente montantes em dívida?</legend>
	              <label> <input type="radio" name="rva026" class="yesOption" value="1"> Sim</label>
	              <label> <input type="radio" name="rva026" class="noOption" value="2"> Não</label>
	            </fieldset>
            </div>
            
            <div class="extraQuestion textareaContainer" style="display: none;">
              <label for="rva027">Qual é a actual dívida e forma de regularização programada / prevista?</label>
              <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva027" id="rva027"></textarea>
          	</div>
  
          </div>
  
      
          <div>
            <fieldset>
              <legend>Os sócios avalizam ou estão disponíveis para avalizar os creditos da empresa na Banca?</legend>
              <label> <input type="radio" name="rva028" value="1"> Sim</label>
              <label> <input type="radio" name="rva028" value="2"> Não</label>
            </fieldset>
          </div>
  
          <h4>III - Negócio / Mercado</h4>
  
          <h5>Produto / serviço</h5>
  
          <div class="construcao">
            <fieldset>
              <legend>Imagem global dos produtos ou serviços?</legend>
              <label><input type="radio" name="rva029" value="1"> Fraca </label>
              <label><input type="radio" name="rva029" value="2"> Razoavel </label>
              <label><input type="radio" name="rva029" value="3"> Boa </label>
              <label><input type="radio" name="rva029" value="4"> Muito Boa </label>
            </fieldset>
          </div>
  
          <div class="construcao">
            <fieldset>
              <legend>A empresa cumpre habitualmente os prazos contratados?</legend>
              <label><input type="radio" name="rva030" value="1"> Sim </label>
              <label><input type="radio" name="rva030" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div class="construcao">
            <fieldset>
              <legend>A empresa tem habitualmente existências?</legend>
              <label><input type="radio" name="rva031" class="yesOption33" value="1"> Sim </label>
              <label><input type="radio" name="rva031" class="noOption33" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionNo33 construcao textareaContainer" style="display: none;">
            <label for="rva032">Justifique:</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva032" id="rva032"></textarea>
          </div>
  
          <div class="extraQuestionNo33 construcao" style="display: none;">
            <fieldset>
              <legend>Analista: Concorda com a justificação?</legend>
              <label><input type="radio" name="rva033" value="1"> Sim </label>
              <label><input type="radio" name="rva033" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionYes33 construcao" style="display: none;">
            <fieldset>
              <legend>Os Valores das existências, no balanço, estão:</legend>
              <label><input type="radio" name="rva034" value="1">Subavaliados </label>
              <label><input type="radio" name="rva034" value="2">Sobreavaliados </label>
              <label><input type="radio" name="rva034" value="3">Correctamente avaliados </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionYes33 construcao" style="display: none;">
            <fieldset>
              <legend>Em relação aos valores contabilizados em 31.12 último, presentemente o valor das existências:</legend>
              <label><input type="radio" name="rva035" value="1"> < Aumentou </label>
              <label><input type="radio" name="rva035" value="2"> Manteve-se </label>
              <label><input type="radio" name="rva035" value="3"> > Diminuiu </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionYes33 construcao" style="display: none;">
            <fieldset>
              <legend>Tem produtos de venda difícil?</legend>
              <label><input type="radio" name="rva036" class="yesOption38" value="1"> Sim </label>
              <label><input type="radio" name="rva036" class="noOption38" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div class="extraQuestion38 construcao mask-money" style="display: none;">
            <label for="rva037">Indique o valor:</label>
            <input id="rva037" name="rva037">
          </div>
  
          <div class="extraQuestion38 construcao mask-money" style="display: none;">
            <label for="rva038">MZM ou % das existências:</label>
            <input id="rva038" name="rva038">
          </div>
  
          <div class="extraQuestion38 construcao textareaContainer" style="display: none;">
            <label for="rva039">Quais os planos para resolver o problema?</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva039" id="rva039"></textarea>
          </div>
  
          <div class="extraQuestion38 construcao" style="display: none;">
            <fieldset>
              <legend>Analista: Entende que o plano proposto é credivel?</legend>
              <label><input type="radio" name="rva040" value="1"> Sim </label>
              <label><input type="radio" name="rva040" value="2"> Não </label>
            </fieldset>
          </div>

  
          
          
          <div class="industria">
            <fieldset>
              <legend>O principal produto ou serviço representa que % da facturação da empresa?</legend>
              <label><input type="radio" name="rva041" value="1"> < 20% </label>
              <label><input type="radio" name="rva041" value="2"> 20% a 50% </label>
              <label><input type="radio" name="rva041" value="3"> > 50% </label>
            </fieldset>
          </div>
          
          <div class="outrosSectores">
            <fieldset>
              <legend>O principal produto ou serviço representa que % da facturação da empresa?</legend>
              <label><input type="radio" name="rva042" value="1"> < 20% </label>
              <label><input type="radio" name="rva042" value="2"> 20% a 50% </label>
              <label><input type="radio" name="rva042" value="3"> > 50% </label>
            </fieldset>
          </div>
  
          <div class="industria">
            <fieldset>
              <legend>Risco de desactualização dos produtos ou serviços?</legend>
              <label><input type="radio" name="rva043" value="1"> Baixo </label>
              <label><input type="radio" name="rva043" value="2"> Moderado </label>
              <label><input type="radio" name="rva043" value="3"> Alto </label>
            </fieldset>
          </div>
          
          <div class="outrosSectores">
            <fieldset>
              <legend>Risco de desactualização dos produtos ou serviços?</legend>
              <label><input type="radio" name="rva044" value="1"> Baixo </label>
              <label><input type="radio" name="rva044" value="2"> Moderado </label>
              <label><input type="radio" name="rva044" value="3"> Alto </label>
            </fieldset>
          </div>
          
          <div class="industria">
            <fieldset>
              <legend>Há sazonalidade na actividade principal?</legend>
              <label><input type="radio" name="rva045" value="1"> Sim </label>
              <label><input type="radio" name="rva045" value="2"> Não </label>
            </fieldset>
          </div>
          
          <div class="outrosSectores">
            <fieldset>
              <legend>Há sazonalidade na actividade principal?</legend>
              <label><input type="radio" name="rva046" value="1"> Sim </label>
              <label><input type="radio" name="rva046" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div class="industria">
            <fieldset>
              <legend>Imagem global dos produtos ou serviços?</legend>
              <label><input type="radio" name="rva047" value="1"> Fraca </label>
              <label><input type="radio" name="rva047" value="2"> Razoavel </label>
              <label><input type="radio" name="rva047" value="3"> Boa </label>
              <label><input type="radio" name="rva047" value="4"> Muito Boa </label>
            </fieldset>
          </div>
          
          <div class="outrosSectores">
            <fieldset>
              <legend>Imagem global dos produtos ou serviços?</legend>
              <label><input type="radio" name="rva048" value="1"> Fraca </label>
              <label><input type="radio" name="rva048" value="2"> Razoavel </label>
              <label><input type="radio" name="rva048" value="3"> Boa </label>
              <label><input type="radio" name="rva048" value="4"> Muito Boa </label>
            </fieldset>
          </div>
  
          <div class="industria">
            <fieldset>
              <legend>A empresa tem habitualmente existências?</legend>
              <label><input type="radio" name="rva049" class="yesOption49" value="1"> Sim </label>
              <label><input type="radio" name="rva049" class="noOption49" value="2"> Não </label>
            </fieldset>
          </div>
          
          <div class="outrosSectores">
            <fieldset>
              <legend>A empresa tem habitualmente existências?</legend>
              <label><input type="radio" name="rva050" class="yesOption50" value="1"> Sim </label>
              <label><input type="radio" name="rva050" class="noOption50" value="2"> Não </label>
            </fieldset>
          </div>
          
 
          <div class="extraQuestionNo49 industria textareaContainer" style="display: none;">
            	<label for="rva051">Justifique:</label>
            	<textarea  maxlength="1000" rows="5" cols="50" name="rva051" id="rva051"></textarea>
          </div>
          
          <div class="extraQuestionNo50 outrosSectores textareaContainer" style="display: none;">
            	<label for="rva052">Justifique:</label>
            	<textarea  maxlength="1000" rows="5" cols="50" name="rva052" id="rva052"></textarea>
          </div>
          	
          <div class="extraQuestionNo49 industria" style="display: none;">
            	<fieldset>
              		<legend>Analista: Concorda com a justificação:</legend>
              		<label><input type="radio" name="rva053" value="1"> Sim </label>
              		<label><input type="radio" name="rva053" value="2"> Não </label>
            	</fieldset>
          </div>
          
          <div class="extraQuestionNo50 outrosSectores" style="display: none;">
            	<fieldset>
              		<legend>Analista: Concorda com a justificação:</legend>
              		<label><input type="radio" name="rva054" value="1"> Sim </label>
              		<label><input type="radio" name="rva054" value="2"> Não </label>
            	</fieldset>
          </div>	
          	
          <div class="extraQuestionYes49 industria" style="display: none;">
            <fieldset>
              <legend>Os valores das existências, no balanço, estão?</legend>
              <label><input type="radio" name="rva055" value="1"> Subavaliados </label>
              <label><input type="radio" name="rva055" value="2"> Sobreavaliados </label>
              <label><input type="radio" name="rva055" value="3"> Correctamente Avaliados </label>
            </fieldset>
          </div>
          
          <div class="extraQuestionYes50 outrosSectores" style="display: none;">
            <fieldset>
              <legend>Os valores das existências, no balanço, estão?</legend>
              <label><input type="radio" name="rva056" value="1"> Subavaliados </label>
              <label><input type="radio" name="rva056" value="2"> Sobreavaliados </label>
              <label><input type="radio" name="rva056" value="3"> Correctamente Avaliados </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionYes49 industria" style="display: none;">
            <fieldset>
              <legend>Em relação aos valores contabilizados em 31.12 último, presentemente o valor das existências:</legend>
              <label><input type="radio" name="rva057" value="1"> Aumentou </label>
              <label><input type="radio" name="rva057" value="2"> Manteve-se </label>
              <label><input type="radio" name="rva057" value="3"> Diminuiu </label>
            </fieldset>
          </div>
          
          <div class="extraQuestionYes50 outrosSectores" style="display: none;">
            <fieldset>
              <legend>Em relação aos valores contabilizados em 31.12 último, presentemente o valor das existências:</legend>
              <label><input type="radio" name="rva058" value="1"> Aumentou </label>
              <label><input type="radio" name="rva058" value="2"> Manteve-se </label>
              <label><input type="radio" name="rva058" value="3"> Diminuiu </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionYes49 industria" style="display: none;">
          	<div>
	            <fieldset>
	              <legend>Tem produtos de venda difícil ou obsoletos?</legend>
	              <label><input type="radio" name="rva059" class="yesOption" value="1"> Sim </label>
	              <label><input type="radio" name="rva059" class="noOption" value="2"> Não </label>
	            </fieldset>
            </div>
 
          <div class="extraQuestion industria mask-money" style="display: none;">
            <div>
              <label for="rva061">Indique valor:</label>
              <input id="rva061" name="rva061">
            </div>
  
            <div class="industria mask-money">
              <label for="rva063">MZM ou % das existências:</label>
              <input id="rva063" name="rva063">
            </div>
  
            <div class="industria textareaContainer">
              <label for="rva065">Quais os planos para resolver o problema?</label>
              <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva065" id="rva065"></textarea>
            </div>
            
            <div class="industria">
              <fieldset>
                <legend>Analista: Entende que o plano proposto é credível?</legend>
                <label><input type="radio" name="rva067" value="1"> Sim </label>
                <label><input type="radio" name="rva067" value="2"> Não </label>
              </fieldset>
            </div>
          </div>
          </div>
 
          
          <div class="extraQuestionYes50 outrosSectores" style="display: none;">
          	<div>
	            <fieldset>
	              <legend>Tem produtos de venda difícil ou obsoletos?</legend>
	              <label><input type="radio" name="rva060" class="yesOption" value="1"> Sim </label>
	              <label><input type="radio" name="rva060" class="noOption" value="2"> Não </label>
	            </fieldset>
          	</div>
	        <div class="extraQuestion outrosSectores mask-money" style="display: none;">
	            <div>
	              <label for="rva061">Indique valor:</label>
	              <input id="rva062" name="rva062">
	            </div>
	  
	            <div class="mask-money">
	              <label for="rva064">MZM ou % das existências:</label>
	              <input  id="rva064" name="rva064">
	            </div>
	  
	            <div class="textareaContainer">
	              <label for="rva065">Quais os planos para resolver o problema?</label>
	              <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva066" id="rva066"></textarea>
	            </div>
	            
	            <div>
	              <fieldset>
	                <legend>Analista: Entende que o plano proposto é credível?</legend>
	                <label><input type="radio" name="rva068" value="1"> Sim </label>
	                <label><input type="radio" name="rva068" value="2"> Não </label>
	              </fieldset>
	            </div>
	          </div>
          </div>
  
  
          
  				   <h5> Concorrência </h5>
          <div>
            <fieldset>
              <legend>A empresa tem vindo a ganhar, manter ou perder quota de mercado?</legend>
              <label><input type="radio" name="rva069" value="1"> Ganhar </label>
              <label><input type="radio" name="rva069" value="2"> Manter </label>
              <label><input type="radio" name="rva069" value="3"> Perder </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>E nos próximos 12 meses, qual a evolução esperada da quota de mercado:</legend>
              <label><input type="radio" name="rva070" value="1"> Ganhar </label>
              <label><input type="radio" name="rva070" value="2"> Manter </label>
              <label><input type="radio" name="rva070" value="3"> Perder </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>Classifique a agressividade comercial da empresa:</legend>
              <label><input type="radio" name="rva071" value="1"  class="noOption"> Fraca </label>
              <label><input type="radio" name="rva071" value="2"  class="noOption"> Razoavel </label>
              <label><input type="radio" name="rva071" class="yesOption" value="3"> Elevada </label>
            </fieldset>
          </div>
  
          <div class="extraQuestion textareaContainer" style="display: none;">
            <div>
              <label for="rva072">Justifique:</label>
              <textarea  maxlength="1000" rows="5" cols="50" name="rva072" id="rva072"></textarea>
            </div>
  
            <div>
              <fieldset>
                <legend>Analista: Concorda com a justificação?</legend>
                <label><input type="radio" name="rva073" value="1"> Sim </label>
                <label><input type="radio" name="rva073" value="2"> Não </label>
              </fieldset>
            </div>
          </div>
  
          <h5>Clientes</h5>
  
          <div>
            <fieldset>
              <legend>Numero total de clientes:</legend>
              <label><input type="radio" name="rva074" value="1"> < 10 </label>
              <label><input type="radio" name="rva074" value="2"> Entre 10 e 100 </label>
              <label><input type="radio" name="rva074" value="3"> > 100 </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>Concentração da facturação nos 3 principais clientes:</legend>
              <label><input type="radio" name="rva075" value="1" class="noOption"> < 20% </label>
              <label><input type="radio" name="rva075" value="2" class="noOption"> 20% a 50% </label>
              <label><input type="radio" name="rva075" value="3" class="yesOption"> > 50% </label>
            </fieldset>
          </div>
          
	      <div class="extraQuestion rva-grid" id="billingConcentrationGrid" style="display: none;">
	        <span class="float-right mb-3 mr-2 billingConcentrationGrid-add">
           		<button type="button" class="btn btn-white">
          			Adicionar linha
          		</button>
        	</span>
        	<span style="display: none;"  class="float-right mb-3 mr-2" id="export-btn-2">
          		<button type="button"  class="table-export btn btn-white">
          			Salvar temporariamente
          		</button>
        	</span>
	        <table class="table table-bordered table-responsive-md table-striped text-center">
	          <thead>
	            <tr>
	              <th class="text-center fs-10">Nome</th>
	              <th class="text-center">Peso</th>
	              <th class="text-center">Remover</th>
	            </tr>
	          </thead>
	          <tbody>
	          </tbody>
	        </table>
	      </div>
	      <input type="hidden" name="indicegrid2" value="${indexGrid2}"/>
	      <input type="hidden" name="nomegrid2" value="${nomeGrid2}"/>
      	  <input type="hidden" name="pesogrid2" value="${pesoGrid2}" />
  
          <div>
            <fieldset>
              <legend>As vendas e serviços prestados para empresas do mesmo Grupo ou com sócios comuns são relevantes ( > 20%)</legend>
              <label><input type="radio" name="rva078" value="1"> Sim </label>
              <label><input type="radio" name="rva078" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>Qual a % da Facturação destinada à Exportação?</legend>
              <label><input type="radio" name="rva079" value="1" class="noOption"> < 20% </label>
              <label><input type="radio" name="rva079" value="2" class="yesOption"> 20% a 50% </label>
              <label><input type="radio" name="rva079" value="3" class="yesOption"> > 50% </label>
            </fieldset>
          </div>
          
		  <div id="invoicingForExportGrid" class="extraQuestion rva-grid" style="display: none;">
			<span class="float-right mb-3 mr-2 invoicingForExportGrid-add">
           		<button type="button" class="btn btn-white">
          			Adicionar linha
          		</button>
        	</span>
        	<span style="display: none;"  class="float-right mb-3 mr-2" id="export-btn-3">
          		<button type="button"  class="table-export btn btn-white">
          			Salvar temporariamente
          		</button>
        	</span>
	        <table class="table table-bordered table-responsive-md table-striped text-center">
	          <thead>
	            <tr>
	              <th class="text-center fs-10">Nome</th>
	              <th class="text-center">Peso</th>
	              <th class="text-center">Remover</th>
	            </tr>
	          </thead>
	          <tbody>
	          </tbody>
	        </table>
	      </div>
	      <input type="hidden" name="indicegrid3" value="${indexGrid3}"/>
	      <input type="hidden" name="nomegrid3" value="${nomeGrid3}"/>
      	  <input type="hidden" name="pesogrid3" value="${pesoGrid3}"/>
	  
          <div>
            <fieldset>
              <legend>Mercado interno, qual o âmbito geográfico:</legend>
              <label><input type="radio" name="rva082" value="1"> Local </label>
              <label><input type="radio" name="rva082" value="2"> Regional </label>
              <label><input type="radio" name="rva082" value="3"> Nacional </label>
              <label><input style="margin-left: 40px;"type="radio" name="rva082" value="4"> Não trabalha p/ mercado interno </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>São conhecidos problemas de cobrança?</legend>
              <label><input type="radio" name="rva083" value="1"> Não </label>
              <label><input type="radio" name="rva083" value="2"> Pontualmente </label>
              <label><input type="radio" name="rva083" value="3"> Bastantes </label>
            </fieldset>
          </div>
  
          <h5>Fornecedores</h5>
  
          <div>
            <fieldset>
              <legend>Peso do principal fornecedor em termos das compras da empresa?</legend>
              <label><input type="radio" name="rva084" value="1" class="noOption"> < 20% </label>
              <label><input type="radio" name="rva084" value="2" class="noOption"> 20% a 50% </label>
              <label><input type="radio" name="rva084" value="3" class="yesOption"> > 50% </label>
            </fieldset>
          </div>
  
          <div class="extraQuestion" style="display: none;">
            <div class="textareaContainer">
              <label for="rva085">Indique o principal fornecedor:</label>
              <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva085" id="rva085"></textarea>
            </div>
          
            <div>
              <fieldset>
                <legend>É facilmente substituível?</legend>
                <label><input type="radio" name="rva086" value="1"> Sim </label>
                <label><input type="radio" name="rva086" value="2"> Não </label>
              </fieldset>
            </div>
          </div>
  	     <h5>Evolução Recente e Perspectivas</h5>
          <div>
           
            <fieldset>
              <legend>Qual a evolução da actividade registada nos últimos 12 meses?</legend>
              <label><input type="radio" name="rva087" value="1"> Redução </label>
              <label><input type="radio" name="rva087" value="2"> Manutenção </label>
              <label><input type="radio" name="rva087" value="3"> Aumento </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>Quais as perspectivas para os próximos 12 meses?</legend>
              <label><input type="radio" name="rva088" value="1"> Redução </label>
              <label><input type="radio" name="rva088" value="2"> Manutenção </label>
              <label><input type="radio" name="rva088" value="3"> Aumento </label>
            </fieldset>
          </div>
  
          <h4>IV - Empresa</h4>
  
          <h5>Gestão</h5>
  
          <div>
            <fieldset>
              <legend>Trata-se de uma empresa "familiar" (capital e gestão controlados por uma família)?</legend>
              <label><input type="radio" name="rva089" value="1" class="yesOption77"> Sim </label>
              <label><input type="radio" name="rva089" value="2" class="noOption77"> Não </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionYes77" style="display: none;">
          	<div>
	            <fieldset>
	              <legend>A gestão é exercida por uma só pessoa?</legend>
	              <label><input type="radio" name="rva090" value="1"  class="yesOption"> Sim </label>
	              <label><input type="radio" name="rva090" value="2"  class="noOption"> Não </label>
	            </fieldset>
          	</div>
          	<div class="extraQuestion" style="display: none;">
	            <fieldset>
	              <legend>Indicar idade:</legend>
	              <label><input type="radio" name="rva091" value="1"> < 30 anos </label>
	              <label><input type="radio" name="rva091" value="2"> 30 a 60 </label>
	              <label><input type="radio" name="rva091" value="3"> > 60 </label>
	            </fieldset>
          	</div>
          </div>
  
      
  
          <div class="extraQuestionYes77" style="display: none;">
          	<div>
	            <fieldset>
	              <legend>Existem elementos dentro da empresa e/ou família capazes de assegurar sucessão?</legend>
	              <label><input type="radio" name="rva092" value="1" class="yesOption"> Sim </label>
	              <label><input type="radio" name="rva092" value="2" class="noOption"> Não </label>
	            </fieldset>
          	</div>
          	<div class="extraQuestion textareaContainer" style="display: none;">
            	<label for="rva093">Quem?</label>
            	<textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva093" id="rva093"></textarea>
         	</div>
          </div>
  

  
          <div class="extraQuestionYes77" style="display: none;">
            <fieldset>
              <legend>Existem indícios de situações de conflito na família?</legend>
              <label><input type="radio" name="rva094" value="1"> Sim </label>
              <label><input type="radio" name="rva094" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionNo77" style="display: none;">
            <fieldset>
              <legend>Há quantos anos se mantém a actual equipa de gestão?</legend>
              <label><input type="radio" name="rva095" value="1"> < 1 ano </label>
              <label><input type="radio" name="rva095" value="2"> 1 - 5 anos </label>
              <label><input type="radio" name="rva095" value="3"> > 5 anos </label>
            </fieldset>
          </div>
  
          <div class="extraQuestionNo77" style="display: none;">
            <fieldset>
              <legend>A convivência entre os gestores e os sócios / accionistas é pacifica?</legend>
              <label><input type="radio" name="rva096" value="1"> Sim </label>
              <label><input type="radio" name="rva096" value="2"> Não </label>
            </fieldset>
          </div>
          
          <div>
            <fieldset>
              <legend>Em termos globais como classifica a qualidade da equipa de gestão?</legend>
              <label><input type="radio" name="rva097" value="1"> Fraca </label>
              <label><input type="radio" name="rva097" value="2"> Razoável </label>
              <label><input type="radio" name="rva097" value="3"> Boa </label>
              <label><input type="radio" name="rva097" value="4"> Muito Boa </label>
            </fieldset>
          </div>
  
          <h5>Instalações e Organização</h5>
          
          <div>
            <fieldset>
              <legend>As instalações utilizadas pela empresa são, na sua maior parte?</legend>
              <label><input type="radio" name="rva098" value="1"> Da própria </label>
              <label><input type="radio" name="rva098" value="2"> Dos Sócios </label>
              <label><input type="radio" name="rva098" value="3"> De Terceiros </label>
            </fieldset>
          </div>
  
          <div class="industria">
            <fieldset>
              <legend>Considera as instalações, os equipamentos e a tecnologia utilizada pela empresa como?</legend>
              <label><input type="radio" name="rva099" value="1"> Antiquadas e Desadequadas </label>
              <label><input type="radio" name="rva099" value="2"> Razoáveis </label>
              <label><input type="radio" name="rva099" value="3"> Modernas e Adequadas </label>
            </fieldset>
          </div>
         
          <div class="outrosSectores">
            <fieldset>
              <legend>Qualifique o aspecto exterior e interior das intalações:</legend>
              <label><input type="radio" name="rva104" value="1"> Mau </label>
              <label><input type="radio" name="rva104" value="2"> Razoável </label>
              <label><input type="radio" name="rva104" value="3"> Bom </label>
            </fieldset>
          </div>
  
          <div class="outrosSectores">
            <fieldset>
              <legend>Há quantos anos foram realizadas as últimas obras relevantes nas intalações?</legend>
              <label><input type="radio" name="rva105" value="1"> < 1 ano </label>
              <label><input type="radio" name="rva105" value="2"> 1 a 5 anos </label>
              <label><input type="radio" name="rva105" value="3"> > 5 anos </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>A empresa tem constituídos seguros adequados sobre instalações, equipamentos e pessoal?</legend>
              <label><input type="radio" name="rva106" value="1" class="yesOption"> Sim </label>
              <label><input type="radio" name="rva106" value="2"> Não </label>
            </fieldset>
          </div>

          <div>
            <fieldset>
              <legend>A empresa fez nos últimos 12 meses ou perspectiva efectuar no próximo ano investimentos significativos?</legend>
              <label><input type="radio" name="rva107" value="1" class="yesOption"> Sim </label>
              <label><input type="radio" name="rva107" value="2"  class="noOption"> Não </label>
            </fieldset>
          </div>
  
          <div class="extraQuestion textareaContainer" style="display: none;">
            <label for="rva108">Breve descrição do mesmo, indicando finalidade e cobertura financeira:</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva108" id="rva108"></textarea>
          </div>
  
          <div>
            <fieldset>
              <legend>Nos últimos 12 meses, registaram-se atrasos no pagamento de salários?</legend>
              <label><input type="radio" name="rva109" value="1"> Sim </label>
              <label><input type="radio" name="rva109" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>E conflitos sociais (greves ou manifestações)?</legend>
              <label><input type="radio" name="rva110" value="1"> Sim </label>
              <label><input type="radio" name="rva110" value="2"> Não </label>
            </fieldset>
          </div>
  
          <div>
            <fieldset>
              <legend>A empresa está devidamente informatizada?</legend>
              <label><input type="radio" name="rva111" value="1"> Em nenhuma área </label>
              <label><input type="radio" name="rva111" value="2"> Em algumas áreas </label>
              <label><input type="radio" name="rva111" value="3"> Todas as áreas </label>
            </fieldset>
          </div>
               <h5>Qualidade da Informação Contabilística </h5>
          <div>
             
            <fieldset>
              <legend>A informação contabilística reflecte a situação real da empresa?</legend>
              <label><input type="radio" name="rva112" value="1" class="yesOptionAlt"> Sim </label>
              <label><input type="radio" name="rva112" value="2" class="noOptionAlt"> Não </label>
            </fieldset>
          </div>
  
          <div class="extraQuestion" style="display: none;">
            <div>
              <fieldset>
                <legend>Considera que a situação real é?</legend>
                <label><input type="radio" name="rva113" value="1"> Melhor </label>
                <label><input type="radio" name="rva113" value="2"> Pior </label>
              </fieldset>
            </div>
  
            <div class="textareaContainer">
              <label for="rva114">Em que rúbricas se verificam as maiores diferenças?</label>
              <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva114" id="rva114" value=""></textarea>
            </div>
          </div>
  
          <div>
            <fieldset>
              <legend>Existe abertura dos responsáveis para prestar ao banco com prontidão as informações que lhes são solicidatas?</legend>
              <label><input type="radio" name="rva115" value="1"> Sim </label>
              <label><input type="radio" name="rva115" value="2"> Não </label>
            </fieldset>
          </div>
  
          <h4>Outros elementos qualitativos que a sucursal entenda como relevantes</h4>
  
          <div class="textareaContainer">
            <label for="rva116">Outros elementos qualitativos que a secursal entenda como relevantes:</label>
            <textarea  maxlength="1000" rows="5" cols="50" name="rva116" id="rva116"></textarea>
          </div>
  
          <div class="textareaContainer">
            <label for="rva117">Sucursal:</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva117" id="rva117"></textarea>
          </div>
  
          <div  class="textareaContainer">
            <label for="rva118">Local:</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva118" id="rva118"></textarea>
          </div>
  
          <div  class="textareaContainer">
            <label for="rva119">Responsável da Sucursal:</label>
            <textarea style="resize: none;" maxlength="100" rows="2" cols="50" name="rva119" id="rva119"></textarea>
          </div>
  
          <div>
            <label for="rva120">Data:</label>
            <input type="date" id="rva120" name="rva120">
          </div>
  
          <div>
            <fieldset>
              <legend>Analista: Como classifica a qualidade da informação prestada por este questionário?</legend>
              <label><input type="radio" name="rva121" value="1"> Fraca </label>
              <label><input type="radio" name="rva121" value="2"> Razoável </label>
              <label><input type="radio" name="rva121" value="3"> Boa </label>
              <label><input type="radio" name="rva121" value="4"> Muito Boa </label>
            </fieldset>
          </div>
      


      </div>
			</div>
							</div>
			</form>			
							<jsp:include page="VoltarInicio.jsp" />				
							</div>	
						</div>	

  <script src="../js/avalQualitativa.js"></script>
  <script src="../js/RA7020.js"></script>  
    <script>
 
 	    
 	    function disableGridDate() {
			const bimBooleans = $('table td select')
			$(bimBooleans).each(function () {
				console.log($(this))
				console.log($(this).val())
				if ($(this).val() == '002' || $(this).val() == '000') {
					console.log($(this).parent().next('td').children())
					$(this).parent().next('td').children().hide()
				} else {
					$(this).parent().next('td').children().show()
				}
				
			})
		}

 	   	$(document).on('change', '.td-input', function () {
        	$('.table-export').click()
        	disableGridDate()
 	    	console.log('Salvo')
 	     })
 	     

    	$(document).ready(function () {
    		disableGridDate()	

    	})
    </script>
					</body>


				</html>