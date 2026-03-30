jQuery(function ($) {

  if (!sector || !sector.length) {
	$('#chart1-dashboards').submit()
	$(".mod-loading").show()
  } else {
	$(".mod-loading").hide()



  $('#chart1').dxPieChart({
    palette: 'Bright',
    animation: { enabled: true },
    title: 'Avaliações por Sector',
    resolveLabelOverlapping: 'shift',
    legend: { font: { size: 12.0 } },
    margin: { bottom: 20.0 },
    series: [
      {
        argumentField: 'nome',
        valueField: 'grau',
        label: {
          visible: true,
          font: { size: 12.0 },
          connector: { visible: true, width: 0.5 },
          position: 'columns',
          customizeText: function (arg) {
            return arg.valueText + ' (' + arg.percentText + ')'
          },
        },
      },
    ],
    dataSource: {
      store: new DevExpress.data.CustomStore({
        loadMode: 'raw',
        load: function () {
          return sector
        },
      }),
      filter: ['ano', '=', sector[0].ano],
    },
  })


	jQuery(function ($) {
	  $('#chart1_cboYear').dxSelectBox({
	    dataSource: {
	      store: new DevExpress.data.ArrayStore({
	        data: [...new Set(sector.map(e => e.ano))],
	      }),
	    },
	    width: 100.0,
	    onValueChanged: function (data) {
	      const source = $('#chart1').dxPieChart('getDataSource')
	      source.filter(['ano', '=', data.value])
	      source.load()
	    },
	  })
	})

	function chart1ExportData() {
	  const raw = $('#chart1').dxPieChart('getDataSource')._items
	  const CSV = jsonToCSV(raw, ';')
	  exportCSV(CSV, 'avaliacao_por_sector')
	}
	
	function chart1ExportImage() {
	  $("#chart1").dxPieChart("instance").exportTo("piechart", "png");
	}
	
	jQuery(function ($) {
	  $('#btn_chart1_data').dxButton({ text: 'Exportar dados', onClick:  chart1ExportData })
	})
	
	jQuery(function ($) {
	  $('#btn_chart1_image').dxButton({
	    text: 'Exportar imagem',
	    onClick: chart1ExportImage,
	  })
	})

  }
})
