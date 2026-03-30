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

							<div class="client_info  custom-border-top col-md-12  mt-6">

								<h3 class="m-3 mb-3"> Carregamento de Demonstração Financeira (Provisória)
								</h3>


								<div class="col-md-12">


									<div class="col-md-12 mt-5  mb-5 ">

										<div class="col-md-12 row mb-5 ">
											<div class="col-lg-3 col-md-6 d-flex mb-1">
												<label>Ano:</label>
												<input type="search" name="CIF_CLIENT" class="w-auto " maxlength="12"
												style="float: initial" placeholder="0000" />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">	
												<label>Versão:</label>
												<input type="search" name="CIF_CLIENT" class="
												 " maxlength="12"
												style="float: initial" placeholder="00" />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">
												<label>Template:</label>
												<input type="search" name="CIF_CLIENT" class="w-auto " maxlength="12"
												style="float: initial" placeholder="NIRF" />
											</div>
											<div class="col-lg-3 col-md-6  d-flex mb-1">
												<label>Estado:</label>
												<input type="search" name="CIF_CLIENT" class="w-auto  " maxlength="12"
												style="float: initial" placeholder="Aberto" />
											</div>

										</div>


										<div class="col-md-12 justify-content-between row mb-5 ">
											<div class="col-sm-7  col-lg-3 d-flex mb-5 ">
												<input type="file"  class="d-none">
												<button class="btn w-100 btn-white">Upload Temlate
													<svg xmlns="http://www.w3.org/2000/svg" height="24px"
														viewBox="0 -960 960 960" width="24px" fill="#000000">
														<path
															d="M440-320v-326L336-542l-56-58 200-200 200 200-56 58-104-104v326h-80ZM240-160q-33 0-56.5-23.5T160-240v-120h80v120h480v-120h80v120q0 33-23.5 56.5T720-160H240Z" />
													</svg>
												</button>
												

											</div>
											<div class="col-lg-4 col-sm-7 d-flex mb-5 ">

												<label class="float-right">Status Balanço: </label>
												<select class="col-md-8" name="ANALISTA_CLIENTE" id="">
													<option value="">Activo Bruto >= Amortizações </option>
													<option value="">Activo Bruto Positivo</option>
												</select>


											</div>



											<div class="col-lg-3 col-sm-6 d-flex  ">
												<button class="btn btn-white">Validar </button>
												<button class="btn btn-white">Guardar</button>
												<button class="btn btn-white">Fechar</button>

											</div>



										</div>

										<div class="col-md-12 client_info mt-5  mb-5">

											<h3>Template Balanço </h3>

										</div>
									</div>
							</div>
						</div>	
						</div>
									<jsp:include page="VoltarInicio.jsp" />

					</body>


				</html>