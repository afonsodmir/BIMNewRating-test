$('#SELECT_TIPOE').on('change', function() {
	 $('#C2COD').val($('#SELECT_TIPOE').find(":selected").val());
	 $('#form_RA5010').submit();
});
$(function(){
$(document).on("click", "#btRejeita", function(event){
   $('#popup_alerta').fadeOut();
});
});
$(function(){
$('#btAceitaCriarAss').on('click', function(){
	 $('#AceitaCriarAss').val("SIM");	
  	 $('#form_RA5010').submit();
});
});
