"use strict";

jQuery(function ($) {

	
 function preencherHiddenInput1 (dataset, { nomeKey, capSocialKey, clienteBimKey, dataKey})  {
		console.log({ dataset })
	if (!dataset || !dataset.length) return
	
	nameGrid1List = dataset.reduce((acumulator, current) => {
		return acumulator + current[nomeKey] + ';'
	}, '') + ';'
	captalSocial = dataset.reduce((acumulator, current) => {
		return acumulator + current[capSocialKey] + ';'
	}, '') + ';'
	clienteBim = dataset.reduce((acumulator, current) => {
		return acumulator + current[clienteBimKey] + ';'
	}, '') + ';'
	clienteDesde = dataset.reduce((acumulator, current) => {
		return acumulator + current[dataKey] + ';'
	}, '') + ';'
	indexGrid1 = dataset.reduce((acumulator, _, index) => {
		return acumulator + ("000" + index).slice(-3) + ';'
	}, '') + ';'
	
	console.log({
		nameGrid1List,
		captalSocial,
		clienteBim,
		clienteDesde,
		indexGrid1
	})
	
	$('input[name="indicegrid1"]').val(indexGrid1)
	$('input[name="nomegrid1"]').val(nameGrid1List)
	$('input[name="capsocial"]').val(captalSocial)
	$('input[name="clientebim"]').val(clienteBim)
	$('input[name="datagrid1"]').val(clienteDesde)
}


  const $tableID = $('#clientIdentificatorGrid');
  const clientIdentificatorTr = `
  <tr>
    <td class="pt-3-half td-container" >
      <input name="Nome" class="td-input" value="Exemplo"/>
    </td>rva-grid-mask
    <td class="pt-3-half td-container rva-grid-mask" >
      <input name="% Capital Social" class="td-input" type="number" value="0"/>
    </td>
    <td id="boolean-input" class="pt-3-half td-container" >
      <select class="td-input" name="É cliente BIM?">
        <option value="001">Sim</option>
 		<option value="002">Não</option>
        <option  value="000" selected="selected">Selecionar</option>
      </select>
    </td>
    <td class="pt-3-half td-container" >
      <input name="Desde" id="date-input" class="td-input" type="date" value="" style="display:none;"/>
    </td>
    <td class="td-container">
      <span class="clientIdentificatorGrid-remove"
        ><button type="button" class="btn btn-danger btn-rounded btn-sm my-0">
          <svg xmlns="http://www.w3.org/2000/svg" height="16px" viewBox="0 0 24 24" width="16px" fill="white"><path d="M0 0h24v24H0z" fill="none"/><path d="M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z"/>
          </svg>
        </button>
      </span>
    </td>
  </tr>
  `;

  const buildClientIdentificatorTr = ({
    nome = '',
    capsocial = 0,
    clientebim = '000',
    data = ''
  }) => `
  <tr>
    <td class="pt-3-half td-container" >
      <input name="Nome" class="td-input" value="${nome}"/>
    </td>
    <td class="pt-3-half td-container rva-grid-mask" >
      <input name="% Capital Social" class="td-input" type="number" value="${parseInt(capsocial) || 0}"/>
    </td>
    <td id="boolean-input" class="pt-3-half td-container" >
      <select value="${clientebim}" class="td-input" name="É cliente BIM?">
 		<option ${clientebim === '000' && 'selected'} value="000">Selecionar</option>
        <option ${clientebim === '001' && 'selected'} value="001">Sim</option>
        <option ${clientebim === '002' && 'selected'} value="002">Não</option>
      </select>
    </td>
    <td class="pt-3-half td-container" >
      <input name="Desde" id="date-input" class="td-input" type="date" value="${data}" />
    </td>
    <td class="td-container">
      <span class="clientIdentificatorGrid-remove"
        ><button type="button" class="btn btn-danger btn-rounded btn-sm my-0">
          <svg xmlns="http://www.w3.org/2000/svg" height="16px" viewBox="0 0 24 24" width="16px" fill="white"><path d="M0 0h24v24H0z" fill="none"/><path d="M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z"/>
          </svg>
        </button>
      </span>
    </td>
  </tr>
  `;

  $('.clientIdentificatorGrid-add').on('click', () => {
    $tableID.find('table tbody').append(clientIdentificatorTr);
  });
  $tableID.on('click', '.clientIdentificatorGrid-remove', function () {
    $(this).parents('tr').detach();
	$('.table-export').click()
  });
  jQuery.fn.shift = [].shift;


  $('#export-btn-1').on('click', 'button', () => {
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

	preencherHiddenInput1(data, {
		capSocialKey: '% capital social',
		clienteBimKey: 'é cliente bim?',
		dataKey: 'desde',
		nomeKey: 'nome',
	})
  });

  if (rm219ListOccurs) {
	
	rm219ListOccurs.forEach(({ nome, capsocial, clientebim, data }) => {
      $('#clientIdentificatorGrid tbody').append(buildClientIdentificatorTr({
        nome,
        capsocial,
        clientebim,
        data
      }));
	});
	
    preencherHiddenInput1(rm219ListOccurs, {
		capSocialKey: 'capsocial',
		clienteBimKey: 'clientebim',
		dataKey: 'data',
		nomeKey: 'nome',
	});
  }


 
});