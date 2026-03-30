jQuery(function ($) {
  if (!RM339SectorPlus || !RM339SectorPlus.length) {
    $('#chart4-dashboards').submit()
    $('.mod-loading').show()
  } else {
    $('.mod-loading').hide()

    var sectorPlus = RM339SectorPlus.map(
      ({ grau, media, gsector, ...rest }) => ({
        ...rest,
        grau: parseInt(grau, 10),
        media: parseInt(media, 10),
        gsector,
      }),
    )

    $('#chart4').dxChart({
      margin: { bottom: 20.0 },
      width: '100%',
      title: 'Ranking de Avaliações por Sector',
      series: [
        {
          argumentField: 'nome',
          valueField: 'grau',
          name: 'Média: 0' + sectorPlus[0].media,
          type: 'bar',
        },
      ],
      dataSource: {
        store: new DevExpress.data.CustomStore({
          loadMode: 'raw',
          load: function () {
            return sectorPlus
          },
        }),
        filter: [
          ['gsector', '=', sectorPlus[0].gsector],
          'and',
          ['ano', '=', sectorPlus[0].ano],
        ],
      },

      customizeLabel: function () {
        return {
          visible: true,
          backgroundColor: '#1db2f5',

          customizeText: function () {
            return this.valueText
          },
        }
      },
      customizePoint: function () {
        var average = $('#chart4').dxChart('getDataSource')._items[0].media
        if (average != null) {
          if (this.value > average) {
            return { color: '#ff7c7c', hoverStyle: { color: '#ff7c7c' } }
          } else if (this.value < average) {
            return { color: '#70c92f', hoverStyle: { color: '#70c92f' } }
          } else {
            return { color: '#5f8b95', hoverStyle: { color: '#5f8b95' } }
          }
        }
      },
      argumentAxis: {
        label: {
          overlappingBehavior: 'rotate',
          rotationAngle: 45,
        },
      },
    })

    jQuery(function ($) {
      $('#chart4_cboYear').dxSelectBox({
        dataSource: {
          store: new DevExpress.data.ArrayStore({
            data: [...new Set(sectorPlus.map(e => e.ano))],
          }),
        },
        width: 100.0,
      })
    })

    jQuery(function ($) {
      $('#bar-chart_cboSector').dxSelectBox({
        dataSource: {
          store: new DevExpress.data.ArrayStore({
            data: [...new Set(sectorPlus.map(e => e.gsector))],
          }),
        },
        width: 300.0,
      })
    })

    function chart4ExportImage() {
      $('#chart4').dxChart('instance').exportTo('barchart', 'png')
    }

    function chart4ExportData() {
      const raw = $('#chart4').dxChart('getDataSource')._items
      const CSV = jsonToCSV(raw, ';')
      exportCSV(CSV, 'ranking_de_avaliacoes_por_sector')
    }

    jQuery(function ($) {
      $('#btn_chart4data').dxButton({
        text: 'Exportar dados',
        onClick: chart4ExportData,
      })
    })

    jQuery(function ($) {
      $('#btn_chart4_image').dxButton({
        text: 'Exportar imagem',
        onClick: chart4ExportImage,
      })
    })

    jQuery(function ($) {
      $('#btn_bar-chart').dxButton({
        text: 'OK',
        onClick: function (data) {
          console.log({ data })
          const year = $('#chart4_cboYear')
            .dxSelectBox('instance')
            .option('value')
          const activity = $('#bar-chart_cboSector')
            .dxSelectBox('instance')
            .option('value')
          const source = $('#chart4').dxChart('getDataSource')
          source.filter([['gsector', '=', activity], 'and', ['ano', '=', year]])

          source.load()

          const average =
            'Média: ' + $('#chart4').dxChart('getDataSource')._items[0].media

          $('#chart4 .dxc-legend text').text(average)
        },
      })
    })
  }
})
