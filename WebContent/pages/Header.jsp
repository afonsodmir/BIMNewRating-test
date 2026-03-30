<%
if (session.getAttribute("Login") == null)
  response.sendRedirect("./RA1010_Login");

%>
<div id="header" class="header">
    <header style="display: flex; justify-content: space-between">
      <img id="headerlogo" src="../img/logo.png" />

     

      <div class=" cli-header-info col-md-9  d-flex justify-content-start">
        <% if(session.getAttribute("cli-cif") != null){ %>
         <div class="ml-3 col-md-2">CIF: <span class="SELECTED-CLI-CIF"><%=session.getAttribute("cli-cif") %></span></div> 
         <% } %>
        <div class="ml-3 col-md-4">  
          <% if(session.getAttribute("cli-name") != null){ %>
          Nome: <span class="SELECTED-CLI-NAME"> <%=session.getAttribute("cli-name") %> </span>
         <% } %>
        </div>
      </div>
        <div id="logoff_btt" style="display: flex; margin-top: 0.8rem">
          <p class="user">
            <%=session.getAttribute("userXnuc") %>
          </p>
          <svg id="user-info-arrow" xmlns="http://www.w3.org/2000/svg" height="24px" viewBox="0 -960 960 960" width="24px" ><path d="M480-480q-66 0-113-47t-47-113q0-66 47-113t113-47q66 0 113 47t47 113q0 66-47 113t-113 47ZM160-160v-112q0-34 17.5-62.5T224-378q62-31 126-46.5T480-440q66 0 130 15.5T736-378q29 15 46.5 43.5T800-272v112H160Zm80-80h480v-32q0-11-5.5-20T700-306q-54-27-109-40.5T480-360q-56 0-111 13.5T260-306q-9 5-14.5 14t-5.5 20v32Zm240-320q33 0 56.5-23.5T560-640q0-33-23.5-56.5T480-720q-33 0-56.5 23.5T400-640q0 33 23.5 56.5T480-560Zm0-80Zm0 400Z"/></svg> 
		  <svg fill="#ffffff" version="1.1" id="Help" onclick="return ButtonHelp_onclick()" xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" viewBox="0 0 500 500" xml:space="preserve" stroke="#ffffff"><g id="SVGRepo_bgCarrier" stroke-width="0"></g><g id="SVGRepo_tracerCarrier" stroke-linecap="round" stroke-linejoin="round"></g><g id="SVGRepo_iconCarrier"> <g> <g> <path d="M199.996,0C89.719,0,0,89.72,0,200c0,110.279,89.719,200,199.996,200C310.281,400,400,310.279,400,200 C400,89.72,310.281,0,199.996,0z M199.996,373.77C104.187,373.77,26.23,295.816,26.23,200 c0-95.817,77.957-173.769,173.766-173.769c95.816,0,173.772,77.953,173.772,173.769 C373.769,295.816,295.812,373.77,199.996,373.77z"></path> <path d="M199.996,91.382c-35.176,0-63.789,28.616-63.789,63.793c0,7.243,5.871,13.115,13.113,13.115 c7.246,0,13.117-5.873,13.117-13.115c0-20.71,16.848-37.562,37.559-37.562c20.719,0,37.566,16.852,37.566,37.562 c0,20.714-16.849,37.566-37.566,37.566c-7.242,0-13.113,5.873-13.113,13.114v45.684c0,7.243,5.871,13.115,13.113,13.115 s13.117-5.872,13.117-13.115v-33.938c28.905-6.064,50.68-31.746,50.68-62.427C263.793,119.998,235.176,91.382,199.996,91.382z"></path> <path d="M200.004,273.738c-9.086,0-16.465,7.371-16.465,16.462s7.379,16.465,16.465,16.465c9.094,0,16.457-7.374,16.457-16.465 S209.098,273.738,200.004,273.738z"></path> </g> </g> </g></svg>
		</div>
    </header>
    <aside class="user-info">
	 	<div class="d-flex">
	    	<label>Nome:</label>
	     	<span class="user " style="margin-top: .5rem;">
	        <%=session.getAttribute("userName") %>
	        </span>
        </div>
        <div class="d-flex">
	        <label> E-mail:</label>
	         <span class="user-mail" style="margin-top: .5rem;">
            <%=session.getAttribute("email") %>
	        </span>
        </div>
        <div class=" d-flex">
           <label>Perfil:</label>
		               <ul class="lista-perfil"></ul>
		              <script>
           		var perfis = ${RA101Output}
           		
           		$.each(perfis, function(i, e) {
           			if (perfis[i] !== undefined & perfis[i] !== ""  )
           			$('.lista-perfil').append('  <li class="user-profile" > '+perfis[i]  +'</li> ')
           		})
           		 $('.lista-perfil li:first').hide()
           </script>

        </div>
    </aside>
  </div>

  <script src="../js/Common/Header.js"></script>	
  
