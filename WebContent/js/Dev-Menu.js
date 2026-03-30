

$('.dev-nav li').on('click', function(){
	console.log('Click on page >'+$(this).text())
  console.log( './'+$(this).text()+'.jsp')
  if($(this).text() == 'Home'){
    location.replace('./RA0000')
  }
  else {
	  location.replace('./'+$(this).text()+'.jsp')
  }
  })