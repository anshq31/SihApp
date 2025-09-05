package com.example.projectt.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projectt.ui.theme.*
import kotlin.math.*

@Composable
fun HazardTypesDistributionChart(
    modifier: Modifier = Modifier
) {
    val chartData = listOf(
        ChartSegment("Tsunami", 15f, ChartTsunami),
        ChartSegment("Storm Surge", 25f, ChartStormSurge),
        ChartSegment("High Waves", 20f, ChartHighWaves),
        ChartSegment("Swell Surge", 8f, ChartSwellSurge),
        ChartSegment("Normal", 32f, Color(0xFF5A7A7A))
    )

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(
                modifier = Modifier.size(200.dp)
            ) {
                drawDonutChart(chartData)
            }
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 8.dp)
        ) {
            items(chartData) { segment ->
                HazardLegendItem(
                    color = segment.color,
                    label = segment.label
                )
            }
        }
    }
}

@Composable
fun HazardTrendsOverTimeChart(
    modifier: Modifier = Modifier
) {
    val tsunamiData = listOf(2f, 4f, 1f, 8f, 2f, 1f, 15f)
    val stormSurgeData = listOf(5f, 8f, 12f, 15f, 18f, 25f, 28f)
    val highWavesData = listOf(10f, 15f, 22f, 30f, 32f, 33f, 34f)
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug")

    val isSystemInDark = isSystemInDarkTheme()
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 8.dp)
        ) {
            items(
                listOf(
                    Pair(ChartTsunami, "Tsunami"),
                    Pair(ChartStormSurge, "Storm Surge"),
                    Pair(ChartHighWaves, "High Waves")
                )
            ) { (color, label) ->
                HazardLegendItem(color = color, label = label)
            }
        }

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .drawBehind {
                    val paint = Paint().asFrameworkPaint().apply {
                        color = if (isSystemInDark) 0xFF7A7A7A.toInt() else 0xFF9E9E9E.toInt()
                        textSize = 24f
                        typeface = android.graphics.Typeface.DEFAULT
                    }

                    for (i in 0..7) {
                        val y = size.height - (i * size.height / 7)
                        val value = (i * 5).toString()
                        drawContext.canvas.nativeCanvas.drawText(
                            value,
                            16f,
                            y + 8f,
                            paint
                        )

                        drawLine(
                            color = Color(0xFF393B3C),
                            start = Offset(60f, y),
                            end = Offset(size.width - 20f, y),
                            strokeWidth = 1.dp.toPx()
                        )
                    }

                    months.forEachIndexed { index, month ->
                        val x = 60f + (index * (size.width - 80f) / (months.size - 1))
                        drawContext.canvas.nativeCanvas.drawText(
                            month,
                            x - 20f,
                            size.height + 30f,
                            paint
                        )
                    }
                }
        ) {
            drawMultiLineChart(
                listOf(
                    LineData(tsunamiData, ChartTsunami),
                    LineData(stormSurgeData, ChartStormSurge),
                    LineData(highWavesData, ChartHighWaves)
                )
            )
        }
    }
}

@Composable
fun LocationWiseFrequencyChart(
    modifier: Modifier = Modifier
) {
    val locationData = listOf(
        BarData("Chennai", 23f, ChartTsunami),
        BarData("Mumbai", 18f, ChartStormSurge),
        BarData("Kochi", 15f, ChartHighWaves),
        BarData("Kolkata", 12f, ChartSwellSurge),
        BarData("Paradip", 10f, Color(0xFF5A7A7A)),
        BarData("Goa", 8f, ChartHighWaves)
    )
    val isSystemInDark = isSystemInDarkTheme()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .drawBehind {
                    val paint = Paint().asFrameworkPaint().apply {
                        color = if (isSystemInDark) 0xFF7A7A7A.toInt() else 0xFF9E9E9E.toInt()
                        textSize = 24f
                        typeface = android.graphics.Typeface.DEFAULT
                    }

                    for (i in 0..5) {
                        val y = size.height - 40f - (i * (size.height - 80f) / 5)
                        val value = (i * 5).toString()
                        drawContext.canvas.nativeCanvas.drawText(
                            value,
                            16f,
                            y + 8f,
                            paint
                        )

                        drawLine(
                            color = Color(0xFF393B3C),
                            start = Offset(60f, y),
                            end = Offset(size.width - 20f, y),
                            strokeWidth = 1.dp.toPx()
                        )
                    }
                }
        ) {
            drawBarChart(locationData)
        }

        LazyRow(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            items(locationData) { bar ->
                Text(
                    text = bar.label,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = if (isSystemInDarkTheme()) TextSecondary else TextSecondaryLight,
                        fontSize = 12.sp
                    )
                )
            }
        }
    }
}

