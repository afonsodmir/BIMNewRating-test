<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.util.List" %>

	<%@ page import="com.via.app.*" %>
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.requests.RA209RequestHeader"%>
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="com.via.app.ws.message.requests.*"%>	
	<%@ page import="java.util.List"%>
			<jsp:include page="Imports.jsp" />
			<jsp:include page="Header.jsp" />
			<jsp:include page="Loading.jsp" />
			<jsp:include page="Menu.jsp" />
			<jsp:include page="Notification.jsp" />
			<%
			RA209RequestHeader ra209RequestHeader = (RA209RequestHeader) session.getAttribute("RA209RequestHeader");
			if(ra209RequestHeader == null){
				ra209RequestHeader = new RA209RequestHeader();

			}

			%>
			<body class="demo_body pesquisa_cli ">

    <div class="main col-sm-11 pt-4">
   
		<div class="client_info search table-client-data col-md-12  mb-5">

					<form action="../RA2090" id='form_RA209_PesquisaCliente'
						method='Post'>
						<div class="d-flex flex-row gap-3 flex-wrap">
							<div class="">
							<label for="NOME_CLIENT">Nome:</label>
							<% if(ra209RequestHeader.getNOME().isEmpty()){ %>
							<input type="search" name="NOME_CLIENT" class="" maxlength="50"
								style="float: initial" placeholder="nome do cliente" />
								<%  } else {%>
									<input type="text" name="NOME_CLIENT" class="" maxlength="50"
									style="float: initial" placeholder="Nome do Cliente"  value="<%=ra209RequestHeader.getNOME() %>"  />
									<%  } %>
							</div>	
							<div class="">
							<label for="CIF_CLIENT">CIF:</label>

							<% if(ra209RequestHeader.getCIF().isEmpty()){ %>
							<input type="number" name="CIF_CLIENT" class=""  maxlength="10"
								style="float: initial" placeholder="CIF" />
								<%  } else {%>
									<input type="number" name="CIF_CLIENT" class="" maxlength="10"
									style="float: initial" placeholder="CIF" value="<%=ra209RequestHeader.getCIF()%>" />
									<%  } %>
							</div>
							<div class="">		
							<label for="NUIT_CLIENT">NUIT:</label>
							<% if(ra209RequestHeader.getNUIT().isEmpty()){ %>
							<input type="number" name="NUIT_CLIENT" class="" maxlength="10"
								style="float: initial" placeholder="NUIT"   />													
								<%  } else {%>
									<input type="number" name="NUIT_CLIENT" class="" maxlength="10"
									style="float: initial" placeholder="NUIT"  value="<%=ra209RequestHeader.getNUIT()%>" />

									<%  } %>

							</div>
							
							<div class="">	
																<label>Actividades ROFF:</label>
									<select  name="SELECT_ACTIVIROFF"  class=""  maxlength="12"
											style="float: initial" >
											<% RA189Response ra209Listbox = (RA189Response) session.getAttribute("RA209Listbox");
											 if (ra209Listbox !=null){ 
												for (RA189Occurs occurs : ra209Listbox.getRA189ListOccurs()) 
												{ 
											
													if(ra209RequestHeader != null && ra209RequestHeader.getACTIVIDADES().trim().contentEquals(occurs.getCAMPO().trim())){
																	out.println("<option value=\""+occurs.getCAMPO()+"\" selected >"+occurs.getDESCRITIVO()+"</option>");
																}
																else{
																	out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
																}

																
												}
											 }
												%>	
									</select>
																<button type='submit' style="margin-left: 1rem;" class="cli-search  w-auto"  name="btt_execute">
								<svg version="1.1" id="search-icon" xmlns="http://www.w3.org/2000/svg"
									xmlns:xlink="http://www.w3.org/1999/xlink" x="0px" y="0px"
									viewBox="0 0 118.783 118.783" style="enable-background: new 0 0 118.783 118.783"
									xml:space="preserve">
									<g>
										<path
											d="M115.97,101.597L88.661,74.286c4.64-7.387,7.333-16.118,7.333-25.488c0-26.509-21.49-47.996-47.998-47.996		S0,22.289,0,48.798c0,26.51,21.487,47.995,47.996,47.995c10.197,0,19.642-3.188,27.414-8.605l26.984,26.986		c1.875,1.873,4.333,2.806,6.788,2.806c2.458,0,4.913-0.933,6.791-2.806C119.72,111.423,119.72,105.347,115.97,101.597z		 M47.996,81.243c-17.917,0-32.443-14.525-32.443-32.443s14.526-32.444,32.443-32.444c17.918,0,32.443,14.526,32.443,32.444		S65.914,81.243,47.996,81.243z" />
									</g>
								</svg>
							</button>	
							</div>
							
	
						</div>
		

					</form>
					</br>
					</br>
				<jsp:include page="RA2090_Listaclientes.jsp" />
				<jsp:include page="VoltarInicio.jsp" />
								</div>
								</div>
		</body>
				