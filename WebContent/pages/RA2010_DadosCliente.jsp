<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
  <%@ page import="java.util.List" %>

    <%@ page import="com.via.app.*" %>
      <%@ page import="java.lang.String" %>
        <%@ page import="com.via.app.ws.message.responses.*" %>
          <%@ page import="com.via.app.ws.message.responses.RA109Response" %>
            <%@ page import="com.via.app.ws.message.responses.RA109Occurs" %>
              <jsp:include page="Imports.jsp" />
              <jsp:include page="Header.jsp" />
              <jsp:include page="Loading.jsp" />
              <jsp:include page="Notification.jsp" />

              <% RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
                if(ra109Response==null){ ra109Response=new RA109Response(); } RA201Response
                ra201Response=(RA201Response) session.getAttribute("RA201Response"); if(ra201Response==null){
                ra201Response=new RA201Response(); } %>

                <body class="demo_body">
                  <jsp:include page="Menu.jsp" />

                  <div class="main col-sm-11 pt-5">

                    <div class="col-sm-12 client_info mt-6 custom-border-top">

                      <div class="col-sm-12 d-flex row">

                        <div class="col-sm-12">
                          <h3>Dados Actuais do Cliente</h3>

                        </div>

                        <div class="col-sm-12 col-md-12 mt-5 mb-5  d-flex justify-content-end ">
                          <form action="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0"
                            method='Get'>
                            <input type="hidden" name="FASTPATH" value="S" />
                            <% if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){
                              %>
                              <button class="btn btn-white justify-content-center  " type="submit" name="btt_execute"
                                value="Balanco"> Demonstrações Financeiras </button>
                              <% }else
                                if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){
                                %>
                                <button class="btn btn-white justify-content-center  " type="submit"
                                 name="btt_execute" value="Balanco" disabled> Demonstrações Financeiras </button>
                                <% } %>
                          </form>
                          <form action="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0"
                            method='Get'>
                            <input type="hidden" name="FASTPATH" value="S" />
                            <% if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("E")){
                              %>
                              <button class="btn btn-white justify-content-center  " type="submit" name="btt_execute"
                                value="RVA"> Relatório de Visita Anual </button>
                              <% }else
                                if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("D")){
                                %>
                                <button class="btn btn-white justify-content-center  " type="submit"
                                 name="btt_execute" value="RVA" disabled> Relatório de Visita Anual </button>
                                <% } %>
                          </form>
                          <form action="../<%=ra109Response.getRA109ListOccurs().get(4).getCREDIRECT() %>0"
                            method='Get'>
                            <input type="hidden" name="FASTPATH" value="S" />
                            <% if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("E")){
                              %>
                              <button class="btn btn-white justify-content-center " type="submit" name="btt_execute"
                                value="DocumentosPendentes"> Documentos Pendentes de Validação </button>
                              <% }else
                                if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("D")){
                                %>
                                <button class="btn btn-white justify-content-center " type="submit" name="btt_execute"
                                  value="DocumentosPendentes" disabled> Documentos Pendentes de Validação </button>
                                <% } %>
                          </form>
                        </div>
                      
                    </div>


                    <div class=" d-flex-column custom-border-thin pt-3 pb-3 row">
                      <div class=" col-md-12 col-lg-4 p-0 ">
                        <div class="d-flex mb-3 col-sm-12">
                          <label class="">Grupo Económico:</label><input class="w-100" type="text"
                            name="grupoecon-select" value="<%=ra201Response.getRA201Output().getGRUPOECON() %>"
                            disabled />
                        </div>
                        <div class="d-flex mb-3 col-sm-12   ">

                          <label>Classificação:</label><input class=" " type="text" name="class-select"
                            value="<%=ra201Response.getRA201Output().getCLASSIFIC() %>" disabled />
                        </div>

                        <div class="d-flex mb-3 col-sm-12  ">

                          <label>Sector de Actividade:</label><input class=" " type="text" name="sector-select"
                            value="<%=ra201Response.getRA201Output().getSECTOR() %>" disabled />
                        </div>




                      </div>
                      <div class=" col-md-12 col-lg-8  row">

                        <div class="d-flex   col-sm-12  ">
                          <div class="d-flex  col-md-4 mb-2 col-lg-4">
                            <label>Segmento ICBS:</label><input class="ml-auto" type="text" name="segm-select"
                              value="<%=ra201Response.getRA201Output().getSEGMICBS() %>" disabled />
                          </div>
                          <div class="d-flex mb-2  col-md-3 col-lg-3  ">
                            <label>CAE:</label><input class="w-100" type="text" name="cae-select"
                              value="<%=ra201Response.getRA201Output().getCAE() %>" disabled />
                          </div>

                          <div class="d-flex mb-2 col-md-5 col-lg-5 justify-content-end">
                            <label>Analista :</label><input class=" w-100" type="text" name="last-grupoecon-select"
                              value="<%=ra201Response.getRA201Output().getXNUCASSIG() %>" disabled />
                          </div>

                        </div>

                        <div class="d-flex   col-md-12  ">
                          <div class="d-flex  col-md-4 mb-2 col-lg-4">
                            <label>Segmento Rating:</label><input class="ml-auto" type="text" name="segm-select"
                              value="<%=ra201Response.getRA201Output().getSEGMRAT() %>" disabled />
                          </div>

                          <div class="d-flex  col-md-3 mb-2 col-lg-3">
                            <label>NUIT:</label><input class="w-100" type="text" name="last-grupoecon-select"
                              value="<%=ra201Response.getRA201Output().getNUIT() %>" disabled />
                          </div>

                          <div class="d-flex  col-md-5 mb-2 col-lg-5">
                            <label>Volume de Vendas:</label><input class="w-100 " type="text" name="cae-select" id="vendas"
                              value="<%=ra201Response.getRA201Output().getVOLVENDAS() %>" disabled />
                          </div>



                        </div>

                        <div class="d-flex   col-md-12  ">
                          <div class="d-flex  col-md-4 mb-2 col-lg-4">
                            <label>Data de abertura :</label><input class="ml-auto" type="text" name="segm-select"
                               value="<%=ra201Response.getRA201Output().getDTABERTURA() %>" disabled />
                          </div>
							
					<%	if(ra201Response.getRA201Output().getGalerta() != null && !ra201Response.getRA201Output().getGalerta().isEmpty()){ 	 %>
                          <div class="d-flex  col-md-3 mb-2 col-lg-3">
                            <label style="color:#d60064;font-weight: 900;"><%=ra201Response.getRA201Output().getGalerta()%></label>
                          </div>
					<%	} %>



                        </div>
						
                      </div>
                    </div>


                    <div class="d-flex-column row ">
                      <div class="col-md-12 col-lg-7 custom-border-thin mb-0 pb-1 pt-3">
                        <div class="d-flex mb-2  row ">
                          <div class="d-flex mb-2">
                            <label>Modelo de Rating Vigente:</label><input class="w-50 " type="text"
                              name="grupoecon-select" value="<%=ra201Response.getRA201Output().getGMODRAT() %>"
                              disabled />
                          </div>
 

                        </div>
                        <div class="d-flex mb-2  row ">
                          <div class="d-flex  col-lg-6">
                            <label>Data atribuição de Modelo:</label><input class="col-sm-5 ml-auto " type="text"
                              name="last-grupoecon-select" 
                              value="<%=ra201Response.getRA201Output().getDTMODRAT() %>" disabled />
                          </div>

                        </div>
                        <div class=" mb-2   ">
						<div class="d-flex  mb-2 row  ">
							<div class="d-flex mb-2 col-lg-4 col-md-6">
                            <label> Grau de Risco Processual:</label>
                      <%     if(ra201Response.getRA201Output().getDTALTRP().contentEquals("0001-01-01")){ %>
                            <input class="col-sm-3 " type="text" name="grupoecon-select" 
                              value="---" disabled />

                    <%       }else{   %>
                            <input class="col-sm-3 " type="text" name="grupoecon-select" 
                              value="<%=ra201Response.getRA201Output().getRP() %>" disabled />
                     <%      }        %>

                          </div> 
                          <div class="d-flex  col-lg-4 col-md-6">
                            <label>Alterado em:</label><input class="col-sm-5" type="text"
                              name="last-grupoecon-select" 
                              value="<%=ra201Response.getRA201Output().getDTALTRP() %>" disabled />
                          </div>
						</div>
                        </div>
					<div class="col-sm-6 d-flex panel">
            <label>Graus de Risco Aprovados:  </label>
						<div class="col-sm-2 p-0"><p class="y-risk-index"><%=ra201Response.getRA201Output().getANO1() %></p><p class="risk-index" style="color: cadetblue"><%=ra201Response.getRA201Output().getGR1() %></p></div>
						<div class="col-sm-2 p-0"><p class="y-risk-index"><%=ra201Response.getRA201Output().getANO2() %></p><p class="risk-index" style="color: cadetblue"><%=ra201Response.getRA201Output().getGR2() %></p></div>
						<div class="col-sm-2 p-0"><p class="y-risk-index"><%=ra201Response.getRA201Output().getANO3() %></p><p class="risk-index" style="color: cadetblue"><%=ra201Response.getRA201Output().getGR3() %></p></div>
					</div>
                      </div>

                      <div class="col-lg-5 col-md-12 pb-1 mb-0 custom-border-thin pt-3">
                        <div class="d-flex mb-2 row ">
                          <div class="d-flex ">
                            <label>Último Interface com alterações de Dados Estatísticos:</label><input
                              class="col-sm-3 ml-auto " type="text" name="grupoecon-select"
                              value="<%=ra201Response.getRA201Output().getDTULTDEST() %>" disabled />
                          </div>

                        </div>

                        <div class="d-flex mb-2 row">
                          <div class="d-flex  ">
                            <label>Último Interface com alterações de Dados Cliente:</label><input
                              class="col-sm-3 ml-auto " type="text" name="grupoecon-select"
                              value="<%=ra201Response.getRA201Output().getDTULTDCLI() %>" disabled />
                          </div>

                        </div>

                        <div class=" d-flex mb-2 row ">
                          <div class="d-flex col-lg-7 col-md-12 ">
                            <label>Data de Fecho do RVA:</label><input class="col-sm-4 ml-auto" type="text"
                              name="grupoecon-select" value="<%=ra201Response.getRA201Output().getDTRVA() %>"
                              disabled />
                          </div>
                          <div class="d-flex  col-lg-5 col-md-12 ">
                            <label>Fechado por:</label><input class="col-sm-5 ml-auto" type="text"
                              name="grupoecon-select" value="<%=ra201Response.getRA201Output().getXNUCRVA() %>"
                              disabled />
                          </div>
                        </div>
                        <div class=" d-flex mb-2 row ">
                          <div class="d-flex col-lg-7 col-md-12  mb-2 ">
                            <label>Data de Fecho do Balanço:</label><input class="col-sm-4 ml-auto " type="text"
                              name="grupoecon-select" value="<%=ra201Response.getRA201Output().getDTFECHOBAL() %>"
                              disabled />
                          </div>
                          <div class="d-flex col-lg-5 col-md-12 ">
                            <label>Fechado por:</label><input class="col-sm-5 ml-auto " type="text"
                              name="grupoecon-select" value="<%=ra201Response.getRA201Output().getXNUCFECHOBAL() %>"
                              disabled />
                          </div>
                        </div>
                        <div class=" d-flex mb-2 row ">
                          <div class="d-flex col-lg-7 col-md-12 mb-2 ">
                            <label>Data de Aprovação Balanço:</label><input class="col-sm-4 ml-auto " type="text"
                              name="grupoecon-select" value="<%=ra201Response.getRA201Output().getDTAPROVBAL() %>"
                              disabled />
                          </div>
                          <div class="d-flex col-lg-5 col-md-12  ">
                            <label>Aprovado por:</label><input class="col-sm-5 ml-auto " type="text"
                              name="grupoecon-select" value="<%=ra201Response.getRA201Output().getXNUCAROVBAL() %>"
                              disabled />
                          </div>
                        </div>

                      </div>
                    </div>


                    <jsp:include page="AcoesCliente.jsp" />
                  <jsp:include page="VoltarInicio.jsp" />
                  </div>
                  </div>
                  </div>
				 <script>
				  $(function() {
					  let vendas_val = $('#vendas').val();
					  vendas_val= vendas_val.replace(/^0+/, '');
					  $('#vendas').val(vendas_val);
					  $('#vendas').mask("#.##0,00", {reverse: true});
				  })
				</script>


                </body>