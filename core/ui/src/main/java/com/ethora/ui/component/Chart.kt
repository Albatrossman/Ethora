package com.ethora.ui.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ethora.domain.util.toCurrency
import ir.ehsannarmani.compose_charts.ColumnChart
import ir.ehsannarmani.compose_charts.models.BarProperties
import ir.ehsannarmani.compose_charts.models.Bars
import ir.ehsannarmani.compose_charts.models.DividerProperties
import ir.ehsannarmani.compose_charts.models.GridProperties
import ir.ehsannarmani.compose_charts.models.HorizontalIndicatorProperties
import ir.ehsannarmani.compose_charts.models.IndicatorPosition
import ir.ehsannarmani.compose_charts.models.LabelHelperProperties
import ir.ehsannarmani.compose_charts.models.LabelProperties
import ir.ehsannarmani.compose_charts.models.StrokeStyle

@Composable
fun Chart(
    data: List<Double>,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary
) {
    ColumnChart(
        data = remember(key1 = data) {
            data.map {
                Bars(
                    label = "",
                    values = listOf(
                        Bars.Data(
                            value = it,
                            color = Brush.verticalGradient(colors = listOf(color, color))
                        )
                    )
                )
            }
        },
        modifier = modifier,
        barProperties = BarProperties(
            cornerRadius = Bars.Data.Radius.Circular(radius = 64.dp)
        ),
        gridProperties = GridProperties(
            xAxisProperties = GridProperties.AxisProperties(style = StrokeStyle.Dashed()),
            yAxisProperties = GridProperties.AxisProperties(enabled = false)
        ),
        indicatorProperties = HorizontalIndicatorProperties(
            textStyle = MaterialTheme.typography.bodySmall.copy(
                color = MaterialTheme.colorScheme.onBackground
            ),
            position = IndicatorPosition.Horizontal.End,
            contentBuilder = { it.toCurrency() }
        ),
        dividerProperties = DividerProperties(enabled = false),
        labelProperties = LabelProperties(enabled = false),
        labelHelperProperties = LabelHelperProperties(enabled = false)

    )
}