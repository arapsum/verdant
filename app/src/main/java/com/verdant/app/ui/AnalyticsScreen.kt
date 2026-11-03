package com.verdant.app.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.IntOffset
import com.verdant.app.data.*
import com.verdant.app.ui.theme.VerdantColors as V
import com.verdant.app.ui.theme.VerdantTheme

@Composable
fun AnalyticsScreen(onBack: () -> Unit, onPanel: (DemoPanel) -> Unit) {
    var filter by rememberSaveable { mutableIntStateOf(0) }
    var month by rememberSaveable { mutableStateOf("Aug 2026") }
    var monthMenu by remember { mutableStateOf(false) }
    val filters = listOf("Spending", "Income", "Savings", "Goals")
    val categories = when (filter) { 1 -> incomeCategories; 2, 3 -> savingsCategories; else -> spendingCategories }
    val currentTotal = when (filter) { 1 -> 3472.22; 2 -> 2840.00; 3 -> 6500.00; else -> 754.33 }
    val total = currentTotal * when (month) { "Jul 2026" -> .88; "Jun 2026" -> .76; else -> 1.0 }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp).padding(top = 12.dp, bottom = 12.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onBack, Modifier.size(48.dp)) { Icon(Icons.AutoMirrored.Outlined.ArrowBack, "Back to home", Modifier.size(23.dp)) }
            Text("Analytics", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            RoundIconButton(Icons.Outlined.CalendarMonth, "Choose month", { monthMenu = true })
        }
        Spacer(Modifier.height(22.dp))
        Row(Modifier.fillMaxWidth().heightIn(min = 44.dp).background(V.Mint, CircleShape), verticalAlignment = Alignment.CenterVertically) {
            filters.forEachIndexed { index, label ->
                val selected = filter == index
                TextButton(
                    onClick = { filter = index },
                    modifier = Modifier.weight(if (index == 0) 1.15f else 1f).heightIn(min = 48.dp).semantics { this.selected = selected; role = Role.Tab },
                    shape = CircleShape,
                    colors = ButtonDefaults.textButtonColors(containerColor = if (selected) V.Forest else Color.Transparent, contentColor = if (selected) Color.White else V.Ink),
                    contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                ) { Text(label, style = MaterialTheme.typography.labelMedium) }
            }
        }
        Spacer(Modifier.height(20.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Your ${filters[filter]}", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            Box {
                TextButton({ monthMenu = true }, contentPadding = PaddingValues(start = 8.dp)) {
                    Text(month, style = MaterialTheme.typography.bodyMedium, color = V.Ink)
                    Spacer(Modifier.width(5.dp))
                    Icon(Icons.Outlined.KeyboardArrowDown, null, Modifier.size(18.dp), tint = V.Ink)
                }
                DropdownMenu(expanded = monthMenu, onDismissRequest = { monthMenu = false }) {
                    listOf("Aug 2026", "Jul 2026", "Jun 2026").forEach { option ->
                        DropdownMenuItem(text = { Text(option) }, onClick = { month = option; monthMenu = false })
                    }
                }
            }
        }
        SpendingDonut(
            categories,
            total,
            when (filter) { 1 -> "Total Income"; 2 -> "Total Saved"; 3 -> "Goal Progress"; else -> "Total Spent" },
            Modifier.align(Alignment.CenterHorizontally).size(188.dp).padding(5.dp),
        )
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(23.dp)) {
            listOf(categories.take(3), categories.drop(3)).forEach { column ->
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    column.forEach { category ->
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(9.dp).background(category.color, CircleShape))
                            Spacer(Modifier.width(8.dp))
                            Text(category.name, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                            Text("${category.percent}%", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(25.dp))
        BudgetInsight(filter) { onPanel(DemoPanel.Budget) }
        Spacer(Modifier.height(20.dp))
        Text("${if (filter == 3) "Goal" else filters[filter]} Trend", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(5.dp))
        TrendChart(total, filter)
    }
}

@Composable
private fun SpendingDonut(categories: List<ChartCategory>, total: Double, label: String, modifier: Modifier) {
    Box(modifier.semantics { contentDescription = "$label ${money(total)}. " + categories.joinToString { "${it.name} ${it.percent} percent" } }, contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = 20.dp.toPx()
            val padding = stroke / 2 + 2.dp.toPx()
            val arcSize = Size(size.width - padding * 2, size.height - padding * 2)
            var start = -86f
            categories.forEach { category ->
                val sweep = category.percent / 100f * 360f
                drawArc(
                    color = category.color,
                    startAngle = start + 1.7f,
                    sweepAngle = sweep - 4f,
                    useCenter = false,
                    topLeft = Offset(padding, padding),
                    size = arcSize,
                    style = Stroke(stroke, cap = StrokeCap.Round),
                )
                start += sweep
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(money(total), style = MaterialTheme.typography.headlineSmall)
            Text(label, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun BudgetInsight(filter: Int, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clip(MaterialTheme.shapes.medium).background(V.Mint).clickable(onClick = onClick).padding(horizontal = 15.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LeafMark(Modifier.size(38.dp))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(when (filter) { 1 -> "Your income is growing!"; 2, 3 -> "A little closer to your dreams!"; else -> "You're 12% under budget!" }, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text(when (filter) { 1 -> "Up 8.5% compared to last month."; 2, 3 -> "Keep going. Every little bit adds up."; else -> "Great job! managing your spending\nthis month." }, style = MaterialTheme.typography.bodySmall, color = V.Ink.copy(alpha = .67f))
        }
        Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, null, Modifier.size(21.dp), tint = V.Forest)
    }
}

@Composable
private fun TrendChart(total: Double, filter: Int) {
    var selected by rememberSaveable(filter) { mutableIntStateOf(5) }
    val labels = listOf("Mar", "Apr", "May", "Jun", "Jul", "Aug")
    val ratios = listOf(.55f, .66f, .72f, .61f, .8f, 1f)
    Row(Modifier.fillMaxWidth().height(128.dp)) {
        BoxWithConstraints(Modifier.weight(1f).fillMaxHeight()) {
            val tooltipWidth = 78.dp
            val barWidth = (maxWidth - 50.dp) / 6
            val tooltipCenter = barWidth / 2 + (barWidth + 10.dp) * selected
            val tooltipLeft = (tooltipCenter - tooltipWidth / 2).coerceIn(0.dp, (maxWidth - tooltipWidth).coerceAtLeast(0.dp))
            Row(Modifier.fillMaxSize().padding(top = 37.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            labels.forEachIndexed { index, label ->
                val active = selected == index
                val height by animateFloatAsState(ratios[index] * 52f, tween(220), label = "Trend bar")
                Column(
                    Modifier.weight(1f).fillMaxHeight().clip(RoundedCornerShape(6.dp)).clickable { selected = index }.semantics { contentDescription = "$label ${money(total * ratios[index])}"; this.selected = active },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom,
                ) {
                    Box(Modifier.width(26.dp).height(height.dp).background(if (active) V.Forest else V.Sage, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp, bottomStart = 2.dp, bottomEnd = 2.dp)))
                    Spacer(Modifier.height(6.dp))
                    Text(label, style = MaterialTheme.typography.labelSmall, color = if (active) V.Ink else V.Muted)
                }
            }
            }
            Column(
                Modifier.offset { IntOffset(tooltipLeft.roundToPx(), (69f - ratios[selected] * 52f).dp.roundToPx()) }.width(tooltipWidth),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(Modifier.background(V.Forest, RoundedCornerShape(7.dp)).padding(horizontal = 7.dp, vertical = 4.dp)) {
                    Text(money(total * ratios[selected]), style = MaterialTheme.typography.labelSmall, color = Color.White, maxLines = 1)
                }
                Canvas(Modifier.size(10.dp, 5.dp)) {
                    drawPath(Path().apply { moveTo(0f, 0f); lineTo(size.width, 0f); lineTo(size.width / 2, size.height); close() }, V.Forest)
                }
            }
        }
        Column(
            Modifier.width(39.dp).fillMaxHeight().padding(top = 9.dp, bottom = 19.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.End,
        ) {
            listOf("1.5K", "1K", "500", "0").forEach { label -> Text(label, style = MaterialTheme.typography.labelSmall, color = V.Muted) }
        }
    }
}

@Preview(name = "03 · Analytics", widthDp = 393, heightDp = 852, showSystemUi = true)
@Composable
private fun AnalyticsPreview() { VerdantTheme { PreviewShell(Destination.Analytics) { AnalyticsScreen({}, {}) } } }
