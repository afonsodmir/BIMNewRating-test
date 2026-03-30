<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>
<%@ page import="com.via.app.arq.Sessao"%>
<%@ page import="java.lang.String"%>

<jsp:include page="Imports.jsp" />  

	
  <body class="demo_body home">
    <%      
    Sessao authenticado = (Sessao) session.getAttribute("Login");

    %>
    <div class="main col-sm-11 client_info p-5 d-block custom-border-top" >
      <svg xmlns="http://www.w3.org/2000/svg" height="100px" viewBox="0 -960 960 960" width="100px" fill="tomato"><path d="M480-280q17 0 28.5-11.5T520-320q0-17-11.5-28.5T480-360q-17 0-28.5 11.5T440-320q0 17 11.5 28.5T480-280Zm-40-160h80v-240h-80v240ZM330-120 120-330v-300l210-210h300l210 210v300L630-120H330Zm34-80h232l164-164v-232L596-760H364L200-596v232l164 164Zm116-280Z"/></svg>
      <h1>Erro Na plataforma</h1>
      <h3 class="erroLogin">Codigo de Status: <%=authenticado.getCobolStatus() %>  </h3><br>
      <h3 class="erroLogin"> Codigo de Erro: <%=authenticado.getErroCode() %></h3><br>
      <%    if(authenticado.getMsgErro() == null || authenticado.getMsgErro().trim().isEmpty()){ %>
      <h3 class="erroLogin"> Mensagem: Não possivel efetuar login</h3><br>
        <% } else { %>
      <h3 class="erroLogin"> Mensagem: <%=authenticado.getMsgErro() %></h3><br>
          <%  } %>

          



   </div>
        <div class="col-sm-12 client_info  custom-border-top">
		<form action="../RA1010" 
			method='Get'>
            <button type="submit" class="btn btn-white col-sm-2  inicio" name="btt_execute_inicio" value="Inicio">
            Tentar novo Login
          </button>
			</form>
        </div>  

  </body>
  <script src="../js/Home.js"></script>
 
