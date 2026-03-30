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
					<!-- <jsp:include page="Notification.jsp"/> -->

					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info search col-md-12  mb-3">

								<h3 class="m-3 mb-5"> Pedido de Mapa </h3>


								<div class="col-md-12  mb-5 client_info">

									<div class="col-md-12 d-flex ">
										<div class="col-md-5  mb-5 ">
											<div style="border-right: 4px solid black; border-radius: 0 15px;">
												<label>Pesquisa por Nome ou CIF:</label>
												<input type="search" name="CIF_CLIENT" class="col-md-2 " maxlength="12"
													style="float: initial" placeholder="000000" />
											</div>
											<div style="border-right: 4px solid black;">
												<label>Clientes com o Modelo Rating:</label>
												<input type="search" name="CIF_CLIENT" class="col-md-2 " maxlength="12"
													style="float: initial" placeholder="000000" />
											</div>
											<div style="border-right: 4px solid black; border-radius: 0 0 15px;">
												<label>Clientes com Cálculo a partir de:</label>
												<input type="search" name="CIF_CLIENT" class="col-md-2 " maxlength="12"
													style="float: initial" placeholder="000000" /><span>(máx. 5
													anos)</span>
											</div>
											<div>
												<label>Clientes TRIAD a partir de:</label>
												<input type="search" name="CIF_CLIENT" class="col-md-2 " maxlength="12"
													style="float: initial" placeholder="000000" /><span>(máx. 5
													anos)</span>
											</div>
										</div>
										<div class="col-md-4  mb-5 ">
											<h2>Cumulativos</h2>
										</div>
									</div>

									<div class="col-md-5 d-flex mb-3 ">
										<button class="btn btn-white">Calcular GR</button>

									</div>
								</div>

								<jsp:include page="VoltarInicio.jsp" />
							</div>


					</body>


				</html>