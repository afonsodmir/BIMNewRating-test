$(document).ready(function() {
	$('.balanco-row input').val(function(i, v) {
		if (v == '') return v
		return (+v / 100).toString().replace('.', ',')
	})

	$('.balanco-row input').maskMoney({
		allowEmpty: true,
		selectAllOnFocus: true,
		allowNegative: true,
		allowZero: true,
		decimal: ',',
		thousands: '.'
	});
	$('.balanco-row input').maskMoney('mask');
	
	$('.sts-balanco, .bal-form, .bal-table').show().removeClass('d-none');
	
		
	
})

$(function(){
$(document).on("click", "#btRejeitar", function(event){
   $('#popup_alerta').fadeOut();
});
});
$(function(){
$(document).on("click", "#cancelarDF", function(event){
   $('#popup_alerta').show();
});
});

$('.abrir-criar-balanco').on('click', function() {
	$('#criarBal').toggle();
	if ($('.criar-balanco-ano').is(':visible'))
		$(this).html('Cancelar')
	else
		$(this).html('Criar novo balanço')
});

$(".criarRadios").on('click', function() {
	if ($("input:radio[value=CriaBal]").is(":checked")) {
		$('.tipoRadios').show();
	} else {
		$('.tipoRadios').hide();
	}
});


$('.bal-table input ').keypress( function(e) {
	var keycode = (e.keyCode ? e.keyCode : e.which);
	
	  if(keycode == '13'){
		var CheckInput = validaCamposBalanco()
		if (CheckInput){
			 $('.guardarBtn').trigger('click')
		
		}
    
  }
})

$('.Guardar2').on('click', function() {
	 $('.guardarBtn').trigger('click');
});

$('.Validation2').on('click', function() {
	 $('.validation').trigger('click');
});

$('.Fechar2').on('click', function() {
	 $('.Fechar').trigger('click');
});

$('.bal-form ').on('submit', function(e) {
	console.log('click bal --')
	
	$('.bal-info-error').hide();
	var btnAction =  $(document.activeElement).val()
	console.log('action --- '+ btnAction)
	let shouldSubmit = true;
	if (btnAction.toLowerCase().match(/validar/g)) {
		    e.preventDefault()
		setTimeout(function() {
		$(".mod-loading").hide()
	}, 500)
		console.log('Validar bal --'+ shouldSubmit)
		shouldSubmit = validaCamposBalanco();
	}

	let idCampos = '';
	let valCol1 = '';
	let valCol2 = '';
	let valCol3 = '';

	var tableCol = $('.balanco-row').has('input');
	$.each(tableCol, function(i, e) {
		const input1 = $(e).find('.bal-input-1').val() || '';
		const input2 = $(e).find('.bal-input-2').val() || '';
		const input3 = $(e).find('.bal-input-3').val() || '';

		idCampos += ($(e).data('idCampo') || '') + ';';
		valCol1 += input1.replace(/[^\-0-9]/g, '') + ';';
		valCol2 += input2.replace(/[^\-0-9]/g, '') + ';';
		valCol3 += input3.replace(/[^\-0-9]/g, '') + ';';
	});

	$('.bal-form input[name=idCampo]').val(idCampos)
	$('.bal-form input[name=col1]').val(valCol1)
	$('.bal-form input[name=col2]').val(valCol2)
	$('.bal-form input[name=col3]').val(valCol3)

		
   // e.preventDefault()
/*	setTimeout(function() {
		$(".mod-loading").hide()
	}, 500)*/
	if (!shouldSubmit) {
		$('.bal-info-success').hide();
		$('.bal-info-error').show();
	} else {
		$('.bal-info-error').hide();
		$('.bal-info-success').show();
		
	}
	
})

function ReadBalanco() {
	let idCampos = '';
	let valCol1 = '';
	let valCol2 = '';
	let valCol3 = '';

	var tableCol = $('.balanco-row').has('input');
	$.each(tableCol, function(i, e) {
		const input1 = $(e).find('.bal-input-1').val() || '';
		const input2 = $(e).find('.bal-input-2').val() || '';
		const input3 = $(e).find('.bal-input-3').val() || '';

		idCampos += ($(e).data('idCampo') || '') + ';';
		valCol1 += input1.replace(/[^\-0-9]/g, '') + ';';
		valCol2 += input2.replace(/[^\-0-9]/g, '') + ';';
		valCol3 += input3.replace(/[^\-0-9]/g, '') + ';';
	});

	console.log(idCampos);
	console.log(valCol1);
	console.log(valCol2);
	console.log(valCol3);
}

