var pageLocation;

$('#user-info-arrow').on('click', function(){
	  if ( $('#user-info-arrow').hasClass('active')){
		   $('.user-info').hide('blind')
		    $('#user-info-arrow').removeClass('active')
		   
	   }else {
		   $('#user-info-arrow').addClass('active')
		   $('.user-info').show('blind')
	   }
		$(document).mouseup(function(e){
		    var container = $('.user-info');
		    if (!container.is(e.target) && container.has(e.target).length === 0) 
		    {
		        container.hide('blind');
		    }
		});
  });
  var perfis = $('input[name="ListaPerfis"]').val();
  if (perfis){
	FillPerfis(perfis)
	}
  function FillPerfis(perfis){
	$.each(JSON.parse(perfis), function(i, perfil) {
			if (perfil !== "")
           $('.lista-perfil').append('  <li class="user-profile" > '+perfil+'</li> ')
    })
    $('.lista-perfil li:first').hide()
  }

$(document).ready(function(){
	if($('body').hasClass('home')){
		$('.cli-header-info').addClass('d-none')
		Cookies.get('selected-client-name','')
		Cookies.get('selected-client-cif','')
	}else {
		$('.cli-header-info').removeClass('d-none')
	}
})
  
function ButtonHelp_onclick() {
	var pagina = window.location.pathname.substring(window.location.pathname.lastIndexOf("/")+1,window.location.pathname.lastIndexOf(".jsp")); 
	if (pagina != null)
		window.open('./Ajuda.jsp?helpText='
				+ pagina, 'Help',
		'width=800,height=600,toolbar=yes,scrollbars=yes');
	else
		window.open('./Ajuda.jsp', 'Help',
		'width=800,height=600,toolbar=yes,scrollbars=yes');
	return false;
}