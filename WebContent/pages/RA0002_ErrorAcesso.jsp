<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>
<%@ page import="com.via.app.arq.Sessao"%>
<%@ page import="java.lang.String"%>

<head>

		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<meta charset="UTF-8">
		<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
		<title>BIM Rating</title>
		<link rel="shortcut icon" href="./img/favicon.ico">
	
		<!-- Style Sheet  -->
 		<link rel="stylesheet" type="text/css" href="./css/bootstrap.min.css"> 
        <link rel="stylesheet" type="text/css" href="./css/main.css">
		<link rel="stylesheet" type="text/css" href="./css/responsive.css">

		<!-- Common Scripts -->

			

	
</head>
	
  <body class="demo_body home">
    <%      
    Sessao authenticado = (Sessao) session.getAttribute("Login");

    %>
<div class="main col-sm-11 ">
      <div class="main col-sm-9  mt-5 client_info custom-border-top d-none ">
        <h3 class="m-2 float-none">Bem vindo ao Rating</h3>
		<img class="bg-logo" src="../img/svg/BIM-bg-logo.svg" alt=""> 
		<div id="popup_alerta">
						<div class="modal fade show d-flex align-items-center justify-content-center bg-secondary bg-opacity-75"
							style="display: block;">
							<div class="modal-dialog modal-lg modal-dialog-centered">
								<div class="modal-content p-3">
									<div class="modal-body">
										<p class="mb-1">Não foi possivel aceder ou encontrar a pagina!</p>
										<div class="d-flex justify-content-center gap-5 mt-2 align-items-center">
											<p class="m-0">
											<svg xmlns="http://www.w3.org/2000/svg" height="100px" viewBox="0 -960 960 960" width="100px" fill="tomato"><path d="M480-280q17 0 28.5-11.5T520-320q0-17-11.5-28.5T480-360q-17 0-28.5 11.5T440-320q0 17 11.5 28.5T480-280Zm-40-160h80v-240h-80v240ZM330-120 120-330v-300l210-210h300l210 210v300L630-120H330Zm34-80h232l164-164v-232L596-760H364L200-596v232l164 164Zm116-280Z"/></svg>
												Codigo de Status: <%=authenticado != null ? authenticado.getCobolStatus() : "" %> 											
											</p>
											<p class="m-0">
												Codigo de Erro: <%=authenticado != null ? authenticado.getErroCode() : "" %>
											</p>
											<p class="m-0">
												Mensagem: : <%=authenticado != null ? authenticado.getMsgErro() : "Mensagem: Não foi possivel aceder a pagina pretendia por favor tente mais tarde ou entre em contacto com a equipa de suporte." %>
											</p>
											<div>
											<form action="./RA1010" method='Get'>
												<button class="px-4 py-1" type="submit" name="btAceitaCriarAss" value="execute" id="btAceitaCriarAss" >Tentar novo Login</button>
											</form>
											</div>
										</div>
									</div>
								</div>
							</div>
				</div>
	</div>
	</div>
 </div>
   </body>