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

RA233Response ra233Response = (RA233Response) session.getAttribute("RA233Response");
if(ra233Response == null){
  ra233Response = new RA233Response();
}
%>					

		  <body class="demo_body">
		  <jsp:include page="Menu.jsp" /> 
<div class="main col-sm-11">
   
		<div class="client_info search col-md-12  mb-5">
					<form action="../RA2330" 
						method='Post'>

								<h3 class="m-3 mt-3 mb-5"> Alterar Analista Responsável pelo Cliente Rating</h3>

								
								<div class="col-md-8  mb-5 ">



									<div class="col-md-12 d-flex mb-5 ">
										<label>Responsável Actual:</label>
										<input  name="ANALISTA_ACT" class="col-md-6 col-lg-4 " maxlength="12" value="<%=ra233Response.getRA233Output().getXNUC() %>"  disabled>
											
									
									</div>
								
									<div class="col-md-12 d-flex mb-5 ">
										<label>Novo Responsável:</label>
										<select  name="SELECT_ANALISTA_233" class="col-md-6 col-lg-4 " maxlength="12"
											style="float: initial" placeholder="Analista -1234" >
																	<% 
						RA189Response ra233Listbox = (RA189Response) session.getAttribute("ra233Listbox");
						 if (ra233Listbox !=null){ 
							for (RA189Occurs occurs : ra233Listbox.getRA189ListOccurs()) 
							{ 
											out.println("<option value=\""+occurs.getCAMPO()+"\">"+occurs.getDESCRITIVO()+"</option>");
							}
						 }
						out.println("</select>");
							%>			
									
									</div>

									
									<div class="col-lg-5 col-md-8 d-flex mb-3 ">
										<button class="btn btn-white" type='submit' >Assignar Analista</button>
									
									</div>
								</div>


							</form>
	  <jsp:include page="VoltarInicio.jsp" />
	</div>
</div>
  </body>
