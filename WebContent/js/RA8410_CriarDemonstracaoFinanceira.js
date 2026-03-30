$(function(){
$(document).on("click", "#btRejeita", function(event){
   $('#popup_alerta').fadeOut();
});
});
$(function(){
$('#btAceitaCriarAss').on('click', function(){
	 $('#AceitaCriar').val("SIM");  	 
	 $('#form_RA8410').submit();	
});
});
