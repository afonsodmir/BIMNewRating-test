$(document).ready(function() {

function isSelectPopulated(selector) {
    var select = $(selector);
    var options = select.find('option');
    
    // Check if has options and not just placeholder
    return options.length > 1 || (options.length === 1 && options.first().val() !== '');
}


if (isSelectPopulated('#SELECT_PRIO')) {
    console.log('Select is properly populated');
}
else{
	const exercicios = $('#SELECT_EXERCICIO option:first').val();
	const [tipoEmpresas, prioridades] = exercicios.split(/[|\/]/).slice(-2);
	$('#SELECT_TIPOE').val(tipoEmpresas);
	$('#C2COD').val(tipoEmpresas);	
	$('#C2COD2').val(prioridades);	
	$('#form_RA2080').submit();
}


$('#SELECT_TIPOE').on('change', function() {
	 $('#C2COD').val($('#SELECT_TIPOE').find(":selected").val());
	 $('#form_RA2080').submit();
});SELECT_EXERCICIO


$('#SELECT_EXERCICIO').on('change', function() {
	const exercicio = $('#SELECT_EXERCICIO').find(":selected").val();
	const [tipoEmpresa, prioridade] = exercicio.split(/[|\/]/).slice(-2);
	$('#SELECT_TIPOE').val(tipoEmpresa);
	$('#C2COD').val(tipoEmpresa);	
	$('#C2COD2').val(prioridade);	
	$('#form_RA2080').submit();
});

});