@Composable
fun MonthlyTrendAnalysisChart(
    modifier: Modifier = Modifier
) {
    val monthlyData = listOf(
        5f, 8f, 12f, 18f, 25f, 32f, 28f, 22f, 15f, 10f, 7f, 6f
    )
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
    val colors = listOf(
        ChartTsunami, ChartStormSurge, ChartHighWaves, ChartSwellSurge,
        ChartTsunami, ChartStormSurge, ChartHighWaves, ChartSwellSurge,
        ChartTsunami, ChartStormSurge, ChartHighWaves, ChartSwellSurge
    )
    val isSystemInDark = isSystemInDarkTheme()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .drawBehind {
                    val paint = Paint().asFrameworkPaint().apply {
                        color = if (isSystemInDark) 0xFF7A7A7A.toInt() else 0xFF9E9E9E.toInt()
                        textSize = 20f
                        typeface = android.graphics.Typeface.DEFAULT
                    }

                    for (i in 0..6) {
                        val y = size.height - 40f - (i * (size.height - 80f) / 6)
                        val value = (i * 5).toString()
                        drawContext.canvas.nativeCanvas.drawText(
                            value,
                            16f,
                            y + 6f,
                            paint
                        )

                        drawLine(
                            color = Color(0xFF393B3C),
                            start = Offset(50f, y),
                            end = Offset(size.width - 20f, y),
                            strokeWidth = 1.dp.toPx()
                        )
                    }
                }
        ) {
            drawMonthlyBarChart(monthlyData, colors)
        }

        LazyRow(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            items(months) { month ->
                Text(
                    text = month,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = if (isSystemInDarkTheme()) TextSecondary else TextSecondaryLight,
                        fontSize = 10.sp
                    )
                )
            }
        }
    }
}

data class ChartSegment(val label: String, val value: Float, val color: Color)
data class LineData(val points: List<Float>, val color: Color)
data class BarData(val label: String, val value: Float, val color: Color)

private fun DrawScope.drawDonutChart(segments: List<ChartSegment>) {
    val total = segments.sumOf { it.value.toDouble() }.toFloat()
    val center = size.center
    val radius = size.minDimension / 2 * 0.8f
    val innerRadius = radius * 0.6f

    var startAngle = -90f

    segments.forEach { segment ->
        val sweepAngle = (segment.value / total) * 360f

        val path = Path().apply {
            addArc(
                oval = androidx.compose.ui.geometry.Rect(
                    center = center,
                    radius = radius
                ),
                startAngleDegrees = startAngle,
                sweepAngleDegrees = sweepAngle
            )
            addArc(
                oval = androidx.compose.ui.geometry.Rect(
                    center = center,
                    radius = innerRadius
                ),
                startAngleDegrees = startAngle + sweepAngle,
                sweepAngleDegrees = -sweepAngle
            )
            close()
        }

        drawPath(
            path = path,
            color = segment.color
        )

        startAngle += sweepAngle
    }
}

