$("input[name='tipoCli']").change(function() {
	 $("#popup_alerta").show();
})
$('#btt1').on('click', function(){
  $('#tClientForm').submit();
})

$('#btt2').on('click', function(){
	 $("input[name='tipoCli']").prop('checked', false);
	 $("#popup_alerta").fadeOut();
})


$('#first_page_RA5890').on('click', function(){
  $('#input_first_page_RA5890').val("executar");
  $('#form_RA5890').submit();
})


$('#next_page_RA5890').on('click', function(){
    $('#input_next_page_RA5890').val("executar");
    $('#form_RA5890').submit();
})


function close(){
	$("input[name='tipoCli']").prop('checked', false);
	$("#popup_alerta").fadeOut();
}