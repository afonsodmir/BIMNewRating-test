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
				<html>
	<%
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA649Response ra649Response = (RA649Response) session.getAttribute("RA649Response");

	%>
				<body class="demo_body">
					<jsp:include page="Menu.jsp" />

					<div class="main col-sm-11">
						<div class="client_info d-flex flex-column search table-client-data mb-5">
							<form id='form_RA6490' class="bal-form " class=".bal-form " enctype="multipart/form-data;charset=UTF-8" method="Post">
								<h3 class="m-3 mb-3"> Detalhe de Demonstração Financeira (Definitiva) </h3>

										<div class="col-md-12 row mb-5 ">



											<div class="col-lg-3 col-md-6 d-flex mb-1">
												<label>Exercício:</label>
												<input type="search" name="EXERCICIO" class="w-auto " maxlength="12"
												style="float: initial" value="<%=ra649Response.getRA649Output().getEXERCICIO() %>"  readonly />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">	
												<label>Versão:</label>
												<input type="search" name="VERSAO" class="
												 " maxlength="12"
												style="float: initial" value="<%=ra649Response.getRA649Output().getVERSAO() %>" readonly  />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">
												<label>Template:</label>
												<input type="search" name="TEMPLATE" class="w-auto " maxlength="12"
												style="float: initial" value="<%=ra649Response.getRA649Output().getTEMPLATE() %>" readonly  />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">
												<label>Estado:</label>
												<input type="search" name="ESTADO" class="w-auto  " maxlength="12"
												style="float: initial" value="<%=ra649Response.getRA649Output().getESTADO() %>" readonly  />
											</div>
								</div>

								<div class="col-md-12 justify-content-between row mb-5 ">
									<div class="col-sm-7  col-lg-3 d-flex mb-5 ">
								<% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " id="cancelarDF" type="button">Cancelar Exercício</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="button" disabled >Cancelar Exercício</button>
                                  <% } %>
								  
								  
								  
								  								<% if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white " formaction="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0" type="submit">Aprovar DF</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Aprovar DF</button>
                                  <% } %>


										</div>

										<div class="col-lg-4 col-sm-6 d-flex  ">
										
										
																		<% if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white" formaction="../<%=ra109Response.getRA109ListOccurs().get(4).getCREDIRECT() %>0" type="submit" value="indracios" >Indicadores e Rácios</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Indicadores e Rácios</button>
                                  <% } %>
										
										
										
																		<% if(ra109Response.getRA109ListOccurs().get(5).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white btt-showPopup  " formaction="../<%=ra109Response.getRA109ListOccurs().get(5).getCREDIRECT() %>0" type="button" value="inputPe" >Balanço Input</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(5).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Balanço Input</button>
                                  <% } %>
										
										
										
																		<% if(ra109Response.getRA109ListOccurs().get(6).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white btt-showPopup " formaction="../<%=ra109Response.getRA109ListOccurs().get(6).getCREDIRECT() %>0" type="button"  value="normalizado" >Balanço Normalizado</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(6).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Balanço Normalizado</button>
                                  <% } %>
										
										
										
										
																		<% if(ra109Response.getRA109ListOccurs().get(7).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white btt-showPopup " formaction="../<%=ra109Response.getRA109ListOccurs().get(7).getCREDIRECT() %>0" type="button"  value="resumo" >Balanço Resumo</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(7).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white " type="submit" disabled >Balanço Resumo</button>
                                  <% } %>

										</div>
								</div>
					<div class="show-content-download-btt d-none">
						<div class="modal fade show d-flex align-items-center justify-content-center bg-secondary bg-opacity-75"
							style="display: block;">
							<div class="modal-dialog modal-lg modal-dialog-centered">
								<div class="modal-content p-3">
								<span onclick="closeTrabalho()" style="cursor: pointer;text-align:right;display:block;padding:10px;">X</span>
									<div class="modal-body">
									<p class="mb-1" id="DESCPOPUP"></p>
										<div class="d-flex justify-content-center gap-5 mt-2 align-items-center">
											<p class="m-0"></p>
											
											<div>
												<input type="hidden" id="reportType" name="reportType">
												<button class="btn-relatorio-custom isPDF" type="button" >
												<svg height="60px" width="60px" version="1.1" id="Capa_1" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" 
	 viewBox="0 0 56 56" xml:space="preserve">
