$(function(){
$(document).on("click", "#btupload", function(event){
	$('#fileInput').click();
});
});

$('#fileInput').change(function () {
	 $('#NOME').val($(this).val().replace(/C:\\fakepath\\/ig,''));	
});

$(document).ready(function() {
const textarea = document.getElementById('comentario');
// Replace all occurrences of "old text" using a regular expression
textarea.value = textarea.value.replace(/\\n/g, '\n');
	 
});