<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ page import="java.util.List" %>

		<%@ page import="com.via.app.*" %>
			<%@ page import="java.lang.String" %>

				<jsp:include page="Imports.jsp" />
				<jsp:include page="Header.jsp" />
				<jsp:include page="Loading.jsp" />
				<%
				RA889Response ra889Response = (RA889Response) session.getAttribute("RA889Response");
				if(ra889Response == null){
				  ra889Response = new RA889Response();
				}
				%>	

				<html>

				<body>
					<jsp:include page="Notification.jsp" />

					<body class="demo_body">
						<jsp:include page="Menu.jsp" />

						<div class="main col-sm-11">

							<div class="client_info custom-border-top col-md-12  mt-6">

								<h3 class="m-3"> Detalhes de dados Estatísticos </h3>

								<div class="col-md-12 d-flex mb-5 justify-content-between">
									<div class="col-md-6 justify-content-start">
										<label>Data dos Dados Estatísticos:</label>
										<input type="text" name="CIF_CLIENT" class="col-lg-2 colmd-2" maxlength="12"
											style="float: initial"  value= "<%= ra889Response.getRA889Output() != null  ? ra889Response.getRA889Output().getIDGR() : "" %>" disabled />
									</div>
									<div class="col-md-6 justify-content-end">
										<label>ID Calcúlo Grau de Risco:</label>
										<input type="text" name="CIF_CLIENT" class="col-lg-1 col-md-2 " maxlength="12"
											style="float: initial" value= "<%= ra889Response.getRA889Output() != null  ? ra889Response.getRA889Output().getIDGR() : "" %>" disabled />
									</div>
								</div>

								<div class="col-md-12 mt-5 mb-5">
									<table class="col-md-12 table " id="">

										<tbody>

											<%	
											if (ra889Response !=null){ 
											   int countValOccur = 0;
											   for (RA889Occurs occurs : ra889Response.getRA889ListOccurs()) { 
												   out.println("<tr>");
													   out.println("<td>"+occurs.CHECKPOINT()+"</td>");
													   out.println("<td>"+occurs.VALIDADO()+"</td>");
												   out.println("</tr>");
											   }
										   }
									   %>	
											



										</tbody>
									</table>


								</div>
							</div>
						</div>	
						<ul class="pagination">
							<%
							boolean first_page = false;
							boolean next_page = false;
							if( session.getAttribute("RA889BeginPage") != null) 
							 first_page = (boolean) session.getAttribute("RA889BeginPage");
							if( session.getAttribute("RA889NextPage") != null)  
							 next_page = (boolean) session.getAttribute("RA889NextPage");
							%>
							<% if(first_page) { %>
							<li class="paginate_button page-item previous" id="first_page_RA8890"><a class="page-link"> &#10094;
								</a></li>
							<%} if (next_page){ %>
							<li class="paginate_button page-item next" id="next_page_RA8890"><a class="page-link">&#x276F;</a></li>
							<%} %>
						</ul>
								<jsp:include page="VoltarInicio.jsp" />

					</body>

					

				</html>