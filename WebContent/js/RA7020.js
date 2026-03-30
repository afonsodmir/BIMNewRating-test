$(function(){
$(document).on("click", "#btupload", function(event){
	$('#fileRva').click();
});
});

$('#fileRva').change(function () {
	 $('#executeUpload').click();
	 
});
