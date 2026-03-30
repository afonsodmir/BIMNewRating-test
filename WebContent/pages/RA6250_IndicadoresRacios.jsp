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
  <body class="demo_body">
  <jsp:include page="Menu.jsp" /> 
  	<%
	RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
    if(ra109Response==null){ 
	  ra109Response=new RA109Response(); 
	}
	RA625Response ra625Response = (RA625Response) session.getAttribute("RA625Response");
	if(ra625Response == null){
	  ra625Response = new RA625Response();
	}
	%>
				<div class="main col-sm-11 mt-5 flex-column">

					<div class="d-flex second-main-block table-client-data">
						<div class="d-flex labels-container-flex-column mobile-input">
							<div class="d-flex flex-row my-1">
								<label>Exercício Fiscal:</label>
								<input type="search" name="CIF_CLIENT" class="mobile-input maxw-8" maxlength="12" style="float: initial"  value="<%=ra625Response.getRA625Output().getEXERCICIO() %>" disabled  />
							</div>
							<div class="d-flex flex-row my-1">
								<label>Versão DF:</label>
								<input type="search" name="CIF_CLIENT" class="mobile-input maxw-5" maxlength="12" style="float: initial"  value="<%=ra625Response.getRA625Output().getVERSAO() %>" disabled  />
							</div>
						</div>
						<div class="d-flex labels-container-flex-column mobile-input">
							<div class="d-flex flex-row my-1">
								<label>DF Fechada a:</label>
								<input type="search" name="CIF_CLIENT" class="mobile-input maxw-8" maxlength="12" style="float: initial"  value="<%=ra625Response.getRA625Output().getDTFECHO() %>" disabled />
							</div>
							<div class="d-flex flex-row my-1">
								<label>DF Aprovada a:</label>
								<input type="search" name="CIF_CLIENT" class=" mobile-input maxw-8" maxlength="12" style="float: initial" value="<%=ra625Response.getRA625Output().getDTAPROV() %>" disabled  />
							</div>
						</div>

					</div>

					<div class="client_info mt-3 search table-client-data mb-5 d-flex flex-column">

						<div class="labels-container-flex-column d-flex justify-content-between align-items-center">
							<h3 class="m-3"> Indicadores e Rácios </h3>


						</div>


						<div class="col-md-12 mt-5 mb-5 overflow-table-list">
							<table class="custom-w-100 tablesorter" id="doc-tablesort">
								<thead>
									<th></th>
									<th></th>
								</thead>
								<tbody>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR001() %></td>
										<td><%=ra625Response.getRA625Output().getIDR002() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR003() %></td>
										<td><%=ra625Response.getRA625Output().getIDR004() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR005() %></td>
										<td><%=ra625Response.getRA625Output().getIDR006() %></td>
									</tr>									
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR007() %></td>
										<td><%=ra625Response.getRA625Output().getIDR008() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR009() %></td>
										<td><%=ra625Response.getRA625Output().getIDR010() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR011() %></td>
										<td><%=ra625Response.getRA625Output().getIDR012() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR013() %></td>
										<td><%=ra625Response.getRA625Output().getIDR014() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR015() %></td>
										<td><%=ra625Response.getRA625Output().getIDR016() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR017() %></td>
										<td><%=ra625Response.getRA625Output().getIDR018() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR019() %></td>
										<td><%=ra625Response.getRA625Output().getIDR020() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR021() %></td>
										<td><%=ra625Response.getRA625Output().getIDR022() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR023() %></td>
										<td><%=ra625Response.getRA625Output().getIDR024() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR025() %></td>
										<td><%=ra625Response.getRA625Output().getIDR026() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR027() %></td>
										<td><%=ra625Response.getRA625Output().getIDR028() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR029() %></td>
										<td><%=ra625Response.getRA625Output().getIDR030() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR031() %></td>
										<td><%=ra625Response.getRA625Output().getIDR032() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR033() %></td>
										<td><%=ra625Response.getRA625Output().getIDR034() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR035() %></td>
										<td><%=ra625Response.getRA625Output().getIDR036() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR037() %></td>
										<td><%=ra625Response.getRA625Output().getIDR038() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR039() %></td>
										<td><%=ra625Response.getRA625Output().getIDR040() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR041() %></td>
										<td><%=ra625Response.getRA625Output().getIDR042() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR043() %></td>
										<td><%=ra625Response.getRA625Output().getIDR044() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR045() %></td>
										<td><%=ra625Response.getRA625Output().getIDR046() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR047() %></td>
										<td><%=ra625Response.getRA625Output().getIDR048() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR049() %></td>
										<td><%=ra625Response.getRA625Output().getIDR050() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR051() %></td>
										<td><%=ra625Response.getRA625Output().getIDR052() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR053() %></td>
										<td><%=ra625Response.getRA625Output().getIDR054() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR055() %></td>
										<td><%=ra625Response.getRA625Output().getIDR056() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR057() %></td>
										<td><%=ra625Response.getRA625Output().getIDR058() %></td>
									</tr>
									<tr>
										<td><%=ra625Response.getRA625Output().getIDR059() %></td>
										<td></td>
									</tr>

								</tbody>
							</table>
							<div class="mt-3 d-flex justify-content-end">
															<form class="formIdCliente"  method="Get" >
								<% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                                %>
								<button class="btn btn-white float-right" formaction="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0" type="submit">Export Excel</button>
                                <% }else if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                  %>
								<button class="btn btn-white float-right " type="submit" button >Export Excel</button>
                                  <% } %>
							</form>
							</div>
						</div>

					</div>
				</div>
				<jsp:include page="VoltarInicio.jsp" />
			</body>