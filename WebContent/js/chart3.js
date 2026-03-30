jQuery(function ($) {
	
  if (!evaluation || !evaluation.length) {
	$('#chart3-dashboards').submit()
	$(".mod-loading").show()
  } else {
	$(".mod-loading").hide()

  $('#chart3').dxPieChart({
    palette: 'Bright',
    animation: { enabled: true },
    title: 'Avaliações por Ano',
    legend: {
      verticalAlignment: 'bottom',
      horizontalAlignment: 'center',
      itemTextPosition: 'top',
    },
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
          return evaluation
        },
      }),
      filter: ['ano', '=', evaluation[0].ano],
    },
  })


	jQuery(function ($) {
	  $('#chart3_cboYear').dxSelectBox({
	    dataSource: {
	      store: new DevExpress.data.ArrayStore({
	        data: [... new Set(evaluation.map((e) => e.ano))],
	      }),
	    },
	    width: 100.0,
	    onValueChanged: function (data) {
	      var source = $('#chart3').dxPieChart('getDataSource')
	      source.filter(['ano', '=', data.value])
	      source.load()
	    },
	  })
	})

	function chart3ExportData() {
	  const raw = $('#chart3').dxPieChart('getDataSource')._items
	  const CSV = jsonToCSV(raw, ';')
	  exportCSV(CSV, 'avaliacoes_por_ano')
	}
	
	
	jQuery(function ($) {
	  $('#btn_chart3_data').dxButton({ text: 'Exportar dados', onClick: chart3ExportData })
	})
	
	function chart3ExportImage() {
	  $("#chart3").dxPieChart("instance").exportTo("piechart", "png");
	}
	
	jQuery(function ($) {
	  $('#btn_chart3_image').dxButton({
	    text: 'Exportar imagem',
	    onClick: chart3ExportImage,
	  })
	})
  }
})

