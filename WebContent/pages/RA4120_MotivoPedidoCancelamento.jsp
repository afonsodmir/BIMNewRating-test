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

	RA412Response ra412Response = (RA412Response) session.getAttribute("RA412Response");

	%>
					<body class="demo_body">
						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12  mt-6">

								<h3 class="m-3"> Motivo de Pedido de Cancelamento</h3>

									<div class="col-md-12 row mb-5 ">
										<div class="col-lg-2 col-md-5 d-flex mb-1">
											<label>ID Cálculo Grau de Risco:</label>
											<input type="search" name="CIF_CLIENT" class="col-lg-4 col-md-5 " maxlength="12"
											style="float: initial" value="<%=ra412Response.getRA412Output().getIDGR() %>" disabled />
										</div>
										
									<div class="col-md-12 mb-5 justify-content-between">
										<label for=""> Motivo: </label>
										<textarea name="" class="min-height" id="" disabled><%=ra412Response.getRA412Output().getCOMENTARIO() %></textarea>
									</div>
							</div>
						<jsp:include page="VoltarInicio.jsp" />					
						</div>
					</div>
					</body>