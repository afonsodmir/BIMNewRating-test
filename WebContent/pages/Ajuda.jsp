<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ page import="java.util.List"%>

<%@ page import="com.via.app.*"%>
<%@ page import="java.lang.String"%>
<jsp:include page="Imports.jsp" />  
<%
String timestamp = String.valueOf(System.currentTimeMillis());
%>
<script>
  var pagina;
  function refreshPDF() {
    var embed = document.getElementById('showPDF');
    pagina = location.search.split('helpText=')[1]
	  var url = "../../../docs/"+pagina+".pdf";
    var newUrl = url+'?t=' + new Date().getTime();
    embed.src = newUrl;
    console.log('PDF updated: ' + newUrl);
}

  $(document).ready(function () {
	  pagina = location.search.split('helpText=')[1]
	   var url = "../../../docs/"+pagina+".pdf?t=<%=timestamp%>" ;
	   console.log(pagina);
	     console.log(url);
	   var parent = $('embed#showPDF').parent();
                if (url != "") {
                    $.ajax({
                        url: url,
                        type: 'HEAD',
                        error: function () {
							$('embed#showPDF').remove();
                        },
                        success: function () {
							var newElement = "<embed src='"+url+"' id='showPDF' type='application/pdf' style='border: 0; position: absolute; left: 0px; top: 0px; width: 100%; height: 100%;' />";
							parent.append(newElement);
                            $("#hidePDF").show();
                        }
                    });
                } else {
                       $("#showPDF").hide();
                }
   });
		
		
</script>
<html>
  <embed  id="showPDF" type="application/pdf" style="border: 0; position: absolute; left: 0px; top: 0px; width: 100%; height: 100%;" />
  <body class="demo_body home inicial" id ="hidePDF">
    <img class="bg-logo" src="../img/svg/BIM-bg-logo.svg" alt="">
    <div class="main col-sm-11 ">
       <h3 class="m-2 float-none">Não foi encontrada nenhuma referência de ajuda para a pagina</h3>
    </div>
  </body>
</html>