function validaCamposBalanco() {
	let isValidated = true;

	//Limpa erros em inputs 
	$('.balanco-row input').removeClass('invalidInput')

	//Valida campos obrigatórios
	const requiredInputs = $('.balanco-row input[required]')
	$.each(requiredInputs, function(i, e) {
		const value = $(e).val();
		if (!value) {
			isValidated = false;
				console.log("test val balanco ");
			$(e).addClass('invalidInput')
		}
	});

	//Valida somatória
	const tableCol = $('.balanco-row').has('input.bal-input-3');
	$.each(tableCol, function(i, e) {
		const input1 = $(e).find('.bal-input-1').maskMoney('unmasked')
		const input2 = $(e).find('.bal-input-2').maskMoney('unmasked')
		if (input1[0] < input2[0]) {
			isValidated = false;
			$(e).find('.bal-input-1').addClass('invalidInput')
			$(e).find('.bal-input-2').addClass('invalidInput')
		}
	});

	return isValidated;
}


function closeTrabalho(){
      $('.show-content-download-btt').addClass('d-none')
}

$('.btt-showPopup').on('click', function(){
	const value = $(this).val();
	$('#reportType').val(value)
    if($('.show-content-download-btt').hasClass('d-none')){
      $('.show-content-download-btt').removeClass('d-none')
    }else{
      $('show-content-download-btt').addClass('d-none')
    }
})


$('.btt-normalizado').on('click', function(){
    if($(this).children('.content-download-btt').hasClass('d-none')){
      $('#normalizado-options').removeClass('d-none')
    }else{
      $('#normalizado-options').addClass('d-none')
    }
})

$('.btt-inputpe').on('click', function(){
    if($(this).children('.content-download-btt').hasClass('d-none')){
      $('#inputpe-options').removeClass('d-none')
    }else{
      $('#inputpe-options').addClass('d-none')
    }
})

$(".btt-balresumo").on("click",function() {
    if($(this).children('.content-download-btt').hasClass('d-none')){
      $('#balresumo-options').removeClass('d-none')
    }else{
      $('#balresumo-options').addClass('d-none')
    }
})


$(".btt-Indresumo").on("click",function() {
 $(this).css('z-index','10')
    if($(this).children('.content-download-btt').hasClass('d-none')){
      $('#Indresumo-options').removeClass('d-none')
    }else{
      $('#Indresumo-options').addClass('d-none')
    }
})



$('.btn-relatorio-custom').on('click', function(){

	$('.mod-loading').show();
  
	const value = 	$('#reportType').val();
	var extension = ''
	var exercicioValue = $("input[name=EXERCICIO]").val();
	var versaoValue = $("input[name=VERSAO]").val();
	 if($(this).hasClass('isPDF')){
		var extension = 'PDF'
	}
	if($(this).hasClass('isWORD')){
		var	extension = 'WORD'
	}
	if($(this).hasClass('isEXCEL')){
		var	extension = 'EXCEL'
	}
	
	var reportData = {};
	reportData = {reportType: value, extension: extension, exercicio : exercicioValue, versao : versaoValue }
	doDownload(reportData); 
})


