

$(document).ready(function() {
// Check if an element with ID "myElement" exists
if ($('#downloadFile').length > 0) {
    // Element exists, so open a new tab
	window.open("../PushDownload",  "_blank");
} else {
    // Element does not exist
    console.log('Element does not exist.');
}	
	 
});

$('#first_page_RA9190').on('click', function(){
  $('#input_first_page_RA9190').val("executar");
  $('#form_RA9190').submit();
  })


$('#next_page_RA9190').on('click', function(){
    $('#input_next_page_RA9190').val("executar");
    $('#form_RA9190').submit();
})