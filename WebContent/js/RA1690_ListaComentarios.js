$(function(){
$(document).on("click", "#btRejeita", function(event){
   $('#popup_alerta').fadeOut();
});
});
$(function(){
$('#btAceita').on('click', function(){	
     $('#popup_alerta').fadeOut();
  	 $('#form_RA1620').submit();
});
});


$('#first_page_RA1690').on('click', function(){
  $('#input_first_page_RA1690').val("executar");
  $('#form_RA169_Listacliente').submit();
  })

$('#next_page_RA1690').on('click', function(){
    $('#input_next_page_RA1690').val("executar");
    $('#form_RA1690').submit();
})