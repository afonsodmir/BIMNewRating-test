$(function(){
$(document).on("click", "#btupload", function(event){
	$('#fileInput').click();
});
});

$('#fileInput').change(function () {
	 $('#NOME').val($(this).val().replace(/C:\\fakepath\\/ig,''));	
});