private fun DrawScope.drawMultiLineChart(lines: List<LineData>) {
    val maxValue = lines.flatMap { it.points }.maxOrNull() ?: 1f
    val chartWidth = size.width - 80f
    val chartHeight = size.height - 60f
    val startX = 60f
    val startY = 20f

    lines.forEach { lineData ->
        val path = Path()
        val points = mutableListOf<Offset>()

        lineData.points.forEachIndexed { index, value ->
            val x = startX + (index * chartWidth / (lineData.points.size - 1))
            val y = startY + chartHeight - (value / maxValue * chartHeight)
            points.add(Offset(x, y))

            if (index == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }
        }

        drawPath(
            path = path,
            color = lineData.color,
            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
        )

        points.forEach { point ->
            drawCircle(
                color = lineData.color,
                radius = 4.dp.toPx(),
                center = point
            )
            drawCircle(
                color = Color.White,
                radius = 2.dp.toPx(),
                center = point
            )
        }
    }
}

private fun DrawScope.drawBarChart(bars: List<BarData>) {
    val maxValue = bars.maxOfOrNull { it.value } ?: 1f
    val barWidth = (size.width - 100f) / bars.size * 0.7f
    val chartHeight = size.height - 80f
    val startX = 60f
    val startY = 40f

    bars.forEachIndexed { index, bar ->
        val barHeight = (bar.value / maxValue) * chartHeight
        val x = startX + (index * (size.width - 100f) / bars.size)
        val y = startY + chartHeight - barHeight

        drawRoundRect(
            color = bar.color,
            topLeft = Offset(x, y),
            size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(4.dp.toPx())
        )
    }
}

private fun DrawScope.drawMonthlyBarChart(data: List<Float>, colors: List<Color>) {
    val maxValue = data.maxOrNull() ?: 1f
    val barWidth = (size.width - 80f) / data.size * 0.6f
    val chartHeight = size.height - 80f
    val startX = 60f
    val startY = 40f

    data.forEachIndexed { index, value ->
        val barHeight = (value / maxValue) * chartHeight
        val x = startX + (index * (size.width - 80f) / data.size)
        val y = startY + chartHeight - barHeight

        drawRoundRect(
            color = colors[index],
            topLeft = Offset(x, y),
            size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(4.dp.toPx())
        )
    }
}



data class HazardTypeDistributionItem(
    val label: String,
    val value: Float,
    val color: Color
)


@Composable
fun HazardTypeDonutChart(
    modifier: Modifier = Modifier,
    data: List<HazardTypeDistributionItem> = listOf(
        HazardTypeDistributionItem("Tsunami", 20f, ChartTsunami),
        HazardTypeDistributionItem("Storm Surge", 25f, ChartStormSurge),
        HazardTypeDistributionItem("High Waves", 22f, ChartHighWaves),
        HazardTypeDistributionItem("Swell Surge", 13f, ChartSwellSurge),
        HazardTypeDistributionItem("Normal", 20f, ChartNormal)
    )
) {
    val total = data.sumOf { it.value.toDouble() }.toFloat()
    val donutThickness = 56.dp
    val legendItems = data
    val isDarkTheme = isSystemInDarkTheme()
    val bgvolor = MaterialTheme.colorScheme.background

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        Spacer(Modifier.height(16.dp))
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxWidth()) {
            Canvas(modifier = Modifier.size(220.dp)) {
                val diameter = size.minDimension
                val innerRadius = diameter / 2 - donutThickness.toPx()
                var startAngle = -90f

                data.forEach { item ->
                    val sweep = 360f * (item.value / total)
                    drawArc(
                        color = item.color,
                        startAngle = startAngle,
                        sweepAngle = sweep,
                        useCenter = false,
                        topLeft = Offset((size.width - diameter) / 2, (size.height - diameter) / 2),
                        size = Size(diameter, diameter),
                        style = Stroke(width = donutThickness.toPx())
                    )

                    startAngle = startAngle + sweep
                }

                drawCircle(
                    color = bgvolor,
                    radius = innerRadius,
                    center = Offset(size.width / 2, size.height / 2)
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            legendItems.forEach { item ->
                DonutLegendItem(label = item.label, color = item.color)
            }
        }
    }
}

@Composable
private fun DonutLegendItem(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(end = 10.dp)) {
        Box(
            Modifier
                .size(22.dp)
                .background(color, shape = CircleShape)
        )
        Spacer(Modifier.width(8.dp))
        Text(label, color = color, style = MaterialTheme.typography.bodyLarge)
    }
}