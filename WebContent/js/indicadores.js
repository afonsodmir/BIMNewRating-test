$(document).ready(function () {
  var percentElements = [
    'idr002',
    'idr019',
    'idr020',
    'idr021',
    'idr022',
    'idr023',
    'idr025',
    'idr028',
    'idr029',
    'idr048',
    'idr049',
    'idr050',
    'idr051',
    'idr052',
    'idr053',
  ]
  if (DataIndicadores != null) {
    const data = DataIndicadores

    const { elements } = document.querySelector('.indicadoresContainer');

    for (const [key, value] of Object.entries(data)) {
      const field = elements.namedItem(key)
      field && (field.value = value)
      if (key !== 'idr027') {
        field && field.classList.add('raciosInput')
      }
      if (percentElements.includes(key)) {
        field && field.classList.add('percent-suffix')
      }
    }
  }
 $('.raciosInput').each(function(i){
  
    let val = $(this).val()
    if (val == "0000000000000000"){
      $(this).val( "0,00");
    }
    else
    if (val.includes('-') ){
      val.replace(/^0+||^-/ , '')
     
    $(this).val(val*-1)
    if ($(this).val() <= 9){
			$(this).val( "0,0"+val*-1)
		}else 
    if ($(this).val() <= 99){
    $(this).val( "0"+val*-1)
    }
      	$(this).mask("#.##0,00", {reverse: true});
       	var negVal  = $(this).val()
    	$(this).val("-"+negVal)
      
    }else{
	
      $(this).val(val.replace(/^0+/, '') );
      if ($(this).val() <= 9){
        $(this).val( "0,0"+val*-1)
      }else 
      if ($(this).val() <= 99){
			$(this).val( "0"+val*-1)
		}
   
      $(this).mask("#.##0,00", {reverse: true});	
    }
    

    
  })

      $('.percent-suffix').after('%')
 

})
