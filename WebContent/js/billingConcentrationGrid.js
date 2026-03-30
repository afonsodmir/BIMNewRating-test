"use strict";

jQuery(function ($) {
	
	
 	 function preencherBillingInputHidden (dataset, { nomeKey, pesoKey }) {
		console.log({ dataBillingConcentration: dataset })
		if (!dataset || !dataset.length) return
	
		pesoGrid2 = dataset.reduce((acumulator, current) => {
			return acumulator + current[pesoKey] + ';'
		}, '') + ';'
		nomeGrid2 = dataset.reduce((acumulator, current) => {
			return acumulator + current[nomeKey] + ';'
		}, '') + ';'
	
		indexGrid2 = dataset.reduce((acumulator, c, index) => {
			return acumulator + ("000" + index).slice(-3) + ';'
		}, '') + ';'
		
		console.log({
			nomeGrid2,
			pesoGrid2,
			indexGrid2,
		})
		
		$('input[name="indicegrid2"]').val(indexGrid2)
		$('input[name="nomegrid2"]').val(nomeGrid2)
		$('input[name="pesogrid2"]').val(pesoGrid2)
		
	 }	


  const $tableID = $('#billingConcentrationGrid');

  const buildBillingConcentrationTr = ({ nome, peso }) => `
  <tr>
    <td class="pt-3-half td-container" >
      <input name="nome" class="td-input" value="${nome}"/>
    </td>
    <td class="pt-3-half td-container" >
      <input name="peso" class="td-input" type="number"  value="${parseInt(peso) || 0}"/>
    </td>
    <td class="td-container">
      <span class="billingConcentrationGrid-remove"
        ><button type="button" class="btn btn-danger btn-rounded btn-sm my-0">
          <svg xmlns="http://www.w3.org/2000/svg" height="16px" viewBox="0 0 24 24" width="16px" fill="white"><path d="M0 0h24v24H0z" fill="none"/><path d="M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z"/>
          </svg>
        </button>
      </span>
    </td>
  </tr>
  `;
  $('.billingConcentrationGrid-add').on('click', () => {
	const newTr = buildBillingConcentrationTr({ nome: 'Exemplo', peso: 0 })
    $tableID.find('table tbody').append(newTr);
  });
  $tableID.on('click', '.billingConcentrationGrid-remove', function () {
    $(this).parents('tr').detach();
	$('.table-export').click()
  });
  jQuery.fn.shift = [].shift;
  $('#export-btn-2').on('click', 'button', () => {
    const $rows = $tableID.find('tr:not(:hidden)');
    const headers = [];
    const data = [];
    $($rows.shift()).find('th:not(:empty)').each(function () {
      headers.push($(this).text().toLowerCase());
    });
    $rows.each(function () {
      const $td = $(this).find('td');
      const h = {};
      headers.forEach((header, i) => {
        h[header] = $td.eq(i).find('>:first-child').val();
      });
      data.push(h);
    });
    preencherBillingInputHidden(data, { nomeKey: 'nome', pesoKey: 'peso' })

  });
  if (rm239ListOccurs) {
	
    rm239ListOccurs.forEach(({ nome, peso }) => {
        $('#billingConcentrationGrid tbody').append(buildBillingConcentrationTr({
          nome,
          peso
        }));
    });

	preencherBillingInputHidden(rm239ListOccurs, { nomeKey: 'nome', pesoKey: 'peso' })
  }

});
