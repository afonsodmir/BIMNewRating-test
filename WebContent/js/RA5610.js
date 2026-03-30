

$(document).ready(function() {
const textarea = document.getElementById('comentario');
// Replace all occurrences of "old text" using a regular expression
textarea.value = textarea.value.replace(/\\n/g, '\n');
	 
});