<g>
	<path style="fill:#E9E9E0;" d="M36.985,0H7.963C7.155,0,6.5,0.655,6.5,1.926V55c0,0.345,0.655,1,1.463,1h40.074
		c0.808,0,1.463-0.655,1.463-1V12.978c0-0.696-0.093-0.92-0.257-1.085L37.607,0.257C37.442,0.093,37.218,0,36.985,0z"/>
	<polygon style="fill:#D9D7CA;" points="37.5,0.151 37.5,12 49.349,12 	"/>
	<path style="fill:#CC4B4C;" d="M19.514,33.324L19.514,33.324c-0.348,0-0.682-0.113-0.967-0.326
		c-1.041-0.781-1.181-1.65-1.115-2.242c0.182-1.628,2.195-3.332,5.985-5.068c1.504-3.296,2.935-7.357,3.788-10.75
		c-0.998-2.172-1.968-4.99-1.261-6.643c0.248-0.579,0.557-1.023,1.134-1.215c0.228-0.076,0.804-0.172,1.016-0.172
		c0.504,0,0.947,0.649,1.261,1.049c0.295,0.376,0.964,1.173-0.373,6.802c1.348,2.784,3.258,5.62,5.088,7.562
		c1.311-0.237,2.439-0.358,3.358-0.358c1.566,0,2.515,0.365,2.902,1.117c0.32,0.622,0.189,1.349-0.39,2.16
		c-0.557,0.779-1.325,1.191-2.22,1.191c-1.216,0-2.632-0.768-4.211-2.285c-2.837,0.593-6.15,1.651-8.828,2.822
		c-0.836,1.774-1.637,3.203-2.383,4.251C21.273,32.654,20.389,33.324,19.514,33.324z M22.176,28.198
		c-2.137,1.201-3.008,2.188-3.071,2.744c-0.01,0.092-0.037,0.334,0.431,0.692C19.685,31.587,20.555,31.19,22.176,28.198z
		 M35.813,23.756c0.815,0.627,1.014,0.944,1.547,0.944c0.234,0,0.901-0.01,1.21-0.441c0.149-0.209,0.207-0.343,0.23-0.415
		c-0.123-0.065-0.286-0.197-1.175-0.197C37.12,23.648,36.485,23.67,35.813,23.756z M28.343,17.174
		c-0.715,2.474-1.659,5.145-2.674,7.564c2.09-0.811,4.362-1.519,6.496-2.02C30.815,21.15,29.466,19.192,28.343,17.174z
		 M27.736,8.712c-0.098,0.033-1.33,1.757,0.096,3.216C28.781,9.813,27.779,8.698,27.736,8.712z"/>
	<path style="fill:#CC4B4C;" d="M48.037,56H7.963C7.155,56,6.5,55.345,6.5,54.537V39h43v15.537C49.5,55.345,48.845,56,48.037,56z"/>
	<g>
		<path style="fill:#FFFFFF;" d="M17.385,53h-1.641V42.924h2.898c0.428,0,0.852,0.068,1.271,0.205
			c0.419,0.137,0.795,0.342,1.128,0.615c0.333,0.273,0.602,0.604,0.807,0.991s0.308,0.822,0.308,1.306
			c0,0.511-0.087,0.973-0.26,1.388c-0.173,0.415-0.415,0.764-0.725,1.046c-0.31,0.282-0.684,0.501-1.121,0.656
			s-0.921,0.232-1.449,0.232h-1.217V53z M17.385,44.168v3.992h1.504c0.2,0,0.398-0.034,0.595-0.103
			c0.196-0.068,0.376-0.18,0.54-0.335c0.164-0.155,0.296-0.371,0.396-0.649c0.1-0.278,0.15-0.622,0.15-1.032
			c0-0.164-0.023-0.354-0.068-0.567c-0.046-0.214-0.139-0.419-0.28-0.615c-0.142-0.196-0.34-0.36-0.595-0.492
			c-0.255-0.132-0.593-0.198-1.012-0.198H17.385z"/>
		<path style="fill:#FFFFFF;" d="M32.219,47.682c0,0.829-0.089,1.538-0.267,2.126s-0.403,1.08-0.677,1.477s-0.581,0.709-0.923,0.937
			s-0.672,0.398-0.991,0.513c-0.319,0.114-0.611,0.187-0.875,0.219C28.222,52.984,28.026,53,27.898,53h-3.814V42.924h3.035
			c0.848,0,1.593,0.135,2.235,0.403s1.176,0.627,1.6,1.073s0.74,0.955,0.95,1.524C32.114,46.494,32.219,47.08,32.219,47.682z
			 M27.352,51.797c1.112,0,1.914-0.355,2.406-1.066s0.738-1.741,0.738-3.09c0-0.419-0.05-0.834-0.15-1.244
			c-0.101-0.41-0.294-0.781-0.581-1.114s-0.677-0.602-1.169-0.807s-1.13-0.308-1.914-0.308h-0.957v7.629H27.352z"/>
		<path style="fill:#FFFFFF;" d="M36.266,44.168v3.172h4.211v1.121h-4.211V53h-1.668V42.924H40.9v1.244H36.266z"/>
	</g>
