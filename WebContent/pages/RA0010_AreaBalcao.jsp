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
  <body class="demo_body inicial">
    <div class="main col-sm-11">
         <%
      RA109Response ra109Response = (RA109Response) session.getAttribute("RA109Response");
      if(ra109Response == null){
        ra109Response = new RA109Response();
      }
      %>
		<div class="client_info  col-md-12 mt-6 pt-5  custom-border-top p-3" >
       			<form action="../RA0010" id='form_RA0010'
						method='Post'>
				<h3 class="m-3"> Área do Balcão </h3>
				<div class="col-md-12 d-flex mb-5 mt-5">
					<div class="col-md-6 col-lg-3 d-flex ">
					<label>CIF:</label>
					<input type="search" name="CLI-CIF" class="col-md-6 " maxlength="12" style="float: initial" placeholder="CIF" />
					</div>	
				</div>
				
				<div class="col-md-12 mt-5 mb-5">		
          <%  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){  %>
					<button type='submit' class=" btn btn-white  w-auto"  style="float:none;" name="btt_execute" value="listClients">
						Lista de Exercícios Fiscais
					</button>
            <%  } else if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){  %>
					<button type='submit' class=" btn btn-white  w-auto"  style="float:none;" name="btt_execute" value="listClients" disabled>
						Lista de Exercícios Fiscais
					</button>
            <%  } %>				

					
				
				</div>
			</form>	
				

	<jsp:include page="VoltarInicio.jsp" />			
			</div>
	</div>		

  </body>
  
 
</html>
