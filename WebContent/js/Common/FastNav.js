
   
    $(document).ready(function() { 
		let bottom = $(document).height();
		let mid = (bottom/2)
		$(".fast-nav-up").click(function () {	
		  $("html, body").animate({scrollTop: 0}, 300);
		});
		$(".fast-nav-mid").click(function () {	
			$("html, body").animate({scrollTop: mid}, 300);
			

		  });
		  $(".fast-nav-down").click(function () {	
			$("html, body").animate({scrollTop: bottom}, 300);
	
		  });  

  	});
	