</g>
</svg></button>
												<button class="btn-relatorio-custom isWORD" type="button"><svg height="60px" width="60px" version="1.1" id="Capa_1" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" 
	 viewBox="0 0 56 56" xml:space="preserve">
<g>
	<path style="fill:#E9E9E0;" d="M36.985,0H7.963C7.155,0,6.5,0.655,6.5,1.926V55c0,0.345,0.655,1,1.463,1h40.074
		c0.808,0,1.463-0.655,1.463-1V12.978c0-0.696-0.093-0.92-0.257-1.085L37.607,0.257C37.442,0.093,37.218,0,36.985,0z"/>
	<polygon style="fill:#D9D7CA;" points="37.5,0.151 37.5,12 49.349,12 	"/>
	<path style="fill:#8697CB;" d="M18.5,13h-6c-0.552,0-1-0.448-1-1s0.448-1,1-1h6c0.552,0,1,0.448,1,1S19.052,13,18.5,13z"/>
	<path style="fill:#8697CB;" d="M21.5,18h-9c-0.552,0-1-0.448-1-1s0.448-1,1-1h9c0.552,0,1,0.448,1,1S22.052,18,21.5,18z"/>
	<path style="fill:#8697CB;" d="M25.5,18c-0.26,0-0.52-0.11-0.71-0.29c-0.18-0.19-0.29-0.45-0.29-0.71c0-0.26,0.11-0.52,0.29-0.71
		c0.37-0.37,1.05-0.37,1.42,0c0.18,0.19,0.29,0.45,0.29,0.71c0,0.26-0.11,0.52-0.29,0.71C26.02,17.89,25.76,18,25.5,18z"/>
	<path style="fill:#8697CB;" d="M37.5,18h-8c-0.552,0-1-0.448-1-1s0.448-1,1-1h8c0.552,0,1,0.448,1,1S38.052,18,37.5,18z"/>
	<path style="fill:#8697CB;" d="M12.5,33c-0.26,0-0.52-0.11-0.71-0.29c-0.18-0.19-0.29-0.45-0.29-0.71c0-0.26,0.11-0.52,0.29-0.71
		c0.37-0.37,1.05-0.37,1.42,0c0.18,0.19,0.29,0.44,0.29,0.71c0,0.26-0.11,0.52-0.29,0.71C13.02,32.89,12.76,33,12.5,33z"/>
	<path style="fill:#8697CB;" d="M24.5,33h-8c-0.552,0-1-0.448-1-1s0.448-1,1-1h8c0.552,0,1,0.448,1,1S25.052,33,24.5,33z"/>
	<path style="fill:#8697CB;" d="M43.5,18h-2c-0.552,0-1-0.448-1-1s0.448-1,1-1h2c0.552,0,1,0.448,1,1S44.052,18,43.5,18z"/>
	<path style="fill:#8697CB;" d="M34.5,23h-22c-0.552,0-1-0.448-1-1s0.448-1,1-1h22c0.552,0,1,0.448,1,1S35.052,23,34.5,23z"/>
	<path style="fill:#8697CB;" d="M43.5,23h-6c-0.552,0-1-0.448-1-1s0.448-1,1-1h6c0.552,0,1,0.448,1,1S44.052,23,43.5,23z"/>
	<path style="fill:#8697CB;" d="M16.5,28h-4c-0.552,0-1-0.448-1-1s0.448-1,1-1h4c0.552,0,1,0.448,1,1S17.052,28,16.5,28z"/>
	<path style="fill:#8697CB;" d="M30.5,28h-10c-0.552,0-1-0.448-1-1s0.448-1,1-1h10c0.552,0,1,0.448,1,1S31.052,28,30.5,28z"/>
	<path style="fill:#8697CB;" d="M43.5,28h-9c-0.552,0-1-0.448-1-1s0.448-1,1-1h9c0.552,0,1,0.448,1,1S44.052,28,43.5,28z"/>
	<path style="fill:#0096E6;" d="M48.037,56H7.963C7.155,56,6.5,55.345,6.5,54.537V39h43v15.537C49.5,55.345,48.845,56,48.037,56z"/>
	<g>
		<path style="fill:#FFFFFF;" d="M23.5,47.682c0,0.829-0.089,1.538-0.267,2.126s-0.403,1.08-0.677,1.477s-0.581,0.709-0.923,0.937
			s-0.672,0.398-0.991,0.513c-0.319,0.114-0.611,0.187-0.875,0.219C19.503,52.984,19.307,53,19.18,53h-3.814V42.924H18.4
			c0.848,0,1.593,0.135,2.235,0.403s1.176,0.627,1.6,1.073s0.74,0.955,0.95,1.524C23.395,46.494,23.5,47.08,23.5,47.682z
			 M18.633,51.797c1.112,0,1.914-0.355,2.406-1.066s0.738-1.741,0.738-3.09c0-0.419-0.05-0.834-0.15-1.244
			c-0.101-0.41-0.294-0.781-0.581-1.114s-0.677-0.602-1.169-0.807s-1.13-0.308-1.914-0.308h-0.957v7.629H18.633z"/>
		<path style="fill:#FFFFFF;" d="M33.475,47.914c0,0.848-0.107,1.595-0.321,2.242c-0.214,0.647-0.511,1.185-0.889,1.613
			c-0.378,0.429-0.82,0.752-1.326,0.971s-1.06,0.328-1.661,0.328s-1.155-0.109-1.661-0.328s-0.948-0.542-1.326-0.971
			c-0.378-0.429-0.675-0.966-0.889-1.613c-0.214-0.647-0.321-1.395-0.321-2.242s0.107-1.593,0.321-2.235
			c0.214-0.643,0.51-1.178,0.889-1.606c0.378-0.429,0.82-0.754,1.326-0.978s1.06-0.335,1.661-0.335s1.155,0.111,1.661,0.335
			s0.948,0.549,1.326,0.978c0.378,0.429,0.674,0.964,0.889,1.606C33.367,46.321,33.475,47.066,33.475,47.914z M29.236,51.729
			c0.337,0,0.658-0.066,0.964-0.198c0.305-0.132,0.579-0.349,0.82-0.649c0.241-0.301,0.431-0.695,0.567-1.183
			s0.209-1.082,0.219-1.784c-0.009-0.684-0.08-1.265-0.212-1.743c-0.132-0.479-0.314-0.873-0.547-1.183s-0.497-0.533-0.793-0.67
			c-0.296-0.137-0.608-0.205-0.937-0.205c-0.337,0-0.659,0.063-0.964,0.191c-0.306,0.128-0.579,0.344-0.82,0.649
			c-0.242,0.306-0.431,0.699-0.567,1.183s-0.21,1.075-0.219,1.777c0.009,0.684,0.08,1.267,0.212,1.75
			c0.132,0.483,0.314,0.877,0.547,1.183s0.497,0.528,0.793,0.67C28.596,51.658,28.908,51.729,29.236,51.729z"/>
		<path style="fill:#FFFFFF;" d="M42.607,51.975c-0.374,0.364-0.798,0.638-1.271,0.82c-0.474,0.183-0.984,0.273-1.531,0.273
			c-0.602,0-1.155-0.109-1.661-0.328s-0.948-0.542-1.326-0.971c-0.378-0.429-0.675-0.966-0.889-1.613
			c-0.214-0.647-0.321-1.395-0.321-2.242s0.107-1.593,0.321-2.235c0.214-0.643,0.51-1.178,0.889-1.606
			c0.378-0.429,0.822-0.754,1.333-0.978c0.51-0.224,1.062-0.335,1.654-0.335c0.547,0,1.057,0.091,1.531,0.273
			c0.474,0.183,0.897,0.456,1.271,0.82l-1.135,1.012c-0.228-0.265-0.481-0.456-0.759-0.574c-0.278-0.118-0.567-0.178-0.868-0.178
			c-0.337,0-0.659,0.063-0.964,0.191c-0.306,0.128-0.579,0.344-0.82,0.649c-0.242,0.306-0.431,0.699-0.567,1.183
			s-0.21,1.075-0.219,1.777c0.009,0.684,0.08,1.267,0.212,1.75c0.132,0.483,0.314,0.877,0.547,1.183s0.497,0.528,0.793,0.67
			c0.296,0.142,0.608,0.212,0.937,0.212s0.636-0.06,0.923-0.178s0.549-0.31,0.786-0.574L42.607,51.975z"/>
	</g>
