function getRow(x) {
    $('#rowTB').val(x.rowIndex);
}

function getUpload() {
	$('#fileInput').click();
}

$('#fileInput').change(function () {
	$('#NOME').val($(this).val().replace(/C:\\fakepath\\/ig,''));	
    $("#form_RA5510").submit();
});

$('#first_page_RA5290').on('click', function(){
  $('#input_first_page_RA5290').val("executar");
  $('#form_RA5290').submit();
});


$('#next_page_RA5290').on('click', function(){
    $('#input_next_page_RA5290').val("executar");
    $('#form_RA5290').submit();
});