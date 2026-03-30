function buildMenu(IDGR,SEQ,CIF,NOME,ACTIVIDADE,DTINICIO,DTFIM,XNUCASSIG,ESTADO,IDCOMENT,SEGMENTO,CAE,SECTOR,GRREVISTO,DESCPOPUP,DESCBOTAO1,BOTAO1_RD,DESCBOTAO2,BOTAO2_RD,DESCBOTAO3,BOTAO3_RD) {
		$('#IDGR').val(IDGR.replace("SEMDADOS", ""));
		$('#SEQ').val(SEQ.replace("SEMDADOS", ""));
		$('#CIF').val(CIF.replace("SEMDADOS", ""));
		$('#NOME').val(NOME.replace("SEMDADOS", ""));
		$('#ACTIVIDADE').val(ACTIVIDADE.replace("SEMDADOS", ""));
		$('#DTINICIO').val(DTINICIO.replace("SEMDADOS", ""));
		$('#DTFIM').val(DTFIM.replace("SEMDADOS", ""));
		$('#XNUCASSIG').val(XNUCASSIG.replace("SEMDADOS", ""));
		$('#ESTADO').val(ESTADO.replace("SEMDADOS", ""));
		$('#IDCOMENT').val(IDCOMENT.replace("SEMDADOS", ""));
		$('#SEGMENTO').val(SEGMENTO.replace("SEMDADOS", ""));
		$('#CAE').val(CAE.replace("SEMDADOS", ""));
		$('#SECTOR').val(SECTOR.replace("SEMDADOS", ""));
		$('#GRREVISTO').val(GRREVISTO.replace("SEMDADOS", ""));

  var $DESCPOPUP = $("#DESCPOPUP");

  // Set the text content of the paragraph
  $DESCPOPUP.text(DESCPOPUP);
  if(BOTAO1_RD !== "SEMDADOS") {
	  var $myButton = $("#DESCBOTAO1");
	  var newAction = "../"+BOTAO1_RD+"0";
	  $myButton.prop("formAction", newAction);
	  $myButton.text(DESCBOTAO1);
	  $myButton.show();
  }
  else{
	var $myButton = $("#DESCBOTAO1");
	$myButton.hide();
  }
  
  if(BOTAO2_RD !== "SEMDADOS") {
	  var $myButton2 = $("#DESCBOTAO2");
	  var newAction2 = "../"+BOTAO2_RD+"0";
	  $myButton2.prop("formAction", newAction2);
	  $myButton2.text(DESCBOTAO2);
	  $myButton2.show();
  }
  else{
	var $myButton2 = $("#DESCBOTAO2");
	$myButton2.hide();
  }
  
  if(BOTAO3_RD !== "SEMDADOS") {
	  var $myButton3 = $("#DESCBOTAO3");
	  var newAction3 = "../"+BOTAO3_RD+"0";
	  $myButton3.prop("formAction", newAction3);
	  $myButton3.text(DESCBOTAO3);
	  $myButton3.show();
  }
  else{
	var $myButton3 = $("#DESCBOTAO3");
	$myButton3.hide();
  }
  
  $("#popup_alerta").show();
}

function closeTrabalho(){
	$("#popup_alerta").fadeOut();
}

$('#first_page_RA4090').on('click', function(){
  $('#input_first_page_RA4090').val("executar");
  $('#form_RA4091').submit();
})


$('#next_page_RA4090').on('click', function(){
    $('#input_next_page_RA4090').val("executar");
    $('#form_RA4091').submit();  
})

