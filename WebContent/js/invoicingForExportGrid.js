"use strict";

jQuery(function ($) {
  const $tableID = $('#invoicingForExportGrid');
 	 function preencherInvoicingInputHidden (dataset, { nomeKey, pesoKey }) {
		console.log({ dataInvoicingConcentration: dataset })
		if (!dataset || !dataset.length) return
	
		pesoGrid3 = dataset.reduce((acumulator, current) => {
			return acumulator + current[pesoKey] + ';'
		}, '') + ';'
		nomeGrid3 = dataset.reduce((acumulator, current) => {
			return acumulator + current[nomeKey] + ';'
		}, '') + ';'
	
		indexGrid3 = dataset.reduce((acumulator, c, index) => {
			return acumulator + ("000" + index).slice(-3) + ';'
		}, '') + ';'
		
		console.log({
			nomeGrid3,
			pesoGrid3,
			indexGrid3,
		})
			$('input[name="indicegrid3"]').val(indexGrid3)
			$('input[name="nomegrid3"]').val(nomeGrid3)
			$('input[name="pesogrid3"]').val(pesoGrid3)
	 }	


  const buildInvoicingForExportTr = ({ nome, peso }) => `
  <tr>
    <td class="pt-3-half td-container" >
      <input name="Nome" class="td-input" value="${nome}"/>
    </td>
    <td class="pt-3-half td-container" >
      <input name="Peso" class="td-input" type="number"  value="${parseInt(peso) || 0}"/>
    </td>
    <td class="td-container">
      <span class="invoicingForExportGrid-remove"
        ><button type="button" class="btn btn-danger btn-rounded btn-sm my-0">
          <svg xmlns="http://www.w3.org/2000/svg" height="16px" viewBox="0 0 24 24" width="16px" fill="white"><path d="M0 0h24v24H0z" fill="none"/><path d="M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z"/>
          </svg>
        </button>
      </span>
    </td>
  </tr>
  `;
  $('.invoicingForExportGrid-add').on('click', 'button', () => {
	const invoicingTr = buildInvoicingForExportTr({ nome: 'Exemplo', peso: 0 });
    $tableID.find('table tbody').append(invoicingTr);
  });
  $tableID.on('click', '.invoicingForExportGrid-remove', function () {
    $(this).parents('tr').detach();
	$('.table-export').click()
  });
  jQuery.fn.shift = [].shift;
  $('#export-btn-3').on('click', () => {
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

	preencherInvoicingInputHidden(data, { nomeKey: 'nome', pesoKey: 'peso' })

  });

  if (rm259ListOccurs) {
    rm259ListOccurs.forEach(({ nome, peso }) => {
        $('#invoicingForExportGrid tbody').append(buildInvoicingForExportTr({
          nome,
          peso
        }));
    });

	preencherInvoicingInputHidden(rm259ListOccurs, { nomeKey: 'nome', pesoKey: 'peso' })

  }
});