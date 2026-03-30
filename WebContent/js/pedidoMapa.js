"use strict";

jQuery(function ($) {
	
	
	const status = {
		O: 'Obtido',
		P: 'Pendente',
		G: 'Gerado',
	}
	
	const filters = {
		1: 'CIF ou Nome',
		2: 'Meses',
		3: 'Data',
		4: 'Triad'
	}

  const buildClientIdentificatorTr = ({ idpedido, cuserid, ifiltro, gcriterio, dpedido,  istatus, glink }) => `
  	<tr>
		<td class="id-pedido-tr">${idpedido}</td>
	  	<td>${cuserid}</td>
	    <td>${filters[ifiltro] || '0'}</td>
	    <td>${gcriterio}</td>
	    <td>${dpedido}</td>
	    <td>${status[istatus] || 'Todos'}</td>
	    <td><a href="../GetMapa?processo=${idpedido.replace(/^0+/, '')}&filename=${glink}">${glink}</a></td>
	</tr> 
  `;

  if (rm289ListOccurs) {

	rm289ListOccurs.forEach(({ idpedido, cuserid, ifiltro, gcriterio, dpedido,  istatus, glink }) => {
      $('#mapList-table tbody').append(buildClientIdentificatorTr({ idpedido, cuserid, ifiltro, gcriterio, dpedido,  istatus, glink }));
	});
  }



	function Paging(paging){
		
		if (paging == null ){
			
			$('#first_page').addClass("disabled").css("pointer-events", 'none')
	
			}
		else {
			$('#first_page').removeClass("disabled").css("pointer-events", 'auto')
			
		}
		
		if (rm289IndErros != null ){
			if (rm289IndErros  == 'FC' ) {
				
				$('#next_page').addClass("disabled").css("pointer-events", 'none')
			}
		}
	}
	
	var pathname = window.location.pathname;

	if (pathname.includes("Chart")){
		
		if (rm289Output != null) {
			$('#filtro-avaliacao-select').val(rm289Output.istatus).change()
			$('#data-filtro-avaliacao').val(rm289Output.dpedido).change()
		}
		
		Paging(paging)
	}
	
		
	$('#next_page').on('click', function() {
		$('input[name="MAPA_PAG"]').val($('.id-pedido-tr:last').text())
		
		$('.btn-consulta-lista-pedido').trigger('click')
	});
	$('#first_page').on('click', function() {
	
		$('input[name="MAPA_PAG"]').val('')
		$('.btn-consulta-lista-pedido').trigger('click')
	});


});