</g>
</svg></button>
												<button class="btn-relatorio-custom isEXCEL" type="button"><svg height="60px" width="60px" version="1.1" id="Capa_1" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" 
	 viewBox="0 0 56 56" xml:space="preserve">
<g>
	<path style="fill:#E9E9E0;" d="M36.985,0H7.963C7.155,0,6.5,0.655,6.5,1.926V55c0,0.345,0.655,1,1.463,1h40.074
		c0.808,0,1.463-0.655,1.463-1V12.978c0-0.696-0.093-0.92-0.257-1.085L37.607,0.257C37.442,0.093,37.218,0,36.985,0z"/>
	<polygon style="fill:#D9D7CA;" points="37.5,0.151 37.5,12 49.349,12 	"/>
	<path style="fill:#91CDA0;" d="M48.037,56H7.963C7.155,56,6.5,55.345,6.5,54.537V39h43v15.537C49.5,55.345,48.845,56,48.037,56z"/>
	<g>
		<path style="fill:#FFFFFF;" d="M20.379,48.105L22.936,53h-1.9l-1.6-3.801h-0.137L17.576,53h-1.9l2.557-4.895l-2.721-5.182h1.873
			l1.777,4.102h0.137l1.928-4.102H23.1L20.379,48.105z"/>
		<path style="fill:#FFFFFF;" d="M27.037,42.924v8.832h4.635V53h-6.303V42.924H27.037z"/>
		<path style="fill:#FFFFFF;" d="M39.041,50.238c0,0.364-0.075,0.718-0.226,1.06S38.453,51.94,38.18,52.2s-0.611,0.467-1.012,0.622
			c-0.401,0.155-0.857,0.232-1.367,0.232c-0.219,0-0.444-0.012-0.677-0.034s-0.467-0.062-0.704-0.116
			c-0.237-0.055-0.463-0.13-0.677-0.226c-0.214-0.096-0.399-0.212-0.554-0.349l0.287-1.176c0.127,0.073,0.289,0.144,0.485,0.212
			c0.196,0.068,0.398,0.132,0.608,0.191c0.209,0.06,0.419,0.107,0.629,0.144c0.209,0.036,0.405,0.055,0.588,0.055
			c0.556,0,0.982-0.13,1.278-0.39c0.296-0.26,0.444-0.645,0.444-1.155c0-0.31-0.105-0.574-0.314-0.793
			c-0.21-0.219-0.472-0.417-0.786-0.595s-0.654-0.355-1.019-0.533c-0.365-0.178-0.707-0.388-1.025-0.629
			c-0.319-0.241-0.583-0.526-0.793-0.854c-0.21-0.328-0.314-0.738-0.314-1.23c0-0.446,0.082-0.843,0.246-1.189
			s0.385-0.641,0.663-0.882c0.278-0.241,0.602-0.426,0.971-0.554s0.759-0.191,1.169-0.191c0.419,0,0.843,0.039,1.271,0.116
			c0.428,0.077,0.774,0.203,1.039,0.376c-0.055,0.118-0.119,0.248-0.191,0.39c-0.073,0.142-0.142,0.273-0.205,0.396
			c-0.064,0.123-0.119,0.226-0.164,0.308c-0.046,0.082-0.073,0.128-0.082,0.137c-0.055-0.027-0.116-0.063-0.185-0.109
			s-0.167-0.091-0.294-0.137c-0.128-0.046-0.296-0.077-0.506-0.096c-0.21-0.019-0.479-0.014-0.807,0.014
			c-0.183,0.019-0.355,0.07-0.52,0.157s-0.31,0.193-0.438,0.321c-0.128,0.128-0.228,0.271-0.301,0.431
			c-0.073,0.159-0.109,0.313-0.109,0.458c0,0.364,0.104,0.658,0.314,0.882c0.209,0.224,0.469,0.419,0.779,0.588
			c0.31,0.169,0.647,0.333,1.012,0.492c0.364,0.159,0.704,0.354,1.019,0.581s0.576,0.513,0.786,0.854
			C38.936,49.261,39.041,49.7,39.041,50.238z"/>
	</g>
	<path style="fill:#C8BDB8;" d="M23.5,16v-4h-12v4v2v2v2v2v2v2v2v4h10h2h21v-4v-2v-2v-2v-2v-2v-4H23.5z M13.5,14h8v2h-8V14z
		 M13.5,18h8v2h-8V18z M13.5,22h8v2h-8V22z M13.5,26h8v2h-8V26z M21.5,32h-8v-2h8V32z M42.5,32h-19v-2h19V32z M42.5,28h-19v-2h19V28
		z M42.5,24h-19v-2h19V24z M23.5,20v-2h19v2H23.5z"/>
</g>
</svg></button>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
											<!-- Modal -->
					<div id="popup_alerta" style="display:none;">
						<div class="modal fade show d-flex align-items-center justify-content-center bg-secondary bg-opacity-75"
							style="display: block;">
							<div class="modal-dialog modal-lg modal-dialog-centered">
								<div class="modal-content p-3">
									<div class="modal-body">
										<p class="mb-1">Cancelamento da Demonstração Financeira</p>
										<div class="d-flex justify-content-center gap-5 mt-2 align-items-center">
											<p class="m-0">Pretende cancelar a DF?</p>
											<div>
												<button class="px-4 py-1" formaction="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0" name="btAceitaCriarDF" value="execute" id="btAceitar" type="submit">Sim</button>
												<button class="px-4 py-1" name="btRejeita" id="btRejeitar" type="button">Não</button>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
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
				<script src="../js/RA6490.js"></script>
				<script>
				$(document).ready(function() {
					$('.bal-input-1').prop('disabled',true);
					$('.bal-input-2').prop('disabled',true);
					$('.bal-input-3').prop('disabled',true);
				});
				</script>
					</body>


				</html>