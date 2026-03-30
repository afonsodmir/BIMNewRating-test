let popup_launch;
let popup_close;
let popup_home;
let popup_error_launch;
let popup_success_launch;

  popup_launch = function(module){

	let popup = $("#VIAAPP_mod_" + module + " .popup");
	if(typeof popup === "undefined"){
		debug_warning("The provided module doesn't contain a popup element");
	} else {
		popup.find(".content").show();
		popup.fadeIn("fast"); 		
	}
};
 popup_close = function(module){
	let popup = $("#VIAAPP_mod_" + module + " .popup");
	$('input[name="ErrorMsg"]').val(" ");
	if(typeof popup === "undefined"){
		debug_warning("The provided module doesn't contain a popup element");
	} else {
		popup.hide('fade');
	
	}
};

popup_home = function(module){
	let popup = $("#VIAAPP_mod_" + module + " .popup");
	

	if(typeof popup === "undefined"){
		debug_warning("The provided module doesn't contain a popup element");
	} else {
		popup.hide('fade');
		LetsGo('Home');
			
	}
};
 popup_error_launch = function(error_message){
	console.log("Erro launch: "+error_message );
	$("#VIAAPP_mod_popup_notification").find("*.message").html(error_message.replace("|", "<br>")).end().appendTo($('body'));
	popup_launch("popup_notification");
};

 popup_success_launch = function(success_message){

	if(typeof success_message === "string") $("#VIAAPP_mod_popup_notification").find("*.message").html(success_message.replace("|", "<br>"));
	popup_launch("popup_notification");
};

	this.popup = {
		launch : popup_launch, 															
		close : popup_close, 															
		error : { 	
			launch : popup_error_launch, 												
			close : function(){ popup_close("popup_notification"); }, 	
		},
		success : {
			launch : popup_success_launch, 											
			close : function(){ popup_close("popup_notification"); }, 	
		},
	};
	
	
	  function NotificationPopUp(errorMsg){
	   
	        if(errorMsg !== null && errorMsg !== 'null' && errorMsg !== "") {
	        		 popup_error_launch(errorMsg);
	                  errorMsg = '';
	                
	           }
        }
        
		const cclose_popup = document.getElementById('close_popup');
		addEventListener('click', event => {
			popup_close('popup_notification');			
		})

		
    $(document).ready(function() {
		let  errorMsg = $('input[name="ErrorMsg"]').val();
		console.log("Erro : "+errorMsg );
	  if (typeof errorMsg !== 'undefined') {		
      	NotificationPopUp(errorMsg);
	  }
    });