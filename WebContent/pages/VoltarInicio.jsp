<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
  <%@ page import="java.util.List"%>

  <%@ page import="com.via.app.*"%>
  <%@ page import="java.lang.String"%>
  <%@ page import="com.via.app.ws.message.responses.RA109Response"%>
  <%@ page import="com.via.app.ws.message.responses.RA109Occurs"%>

      <%
      RA109Response ra109Response = (RA109Response) session.getAttribute("RA109Response");
      if(ra109Response == null){
        ra109Response = new RA109Response();
      }
      %>
      <form action="../RA1030"  method='Post'>  
        <div class="col-sm-12 client_info  custom-border-top">
          <input type="hidden" id="copcao" name="copcao" value="RA201" />


          <%  if(ra109Response.getRA109ListOccurs().get(1).getESTADO().trim().equalsIgnoreCase("E")){  %>
            <button type='submit' class="btn btn-white col-sm-2  inicio" style="float: right" name="btt_execute_inicio"
            value="Inicio">
            Inicio
          </button>
            <%  } else if(ra109Response.getRA109ListOccurs().get(1).getESTADO().trim().equalsIgnoreCase("D")){  %>
              <button type='submit' class="btn btn-white col-sm-2  inicio" style="float: right" name="btt_execute"
              value="Inicio" disabled>
              Inicio
            </button>
            <%  } %>
    

            
          <%  if(ra109Response.getRA109ListOccurs().get(0).getESTADO().trim().equalsIgnoreCase("E")){  %>
            <button type='submit' class="btn btn-white  col-sm-2 voltar " style="float: right" name="btt_execute_voltar"
            value="Voltar">
            Voltar
          </button>
            <%  } else if(ra109Response.getRA109ListOccurs().get(0).getESTADO().trim().equalsIgnoreCase("D")){  %>
              <button type='submit' class="btn btn-white  col-sm-2 voltar " style="float: right" name="btt_execute"
              value="Voltar" disabled>
              Voltar
            </button>
            <%  } %>
    
        </div>
      </form>    

        