$('.yesOption').on('change', function(){
    $(this).parent().parent().parent().next('.extraQuestion').show();  
});

$('.noOption').on('change', function(){
    $(this).parent().parent().parent().next('.extraQuestion').hide();  
});

$('.yesOptionAlt').on('change', function(){
    $(this).parent().parent().parent().next('.extraQuestion').hide();  
});

$('.noOptionAlt').on('change', function(){
    $(this).parent().parent().parent().next('.extraQuestion').show();  
});

$('#16-llb').on('change', function(){
    if(parseInt(this.value) > 0){
        $(this).parent().next('.extraQuestion').show();  
     } 
});

$('.yesOption14').on('change', function(){
    $('.extraQuestion14').show();
	$('.extraQuestionNo14').hide();    
});

$('.noOption14').on('change', function(){
	$('.extraQuestion14').hide();
    $('.extraQuestionNo14').show();  
});

$('.yesOption33').on('change', function(){
    $('.extraQuestionYes33').show();
    $('.extraQuestionNo33').hide();  
});

$('.noOption33').on('change', function(){
    $('.extraQuestionNo33').show();
    $('.extraQuestionYes33, .extraQuestion38 ').hide();  
});

$('.yesOption38').on('change', function(){
    $('.extraQuestion38').show();  
});

$('.noOption38').on('change', function(){
    $('.extraQuestion38').hide();  
});

$('.yesOption48').on('change', function(){
    $('.extraQuestionYes48').show();
    $('.extraQuestionNo48').hide();   
});

$('.noOption48').on('change', function(){
    $('.extraQuestionNo48').show();
    $('.extraQuestionYes48').hide();
});

$('.noOption49').on('change', function(){
	$('.extraQuestionNo49').show();  
    $('.extraQuestionYes49').hide();  
});

$('.yesOption49').on('change', function(){
    $('.extraQuestionNo49').hide(); 
	$('.extraQuestionYes49').show();
});


$('.noOption50').on('change', function(){
	$('.extraQuestionNo50').show();  
    $('.extraQuestionYes50').hide();  
});

$('.yesOption50').on('change', function(){
    $('.extraQuestionNo50').hide(); 
	$('.extraQuestionYes50').show();
});


$('.yesOption77').on('change', function(){
    $('.extraQuestionYes77').show();
    $('.extraQuestionNo77').hide();   
});

$('.noOption77').on('change', function(){
    $('.extraQuestionNo77').show();
    $('.extraQuestionYes77').hide();
});


function toggleRadio() {
    var x = document.getElementById("tipoRVA");
    if (x.style.display === "none") {
      x.style.display = "block";
    } else {
      x.style.display = "none";
    }
}

function showForm() {
    var y = document.getElementById("formContent");
    var noRVA = document.getElementById("noRVA");
    var yesRVA = document.getElementById("yesRVA");
    if (y.style.display === "none") {
      y.style.display = "block";
      noRVA.style.display = "none";
      yesRVA.style.display = "block";
    } else {
      y.style.display = "none";
      noRVA.style.display = "block";
      yesRVA.style.display = "none";
    }
}

function showFormFilled(){
	const formSpace = document.getElementById("formContent");
	const val = document.getElementById("firstLine").value;
	
	if ( val != "") {
		formSpace.style.display = "block";
	};
}


$(document).ready(function(){
	FillRVA(DataRVA);	
	sectorHide();
	showFormFilled();
	if(DataRVA != null){
		const data = DataRVA
			$('#tipoRVA .vermais').prop('type', 'button')
		const { elements } = document.querySelector('.formIdCliente')
	
		for (const [ key, value ] of Object.entries(data) ) {
	  		const field = $('input[type!=radio][name=' + key + '], textarea[name=' + key + ']')
	  		console.log(key)
	  		console.log( "// Val" +value)
	  		
	  		$(field).val(value)
			const fieldRadio = $('input[type=radio][name=' + key + '][value="' + value + '"]')
			$(fieldRadio).click()
		}
	}
	
	$('#fileRva').on('change', function(){
		var output = document.getElementsByClassName('content-files-rva-names');
		$(output).children().remove() //limpa o nome do arquivo
	    var input = document.getElementById('fileRva');
		var fileName = input.files[0].name;
		$(output).text(fileName)
	})

	
	if (estadorva == 'F') {
			$('#formContent input').attr("disabled", true);
			$('.rva-grid button').attr("disabled", true);
			$('.rva-grid select').attr("disabled", true);
			$('#formContent textarea').attr("disabled", true);
	}
	

});



