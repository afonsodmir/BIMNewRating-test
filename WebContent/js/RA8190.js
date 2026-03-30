$('#Atributos').on('change', function() {
	 $('#form_RA8191').submit();
});


$('#first_page_RA8190').on('click', function(){
  $('#input_first_page_RA8190').val("executar");
  $('#form_RA819_Listacliente').submit();
  })


$('#next_page_RA8190').on('click', function(){
    $('#input_next_page_RA8190').val("executar");
    $('#form_RA8190').submit();
})