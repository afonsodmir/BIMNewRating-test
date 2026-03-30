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

      <div class="col-sm-12 client_info mt-6 custom-border-top" >

                      <div class="col-sm-12 mt-4 d-flex row">

                        <div class="d-flex justify-content-between mt-4 labels-container-flex-column">
                          <div class="d-flex align-items-center">
                            <h3>Dados Actuais do Cliente</h3>
                          </div>
                          <div class="d-flex flex-row align-items-center">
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
                      </div>


                      <div class="d-flex flex-column  justify-content-between custom-border-thin">

                        <!-- <div class="d-flex flex-row justify-content-between">
                        </div> -->
                        <div class="d-flex flex-row flex-wrap justify-content-between">
                          <div class="d-flex flex-row m-2 custom-w-30">
                            <label class="">Grupo Económico:</label><input class="" type="text" name="grupoecon-select" value="<%=ra201Response.getRA201Output().getGRUPOECON() %>"  disabled />
                          </div>
                          <div class="d-flex flex-row m-2">
                            <label >Segmento ICBS:</label><input class="maxw-6" type="text" name="segm-select"
											
                              value="<%=ra201Response.getRA201Output().getSEGMICBS() %>"  disabled />
                          </div>
                          <div class="d-flex flex-row m-2 custom-w-15">
                            <label>CAE:</label><input class="maxw-8" type="text" name="cae-select"
                              value="<%=ra201Response.getRA201Output().getCAE() %>" disabled />
                          </div>
                          <div class="d-flex flex-row m-2">
                            <label>Analista:</label><input class="" type="text" name="last-segm-select"
												 
                              value="<%=ra201Response.getRA201Output().getXNUCASSIG() %>" disabled />






                          </div>
                        </div>

                        <div class="d-flex flex-row flex-wrap mt-3 justify-content-between">
                          <div class="d-flex flex-row m-2 custom-w-30">
                            <label>Classificação:</label><input class="" type="text" name="class-select"
                              value="<%=ra201Response.getRA201Output().getCLASSIFIC() %>" disabled />
                          </div>
                          <div class="d-flex flex-row m-2">
                            <label>Segmento Rating:</label><input class="maxw-6" type="text" name="cae-select"
										   
                              value="<%=ra201Response.getRA201Output().getSEGMRAT() %>" disabled />
                          </div>
                          <div class="d-flex flex-row m-2">
                            <label>NUIT:</label><input class="maxw-8_5" type="text" name="cae-select"
														   
                              value="<%=ra201Response.getRA201Output().getNUIT() %>" disabled />
                          </div>
                          <div class="d-flex flex-row m-2">
                            <label>Volume de Vendas:</label><input class="" type="text" name="last-grupoecon-select"
													  
                              value="<%=ra201Response.getRA201Output().getVOLVENDAS() %>" disabled />
                          </div>
                        </div>

                        <div class="d-flex flex-row flex-wrap mt-3">
                          <div class="d-flex flex-row m-2 custom-w-30">
                            <label>Sector de Atividade:</label><input class="" type="text" name="sector-select"
											  
                              value="<%=ra201Response.getRA201Output().getSECTOR() %>" disabled />
                          </div>
                        </div>

                      </div>



                      <div class="d-flex labels-container-flex-column">
                        <div class="d-flex flex-column custom-border-thin mx-1 flex-1 px-2">
                          <div class="d-flex justify-content-start gap-2 flex-wrap">
                            <div class="d-flex flex-row my-2 form2-group">
                              <label>Modelo de Rating Vigente:</label><input class="maxw-8" type="text"
							  
                                name="grupoecon-select" value="<%=ra201Response.getRA201Output().getGMODRAT() %>" disabled />
                            </div>
                            <div class="d-flex flex-row my-2 form2-group">
                              <label>Data atribuição de Modelo:</label><input class="maxw-8" type="text"
							  
							  
                                name="last-grupoecon-select"
                                value="<%=ra201Response.getRA201Output().getDTMODRAT() %>" disabled />
                            </div>
                          </div>

                          <div class="">
                            <div class="d-flex flex-row flex-wrap justify-content-start">
                              <div class="d-flex flex-row my-2 form2-group">	
                                <label>Grau de risco Calculado:</label><input class="maxw-5-3" type="text"
                                 
								 name="grupoecon-select" value="<%=ra201Response.getRA201Output().getGR() %>" disabled />
                              </div>
                              <div class="d-flex flex-row my-2 mx-2 form2-group">
                                <label>Calculado em:</label><input class="maxw-5" type="text"
                                  name="last-grupoecon-select" value="<%=ra201Response.getRA201Output().getDTGR() %>" disabled />
                              </div>
                            </div>                            



                            <div class="d-flex flex-row flex-wrap justify-content-start">
                              <div class="d-flex flex-row my-2 form2-group">
                                <label>Grau de risco Submetido:</label>
								<input class="maxw-5" type="text"
                                  name="grupoecon-select" value="<%=ra201Response.getRA201Output().getGRREVISTO() %>" disabled />
                              </div>
                              <div class="d-flex flex-row my-2 form2-group">
                                <label>Calculado em:</label><input class="maxw-5-5" type="text"
                                  name="last-grupoecon-select"
                                  value="<%=ra201Response.getRA201Output().getDTGRREVISTO() %>" disabled />
                              </div>
                              <div class="d-flex flex-row my-2 form2-group">
                                <label>Submetido por:</label><input class="maxw-5" type="text"
                                  name="last-grupoecon-select"
                                  value="<%=ra201Response.getRA201Output().getXNUCREVISAO() %>" disabled />
                              </div>
                            </div>

                            <div class="d-flex flex-row flex-wrap justify-content-start gap-2">
                              <div class="d-flex flex-row my-2 form2-group">
                                <label>Grau de risco Aprovado:</label>
								<input class="maxw-5-5" type="text"
                                  name="grupoecon-select" value="<%=ra201Response.getRA201Output().getGRFINAL() %>" disabled />
                              </div>
                              <div class="d-flex flex-row my-2 form2-group">
                                <label>Calculado em:</label><input class="maxw-5" type="text"
                                  name="last-grupoecon-select"
                                  value="<%=ra201Response.getRA201Output().getDTGRFINAL() %>" disabled />
                              </div>
                              <div class="d-flex flex-row my-2 form2-group">
                                <label>Aprovado por:</label>
								<input class="maxw-5" type="text"
                                  name="last-grupoecon-select"
                                  value="<%=ra201Response.getRA201Output().getXNUCAPROV() %>" disabled />
                              </div>
                            </div>

                          </div>
                        </div>

                        <div class="d-flex flex-column custom-border-thin mx-1 flex-1">
                          <div class="d-flex flex-column  px-2">
                            <div class="d-flex flex-row my-2 flex-wrap justify-content-between">
                              <label>Último Interface com alterações de Dados Estatísticos:</label>
							  <input type="text"
                                name="grupoecon-select" value="<%=ra201Response.getRA201Output().getDTULTDEST() %>" disabled />
                            </div>
                            <div class="d-flex flex-row my-2 flex-wrap justify-content-between">
                              <label>Último interface com alterações de Dados Cliente:</label>
							  <input type="text"
                                name="grupoecon-select" value="<%=ra201Response.getRA201Output().getDTULTDCLI() %>" disabled />
                            </div>
                            <div class="d-flex flex-row flex-wrap justify-content-between">
                              <div class="d-flex flex-row my-2">
                                <label>Data de Fecho do RVA:</label>
								<input class="maxw-9-6" type="text"
                                  name="grupoecon-select" value="<%=ra201Response.getRA201Output().getDTRVA() %>" disabled />
                              </div>
                              <div class="d-flex flex-row my-2">
                                <label>Fechado por:</label>
								<input class="maxw-8" type="text"
                                  name="last-grupoecon-select" value="<%=ra201Response.getRA201Output().getXNUCRVA() %>" disabled />
                              </div>
                            </div>
                            <div class="d-flex flex-row flex-wrap justify-content-between">
                              <div class="d-flex flex-row my-2">
                                <label>Data de Fecho do Balanço:</label>
								<input class="maxw-8" type="text"
                                  name="grupoecon-select" value="<%=ra201Response.getRA201Output().getDTFECHOBAL() %>" disabled />
                              </div>
                              <div class="d-flex flex-row my-2">
                                <label>Fechado por:</label><input class="maxw-8" type="text"
                                  name="last-grupoecon-select" value="<%=ra201Response.getRA201Output().getXNUCFECHOBAL() %>" disabled />
                              </div>
                            </div>
                            <div class="d-flex flex-row flex-wrap justify-content-between">
                              <div class="d-flex flex-row my-2">
                                <label>Data de Aprovação Balanço:</label>
								<input class="maxw-7-5" type="text"
                                  name="grupoecon-select" value="<%=ra201Response.getRA201Output().getDTAPROVBAL() %>" disabled />
                              </div>
                              <div class="d-flex flex-row my-2">
                                <label>Aprovado por:</label>
								<input class="maxw-8" type="text"
                                  name="last-grupoecon-select" value="<%=ra201Response.getRA201Output().getXNUCAROVBAL() %>" disabled />
                              </div>
                            </div>

                          </div>
                        </div>
                      </div>


                      <hr class="mb-0">

                      <jsp:include page="AcoesCliente.jsp" />
                      <jsp:include page="VoltarInicio.jsp" />
				 </div>
				  </div>


                  


                </body>