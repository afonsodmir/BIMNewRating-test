<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.util.List" %>

		<%@ page import="com.via.app.*" %>
			<%@ page import="java.lang.String" %>

				<jsp:include page="Imports.jsp" />
				<jsp:include page="Header.jsp" />
				<jsp:include page="Loading.jsp" />

				<html>

				<body>
					 <jsp:include page="Notification.jsp"/> 

					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info col-md-12  custom-border-top mt-6">

								<h3 class="m-3"> Devolução de Documentos do Exercicio ao Balcão</h3>

								<div class="col-sm-6 col-lg-4">
										<label>Ano do Exercicio/Versão:</label>
										<input type="search" name="CIF_CLIENT" class="col-sm-5 col-lg-3" maxlength="12"
											style="float: initial" placeholder="0000/00" />
								</div>			
								<div class="col-md-12  mb-5 client_info">
									<h2 class="mb-5"><b>Devolução de Documentos ao Balcão</b></h2>
									<div class="col-md-12 d-flex mb-3 ">
										<label>Motivo:</label>
										<input type="search" name="CIF_CLIENT" class="col-md-4 " maxlength="12"
											style="float: initial" placeholder="Motivo de devolução" />
										
									</div>

									<div class="col-md-12 d-flex mb-5 justify-content-between">
										<textarea name="" class="min-height" id="" placeholder="Justifique o parecer da operação (preenchimento obrigatório)"></textarea>
									</div>
									
									<div class="col-md-5 d-flex mb-5 ">
										<button class="btn btn-white">Devolver Documentos</button>
										<button class="btn btn-white">Cancelar</button>
									</div>
								</div>

								
							</div>
						</div>	
							<jsp:include page="VoltarInicio.jsp" />

					</body>


				</html>