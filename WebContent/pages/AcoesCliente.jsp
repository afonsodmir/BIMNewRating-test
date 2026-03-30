<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
  <%@ page import="java.util.List" %>

    <%@ page import="com.via.app.*" %>
      <%@ page import="java.lang.String" %>
        <%@ page import="com.via.app.ws.message.responses.RA109Response" %>
          <%@ page import="com.via.app.ws.message.responses.RA109Occurs" %>

            <% RA109Response ra109Response=(RA109Response) session.getAttribute("RA109Response");
              if(ra109Response==null){ ra109Response=new RA109Response(); } %>
              <div>
                <div class="d-flex acoes-cliente-container-direction p-2 px-3 justify-content-center custom-border-thin pb-4">
                  <div class="justify-content-center d-flex labels-container-flex-column gap-4 mx-2 mt-4">
                    <form action="../<%=ra109Response.getRA109ListOccurs().get(5).getCREDIRECT() %>0" method='Get'>
                      <% if(ra109Response.getRA109ListOccurs().get(5).getESTADO().trim().equalsIgnoreCase("E")){ %>
                        <button class="btn btn-white w-100 justify-content-center" type="submit"> Alterar Analista</button>
                        <% } else if(ra109Response.getRA109ListOccurs().get(5).getESTADO().trim().equalsIgnoreCase("D")){
                          %>
                          <button class="btn btn-white w-100 justify-content-center" type="submit" disabled>Alterar Analista</button>
                          <% } %>
                    </form>
					
                    <form action="../<%=ra109Response.getRA109ListOccurs().get(6).getCREDIRECT() %>0" method='Get'>
					<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
                      <% if(ra109Response.getRA109ListOccurs().get(6).getESTADO().trim().equalsIgnoreCase("E")){ %>
                        <button class="btn btn-white w-100 justify-content-center" type="submit"> Caracterização SLAs </button>
                        <% } else if(ra109Response.getRA109ListOccurs().get(6).getESTADO().trim().equalsIgnoreCase("D")){
                          %>
                          <button class="btn btn-white w-100 justify-content-center" type="submit" disabled>Caracterização SLAs</button>
                          <% } %>
                    </form>

                    <form action="../<%=ra109Response.getRA109ListOccurs().get(7).getCREDIRECT() %>0" method='Get'>
					<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
                      <% if(ra109Response.getRA109ListOccurs().get(7).getESTADO().trim().equalsIgnoreCase("E")){ %>
                        <button class="btn btn-white w-100 justify-content-center" type="submit"> Histórico Alterações
                          Dados Cliente </button>
                        <% } else if(ra109Response.getRA109ListOccurs().get(7).getESTADO().trim().equalsIgnoreCase("D")){
                          %>
                          <button class="btn btn-white w-100 justify-content-center" type="submit" disabled> Histórico
                            Alterações Dados Cliente </button>
                          <% } %>
                    </form>
                    <form action="../<%=ra109Response.getRA109ListOccurs().get(8).getCREDIRECT() %>0" method='Get'>
					<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
					<input type="hidden" id="ATRIBUTOS" name="ATRIBUTOS" value="A" />
                      <% if(ra109Response.getRA109ListOccurs().get(8).getESTADO().trim().equalsIgnoreCase("E")){ %>
                        <button class="btn btn-white w-100 justify-content-center" type="submit"> Ult. Act. Dados
                          Estatísticos</button>
                        <% } else if(ra109Response.getRA109ListOccurs().get(8).getESTADO().trim().equalsIgnoreCase("D")){
                          %>
                          <button class="btn btn-white w-100 justify-content-center" type="submit" disabled> Ult. Act.
                            Dados Estatísticos </button>
                          <% } %>
                    </form>
                  </div>
                  <div class="justify-content-center d-flex labels-container-flex-column gap-4 mx-2 mt-4">
                    <form action="../<%=ra109Response.getRA109ListOccurs().get(9).getCREDIRECT() %>0" method='Get'>
					<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
                      <% if(ra109Response.getRA109ListOccurs().get(9).getESTADO().trim().equalsIgnoreCase("E")){ %>
                        <button class="btn btn-white w-100 justify-content-center" type="submit"> Lista de Graus de Risco</button>
                        <% } else if(ra109Response.getRA109ListOccurs().get(9).getESTADO().trim().equalsIgnoreCase("D")){
                          %>
                          <button class="btn btn-white w-100 justify-content-center" type="submit" disabled> Lista de Graus de Risco</button>
                          <% } %>
                    </form>
                    <form action="../<%=ra109Response.getRA109ListOccurs().get(10).getCREDIRECT() %>0" method='Get'>
					<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
                      <% if(ra109Response.getRA109ListOccurs().get(10).getESTADO().trim().equalsIgnoreCase("E")){ %>
                        <button class="btn btn-white w-100 justify-content-center" type="submit"> Simulações </button>
                        <% } else if(ra109Response.getRA109ListOccurs().get(10).getESTADO().trim().equalsIgnoreCase("D")){
                          %>
                          <button class="btn btn-white w-100 justify-content-center" type="submit" disabled> Simulações
                          </button>
                          <% } %>
                    </form>
                  </div>

                </div>

              </div>