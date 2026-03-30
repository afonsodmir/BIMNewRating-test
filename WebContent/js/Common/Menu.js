
    $('.item').on('click', function(){
    	$('.side-bg , .m-label').show('fade')
    	$('.sidebar').css('width', '15%')
    	$('.item').removeClass('active')
    	$(this).addClass('active');
    	$('.opt').hide()
    	$(this).children('li').show('fade')
    	console.log ('menu cick');
    	
    	
    	    	
    	    
    	
    })
    $('.side-bg').on('click', function(){
    	$('.side-bg , .m-label').hide('fade')
    	$('.opt').hide()
    	$('.sidebar').css('width', 'inherit')

    	
    })
    
   
    $(document).ready(function() { 
	  $("#toTop").click(function () {	
		$("html, body, .module-scroll").animate({scrollTop: 0}, 400);
		$("#toTop").hide();
		$("#toBottom").show();
	  });
	  
	  $("#toBottom").click(function () {	
		$("html, body").animate({scrollTop: $(document).height()}, 400);
		$("#toTop").show();
		$("#toBottom").hide();	
	});



	  if($('body').hasClass('home') ){
		$('.side-bg , .m-label').show('fade')
		$('.sidebar').css('width', '15%')
		
	}

  	});
  	
   
