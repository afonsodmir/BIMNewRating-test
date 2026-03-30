<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
	<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
	<%@ page import="java.lang.String,java.util.ArrayList, java.util.HashMap,java.util.LinkedHashMap"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Response"%>
	<%@ page import="com.via.app.ws.message.responses.RA189Occurs"%>
	<%@ page import="com.via.app.ws.message.responses.*"%>
	<%@ page import="java.util.List"%>
	<%@ page import="com.via.app.*"%>
	
	<div class="col-sm-12 bal-table hide d-none">
		<table style="width: 100%">
			<tbody>
				<c:forEach var="item" items="${RM190Output}">
					<tr class="balanco-row" data-id-campo="${item.IDCAMPO}">
						<c:choose>
							<c:when test="${item.TIPO == '1'}">
								<td></td>
								<td><h3>${item.DESCRICAO}</h3></td>
							</c:when>
							<c:when test="${item.TIPO == '2'}">
								<td></td>
								<td><h5>${item.DESCRICAO}</h5></td>
							</c:when>
							<c:when test="${item.TIPO == '3'}">
								<th>${item.ALINEA}</th>
								<th>${item.DESCRICAO}</th>
							</c:when>
							<c:when test="${item.TIPO == '4'}">
								<td><b>${item.ALINEA}</b></td>
								<td><b>${item.DESCRICAO}</b></td>
							</c:when>
							<c:when test="${item.TIPO == '5'}">
								<td>${item.ALINEA}</td>
								<td>${item.DESCRICAO}</td>
							</c:when>
							<c:when test="${item.TIPO == '6'}">
								<td><b>${item.ALINEA}</b></td>
								<td><b>${item.DESCRICAO}</b></td>
							</c:when>
						</c:choose>
						<c:choose>
							<c:when test="${item.TIPO == '3'}">
								<th>${item.LABELCOL1}</th>
								<th>${item.LABELCOL2}</th>
								<th>${item.LABELCOL3}</th>
							</c:when>
							<c:otherwise>
								<td><c:if test="${item.COL1VISIVEL == 'S' || item.COL1VISIVEL == 'O' || item.COL1VISIVEL == 'B'}">
										<input value="${item.VALCOL1}" class="bal-input-1" maxlength="22" ${item.COL1VISIVEL == 'B' || RM108Output.ESTADOBALANCO == 'S' ? 'disabled' : ''} ${item.COL1VISIVEL == 'O' ? 'required' : ''} />
									</c:if></td>
								<td><c:if test="${item.COL2VISIVEL == 'S' || item.COL2VISIVEL == 'O' || item.COL2VISIVEL == 'B'}">
										<input value="${item.VALCOL2}" class="bal-input-2" maxlength="22" ${item.COL2VISIVEL == 'B' || RM108Output.ESTADOBALANCO == 'S' ? 'disabled' : ''} ${item.COL2VISIVEL == 'O' ? 'required' : ''} />
									</c:if></td>
								<td><c:if test="${item.COL3VISIVEL == 'S' || item.COL3VISIVEL == 'O' || item.COL3VISIVEL == 'B'}">
										<input value="${item.VALCOL3}" class="bal-input-3" maxlength="22" ${item.COL3VISIVEL == 'B' || RM108Output.ESTADOBALANCO == 'S' ? 'disabled' : ''} ${item.COL3VISIVEL == 'O' ? 'required' : ''} />
									</c:if></td>
							</c:otherwise>
						</c:choose>
						<td class="d-none">${item }</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>