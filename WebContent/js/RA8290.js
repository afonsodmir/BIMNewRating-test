$('#SELECT_ALTERADOS').on('change', function() {
	 $('#form_RA8291').submit();
});


$('#first_page_RA8290').on('click', function(){
  $('#input_first_page_RA8290').val("executar");
  $('#form_RA829_Listacliente').submit();
  })


$('#next_page_RA8290').on('click', function(){
    $('#input_next_page_RA8290').val("executar");
    $('#form_RA8290').submit();
})