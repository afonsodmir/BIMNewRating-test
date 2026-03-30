$(function() {
	$("#cli-tablesort").tablesorter();
});

$('.cli-list tr').on('click', function(){
	console.log('Click on client')
	Cookies.set('selected-client-name', $(this).find('.cli-name').text())
  Cookies.set('selected-client-cif', $(this).find('.cli-cif').text())
  console.log(Cookies.get('selected-client-name') +'>>'+ Cookies.get('selected-client-cif') )
  })