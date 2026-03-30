jQuery(function ($) {
  function delZero(s) {
    return parseInt(s, 10)
  }

  if (!RM339Classification || !RM339Classification.length) {
    $('#chart2-dashboards').submit()
    $('.mod-loading').show()
  } else {
    var classification = RM339Classification.map(
      ({ aprovado, aprovar, cancelar, gr, preparar, ...rest }) => ({
        aprovado: delZero(aprovado),
        aprovar: delZero(aprovar),
        cancelar: delZero(cancelar),
        gr: delZero(gr),
        preparar: delZero(preparar),
        ...rest,
      }),
    )
    $('.mod-loading').hide()

    $('#chart2').dxChart({
      title: 'Avaliações por Classificação',
      margin: { bottom: 20.0 },
      export: { enabled: false },
      commonSeriesSettings: { argumentField: 'nome', type: 'stackedbar' },
      series: [
        { valueField: 'preparar', name: 'Preparação' },
        { valueField: 'gr', name: 'GR Calculado' },
        { valueField: 'aprovar', name: 'Aprovação' },
        { valueField: 'aprovado', name: 'Aprovada' },
        { valueField: 'cancelado', name: 'Cancelada' },
      ],
      dataSource: {
        store: new DevExpress.data.CustomStore({
          loadMode: 'raw',
          load: function () {
            return classification
          },
        }),
        filter: ['ano', '=', classification[0].ano],
      },
      legend: {
        verticalAlignment: 'bottom',
        horizontalAlignment: 'center',
        itemTextPosition: 'top',
      },
      valueAxis: [{ position: 'right' }],
      tooltip: {
        enabled: true,
        location: 'edge',
        customizeTooltip: function (arg) {
          var _text = ' '
          switch (arg.seriesName) {
            case 'Preparação':
              _text = 'Em preparação ' + ': ' + arg.valueText
              break
            case 'GR Calculado':
              _text = 'GR calculado ' + ': ' + arg.valueText
              break
            case 'Aprovação':
              _text = 'Em aprovação ' + ': ' + arg.valueText
              break
            case 'Aprovada':
              _text = 'Aprovadas ' + ': ' + arg.valueText
              break
            case 'Cancelada':
              _text = 'Canceladas ' + ': ' + arg.valueText
              break
            default:
              console.log(arg.seriesName)
              _text = ' '
          }
          return { text: _text }
        },
      },
    })

    jQuery(function ($) {
      $('#chart2_cboYear').dxSelectBox({
        dataSource: {
          store: new DevExpress.data.ArrayStore({
            data: [...new Set(classification.map(e => e.ano))],
          }),
        },
        width: 100.0,
        onValueChanged: function (data) {
          var chart2Source = $('#chart2').dxChart('getDataSource')
          chart2Source.filter(['ano', '=', data.value])
          chart2Source.load()
        },
      })
    })

    function chart2ExportData() {
      const raw = $('#chart2').dxChart('getDataSource')._items
      const CSV = jsonToCSV(raw, ';')
      exportCSV(CSV, 'avaliacoes_por_classificacao')
    }

    jQuery(function ($) {
      $('#btn_chart2_data').dxButton({
        text: 'Exportar dados',
        onClick: chart2ExportData,
      })
    })

    function chart2ExportImage() {
      $('#chart2').dxChart('instance').exportTo('stackedbar', 'png')
    }

    jQuery(function ($) {
      $('#btn_chart2_image').dxButton({
        text: 'Exportar imagem',
        onClick: chart2ExportImage,
      })
    })
  }
})