$('.validation').on('click', function(e){
	$('.formIdCliente input, .formIdCliente textarea').removeClass('invalidInput');
    const inputFields = document.querySelectorAll(".formIdCliente input, .formIdCliente textarea")
	const invalidInputs = Array.from(inputFields).filter(input => input.value == "" && $(input).is(':visible'));
	$.each(invalidInputs, function(i, selector) {
		if ($(selector).is(':visible')) {
			$(selector).addClass("invalidInput");
		}
	})
	
	const radios = $('.formIdCliente input[type="radio"]:visible')
	let invalidRadios = false
	$.each(radios, function(i, selector) {
		const radioName = $(selector).attr('name')
		if($('[name=' + radioName + ']:checked').length == 0) {			
			$('[name=' + radioName + ']').addClass("invalidInput");
			invalidRadios = true
		}
	})
	
	if(invalidInputs.length || invalidRadios){
		$('.rva-info-success').hide()
		$('.rva-info-error').show()
	} else {
		$('.rva-info-error').hide()
		$('.rva-info-success').show()
	}
});

function sectorHide() {
	console.log(rvaSector);
	var string1 = "Outros Sectores";
	var string2 = "Industria";
	var string3 = "Construção";
	  if (rvaSector.toUpperCase() === string1.toUpperCase()) {
		$(".outrosSectores").show();
		$(".industria").hide();
		$(".construcao").hide();
	} else if (rvaSector.toUpperCase() === string2.toUpperCase()) {
		$(".industria").show();
		$(".construcao").hide();
		$(".outrosSectores").hide();
	} else if (rvaSector.toUpperCase() === string3.toUpperCase()) {
		$(".construcao").show();
		$(".outrosSectores").hide();
		$(".industria").hide();
	}
}

$(document).on("submit", function () {
   $('.mask-number input').unmask();
   $('.mask-money input').unmask();
})

$(function ($) {

	
    $('#rva014').on('change', function () {

		 if($('#rva014').val() && parseInt($('#rva014').val()) > 0) {
			$('.extra-rva014').show()
		 } else {
			$('.extra-rva014').hide()
		 }
  	})

	if($('#rva014').val() && parseInt($('#rva014').val()) > 0) {
			$('.extra-rva014').show()
		 } else {
			$('.extra-rva014').hide()
	}

	
	
	
	//$('.mask-money input').val(parseInt($('.mask-money input').val(), 10).toString())

	$('.mask-money input').mask("#.##0,00", {reverse: true});

	$('.mask-number input').mask("#.##0", {reverse: true});

    $('.mask-ano input').mask('0000')

  	$('.mask-two-digits input').mask('00')

 	$('.mask-percent input').mask('##0,00', {reverse: true});


})



	function FillRVA(DataRVA){
	if (DataRVA !=  null ){
		if (DataRVA.length == 0 ){
			$('.alert-table').after('<div class="client_info mt-5 text-center"><h2>Sem Ocorrências a apresentar</h2></div>');
			$('#tipoRVA .vermais').prop('type', 'button');
		}else{	
			$('#tipoRVA .vermais').prop('type', 'button');
			setTimeout(function(){ $('#tipoRVA .vermais').trigger('click')  }, 100);
		}
	} else {
			
			$('#tipoRVA .vermais').prop('type', 'submit')
		}
	}
	

