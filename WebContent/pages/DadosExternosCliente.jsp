<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>

<%@ page import="com.via.app.*"%>
<%@ page import="java.lang.String"%>
<%@ page import="com.via.app.ws.message.responses.RA109Response"%>
<%@ page import="com.via.app.ws.message.responses.RA109Occurs"%>

<%
RA109Response ra109Response = (RA109Response) session.getAttribute("RA109Response");
String IDGR = (String) session.getAttribute("IDGR");
if(ra109Response == null){
  ra109Response = new RA109Response();
}
%>
  
              <div>
                <div class="d-flex acoes-cliente-container-direction p-2 px-3 justify-content-center custom-border-thin pb-4">
                  <div class="justify-content-center d-flex labels-container-flex-column gap-4 mx-2 mt-4">
        <h3 class="d-flex align-items-center">Dados Externos</h3>
        <form action="../<%=ra109Response.getRA109ListOccurs().get(2).getCREDIRECT() %>0"  method='Get'>    
					<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
			<input type="hidden" id="IDGR" name="IDGR" value="<%=IDGR  %>" />
          <%  if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("E")){  %>
          <button class="btn btn-white w-100 justify-content-center"  type='submit' >  Responsabilidades Financeiras  </button>
          <%  } else if(ra109Response.getRA109ListOccurs().get(2).getESTADO().trim().equalsIgnoreCase("D")){  %>
            <button class="btn btn-white w-100 justify-content-center"  type='submit' disabled > Responsabilidades Financeiras  </button>
          <%  } %>
        </form>

        <form action="../<%=ra109Response.getRA109ListOccurs().get(3).getCREDIRECT() %>0"  method='Get'>    
					<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
			<input type="hidden" id="IDGR" name="IDGR" value="<%=IDGR  %>" />
          <%  if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("E")){  %>
          <button class="btn btn-white w-100 justify-content-center"  type='submit' >   Património Financeiro  </button>
          <%  } else if(ra109Response.getRA109ListOccurs().get(3).getESTADO().trim().equalsIgnoreCase("D")){  %>
            <button class="btn btn-white w-100 justify-content-center"  type='submit' disabled >  Património Financeiro  </button>
          <%  } %>
        </form>

        <form action="../<%=ra109Response.getRA109ListOccurs().get(4).getCREDIRECT() %>0"  method='Get'>    
					<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
			<input type="hidden" id="IDGR" name="IDGR" value="<%=IDGR  %>" />
          <%  if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("E")){  %>
          <button class="btn btn-white w-100 justify-content-center"  type='submit' >  Alertas do Cliente </button>
          <%  } else if(ra109Response.getRA109ListOccurs().get(4).getESTADO().trim().equalsIgnoreCase("D")){  %>
            <button class="btn btn-white w-100 justify-content-center"  type='submit' disabled > Alertas do Cliente </button>
          <%  } %>
        </form>
                  </div>
                  <div class="justify-content-center d-flex labels-container-flex-column gap-4 mx-2 mt-4">
        <form action="../<%=ra109Response.getRA109ListOccurs().get(5).getCREDIRECT() %>0"  method='Get'>
			<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
			<input type="hidden" id="IDGR" name="IDGR" value="<%=IDGR  %>" />		
          <%  if(ra109Response.getRA109ListOccurs().get(5).getESTADO().trim().equalsIgnoreCase("E")){  %>
          <button class="btn btn-white w-100 justify-content-center"  type='submit' >  Central de Risco </button>
          <%  } else if(ra109Response.getRA109ListOccurs().get(5).getESTADO().trim().equalsIgnoreCase("D")){  %>
            <button class="btn btn-white w-100 justify-content-center"  type='submit' disabled > Central de Risco </button>
          <%  } %>
        </form>


        <form action="../<%=ra109Response.getRA109ListOccurs().get(6).getCREDIRECT() %>0"  method='Get'>    
			<input type="hidden" id="FASTPATH" name="FASTPATH" value="S" />
			<input type="hidden" id="IDGR" name="IDGR" value="<%=IDGR  %>" />
          <%  if(ra109Response.getRA109ListOccurs().get(6).getESTADO().trim().equalsIgnoreCase("E")){  %>
          <button class="btn btn-white w-100 justify-content-center"  type='submit' >  Recursos </button>
          <%  } else if(ra109Response.getRA109ListOccurs().get(6).getESTADO().trim().equalsIgnoreCase("D")){  %>
            <button class="btn btn-white w-100 justify-content-center"  type='submit' disabled > Recursos </button>
          <%  } %>
        </form>
                  </div>

                </div>

              </div>
