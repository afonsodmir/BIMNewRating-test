$('#SELECT_GRUPOACAO').change(function () {
  $("option[value=" + this.value + "]", this).attr("selected", true).siblings().removeAttr("selected");	
  $('#C2COD').val($('#SELECT_GRUPOACAO').find(":selected").val());
  $('#form_RA9591').submit();
});

$('#first_page_RA9590').on('click', function(){
  $('#input_first_page_RA9590').val("executar");
  $('#form_RA9590').submit();
  })


  $('#next_page_RA9590').on('click', function(){
    $('#input_next_page_RA9590').val("executar");
    $('#form_RA9590').submit();
    })
