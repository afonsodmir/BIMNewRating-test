function openPage(pageName) {
			showLoading(); 
			window.open(pageName + ".jsp",'_self');
		}
		
		$("html").submit(function(){
			showLoading(); 
			
});

function showLoading() {
$(".mod-loading").show();

}

function hideLoading() {
   $(".mod-loading").hide();
}


jQuery(document).ready(function($) {
$('a').click(function(e) {
	if($('a'). hasClass('linkDownload')){
		//Nao faz nada
	}
	else{
			showLoading(); 
	}

});
});