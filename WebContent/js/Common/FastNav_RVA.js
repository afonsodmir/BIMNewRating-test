
   
    $(document).ready(function() { 
	
		let steps = $('.client_info_RVA h4').length
		let step = 0;
		$(".fast-nav-mid").click(function () {	
			step = 0;
			$("html, body").animate({scrollTop: 0}, 300);
			

		  });
		
		$(".fast-nav-up").click(function () {	
			if (step <= steps && step > -1 && step != 0 ) {
				step--;
				
				$("html, body").animate({scrollTop:$('.client_info_RVA h4').eq(step).offset().top -100 }, 300);	
			}
			
			
		});
		$(".fast-nav-down").click(function () {
			if (step < steps){
				
				$("html, body").animate({scrollTop:$('.client_info_RVA h4').eq(step).offset().top -100 }, 300);
				step++;
	
			}

		});  


  	});
	