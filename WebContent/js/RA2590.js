$('#SELECT_GR').on('change', function() {
	 $('#form_RA2591').submit();
});

$('#first_page_RA2590').on('click', function(){
  $('#input_first_page_RA2590').val("executar");
  $('#input_SELECT_GR').val($('#SELECT_GR').val());
  $('#form_RA2590').submit();
  })


  $('#next_page_RA2590').on('click', function(){
    $('#input_next_page_RA2590').val("executar");
	$('#input_SELECT_GR').val($('#SELECT_GR').val());
    $('#form_RA2590').submit();
    })