function doDownload(reportData) {
	
	if(reportData.extension == 'PDF'){
		
		$.ajax({
			url: '../Relatorios/downloadPdf',
			type: 'POST',
			contentType: 'application/json',
			 xhrFields: {
            responseType: 'blob'
       		 },
			data: JSON.stringify({"reportType": reportData.reportType , "exercicio" : reportData.exercicio, "versao": reportData.versao}),
			
			
			success: function (result) {
			
			
				//GENERATES PDF	
				var a = document.createElement('a');
	            var url = window.URL.createObjectURL(result);
	            a.href = url;

				if(reportData.reportType == 'normalizado'){
						a.download = 'BalNormalizado.pdf';
				}
					if(reportData.reportType == 'inputPe'){
						a.download = 'BalInput.pdf';
				}
					if(reportData.reportType == 'resumo'){
						a.download = 'BalResumo.pdf';
				}
	        		if(reportData.reportType == 'indracios'){
						a.download = 'IndicadoreseRacios.pdf';
				}
	            document.body.append(a);
	            a.click();
	            a.remove();
	            window.URL.revokeObjectURL(url);
				$('.show-content-download-btt').addClass('d-none')
				$('.mod-loading').hide()
				
			return result;

		},
		error: function (result) {
			console.log(result);
			console.log(result.statusText)
			location.reload() 
	         //var errorMsg = ${authBean.getMsgErro()} ;
			//if (result.inderros == "FU"){
				//$('.mod-loading').hide() //fecha o loading
			    //$('.popup .message').text('') //limpa a msg de erro
				//$('.popup .message').text('')
				//$('.popup').show() //mostra popup msgErro
			/*}else {
			//erro
			$('.mod-loading').hide() //fecha o loading
			$('.popup .message').text('') //limpa a msg de erro
			$('.popup .message').text('Erro ao gerar Relatório') //adiciona a msg de erro
			$('.popup').show() //mostra popup msgErro
			
			}*/
			
		}
	});
	
	}
	if(reportData.extension == 'WORD'){
		
		$.ajax({
		url: '../Relatorios/downloadWord',
		type: 'POST',
			contentType: 'application/json',
			 xhrFields: {
            responseType: 'blob'
       		 },
			data: JSON.stringify({"reportType": reportData.reportType, "exercicio" : reportData.exercicio, "versao": reportData.versao}),
		success: function (result) {
			
			
	
				//GENERATES DOCX
				var a = document.createElement('a');
	            var url = window.URL.createObjectURL(result);
	            a.href = url;

				if(reportData.reportType == 'normalizado'){
						a.download = 'BalNormalizado.doc';
				}
					if(reportData.reportType == 'inputPe'){
						a.download = 'BalInput.doc';
				}
					if(reportData.reportType == 'resumo'){
						a.download = 'BalResumo.doc';
				}
					if(reportData.reportType == 'indracios'){
						a.download = 'IndicadoreseRacios.doc';
				}
	        
	            document.body.append(a);
	            a.click();
	            a.remove();
	            window.URL.revokeObjectURL(url);
				$('.show-content-download-btt').addClass('d-none')
				$('.mod-loading').hide()
				
		
			return result;

		},
		error: function (result) {
			location.reload()
			/*//erro
			$('.mod-loading').hide() //fecha o loading
			$('.popup .message').text('') //limpa a msg de erro
			$('.popup .message').text('Erro ao gerar') //adiciona a msg de erro
			$('.popup').show() //mostra popup msgErro*/
		}
	});
	
	}
	if(reportData.extension == 'EXCEL'){
		
		$.ajax({
		url: '../Relatorios/downloadExcel',
		type: 'POST',
			contentType: 'application/json',
			 xhrFields: {
            responseType: 'blob'
       		 },
			data: JSON.stringify({"reportType": reportData.reportType, "exercicio" : reportData.exercicio, "versao": reportData.versao}),
			success: function (result) {
			

				//GENERATES EXCEL
				var a = document.createElement('a');
	            var url = window.URL.createObjectURL(result);
	            a.href = url;

				if(reportData.reportType == 'normalizado'){
						a.download = 'BalNormalizado.xlsx';
				}
					if(reportData.reportType == 'inputPe'){
						a.download = 'BalInput.xlsx';
				}
					if(reportData.reportType == 'resumo'){
						a.download = 'BalResumo.xlsx';
				}
					if(reportData.reportType == 'indracios'){
						a.download = 'IndicadoreseRacios.xlsx';
				}
	        
	            document.body.append(a);
	            a.click();
	            a.remove();
	            window.URL.revokeObjectURL(url);
				$('.show-content-download-btt').addClass('d-none')
				$('.mod-loading').hide()
		
			return result;

		},
		error: function (result) {
			location.reload()
			/*//erro
			console.log(result)
			if (result.inderros == "FU"){
				$('.popup .message').text(result.descerr)
			}
			$('.mod-loading').hide() //fecha o loading
			$('.popup .message').text('') //limpa a msg de erro
			$('.popup .message').text('Erro ao gerar') //adiciona a msg de erro
			$('.popup').show() //mostra popup msgErro*/
		}
	});
	
	}




}











