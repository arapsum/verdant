package com.verdant.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.verdant.app.data.DemoPanel
import com.verdant.app.data.demoTransactions
import com.verdant.app.ui.theme.VerdantColors as V
import com.verdant.app.ui.theme.VerdantTheme

@Composable
fun HomeScreen(onPanel: (DemoPanel) -> Unit, onProfile: () -> Unit = {}) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp).padding(top = 16.dp, bottom = 16.dp),
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Avatar(Modifier.clip(CircleShape).clickable(onClick = onProfile))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("Good morning,", style = MaterialTheme.typography.bodyLarge)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Arman", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.width(5.dp))
                    Icon(Icons.Outlined.WavingHand, null, Modifier.size(17.dp), tint = Color(0xFFE6B74F))
                }
            }
            RoundIconButton(Icons.Outlined.Search, "Search transactions", { onPanel(DemoPanel.Search) })
            Spacer(Modifier.width(5.dp))
            RoundIconButton(Icons.Outlined.NotificationsNone, "Notifications", { onPanel(DemoPanel.Notifications) }, badge = true)
        }
        Spacer(Modifier.height(22.dp))
        BalanceCard()
        Spacer(Modifier.height(22.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            QuickAction("Add Money", Icons.Outlined.Add) { onPanel(DemoPanel.AddMoney) }
            QuickAction("Send", Icons.AutoMirrored.Outlined.Send) { onPanel(DemoPanel.Send) }
            QuickAction("Convert", Icons.Outlined.SyncAlt) { onPanel(DemoPanel.Convert) }
            QuickAction("More", Icons.Outlined.MoreHoriz) { onPanel(DemoPanel.More) }
        }
        Spacer(Modifier.height(22.dp))
        SectionHeading("Recent Transactions", "See all") { onPanel(DemoPanel.Transactions) }
        Spacer(Modifier.height(2.dp))
        Surface(color = Color.White, shape = MaterialTheme.shapes.large) {
            Column(Modifier.padding(horizontal = 7.dp, vertical = 2.dp)) {
                demoTransactions.take(4).forEachIndexed { index, transaction ->
                    TransactionRow(transaction) { onPanel(DemoPanel.Transactions) }
                    if (index < 3) HorizontalDivider(Modifier.padding(start = 58.dp), color = V.Line.copy(alpha = .8f))
                }
            }
        }
    }
}

@Composable
fun BalanceCard(modifier: Modifier = Modifier, cardNumber: Boolean = false) {
    var visible by rememberSaveable { mutableStateOf(true) }
    Box(
        modifier.fillMaxWidth().height(156.dp).clip(MaterialTheme.shapes.large).background(
            Brush.linearGradient(listOf(Color(0xFF0B4B3C), Color(0xFF185C49), Color(0xFF073F33)), start = Offset.Zero, end = Offset(800f, 600f)),
        ),
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawCircle(Brush.radialGradient(listOf(Color(0xFF65B893).copy(alpha = .12f), Color.Transparent)), radius = size.width * .52f, center = Offset(size.width * .69f, 0f))
        }
        Column(Modifier.padding(start = 21.dp, top = 15.dp, end = 20.dp, bottom = 18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(if (cardNumber) "Verdant debit" else "Total Balance", color = Color.White, style = MaterialTheme.typography.titleMedium)
                IconButton({ visible = !visible }, modifier = Modifier.size(36.dp)) {
                    Icon(if (visible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff, if (visible) "Hide balance" else "Show balance", Modifier.size(17.dp), tint = Color.White.copy(alpha = .9f))
                }
                Spacer(Modifier.weight(1f))
                Icon(Icons.Outlined.SignalCellularAlt, null, Modifier.size(25.dp), tint = Color.White)
            }
            Spacer(Modifier.height(2.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(if (visible) "$12,480" else "••,•••", style = MaterialTheme.typography.displayMedium, color = Color.White)
                Text(if (visible) ".50" else ".••", style = MaterialTheme.typography.headlineSmall, color = Color.White, modifier = Modifier.padding(bottom = 4.dp))
            }
            Spacer(Modifier.weight(1f))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Row(Modifier.background(Color(0xFF167B4C), MaterialTheme.shapes.small).padding(horizontal = 6.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.ArrowDropUp, null, Modifier.size(15.dp), tint = Color(0xFF7FEA98))
                    Text("+12.6%", color = Color(0xFFCEFFDC), style = MaterialTheme.typography.labelMedium)
                }
                Spacer(Modifier.width(8.dp))
                Text("vs last month", color = Color(0xFFDBEBE1), style = MaterialTheme.typography.bodySmall)
            }
        }
        BalanceSparkline(Modifier.align(Alignment.BottomEnd).padding(end = 18.dp, bottom = 23.dp).size(96.dp, 64.dp))
    }
}

@Composable
private fun BalanceSparkline(modifier: Modifier) {
    Canvas(modifier) {
        val values = listOf(.16f, .32f, .28f, .35f, .53f, .46f, .61f, .56f, .73f, .66f, .89f)
        val line = Path()
        values.forEachIndexed { index, value ->
            val x = size.width * index / values.lastIndex
            val y = size.height * (1f - value)
            if (index == 0) line.moveTo(x, y) else {
                val previousX = size.width * (index - 1) / values.lastIndex
                val previousY = size.height * (1f - values[index - 1])
                line.cubicTo((previousX + x) / 2, previousY, (previousX + x) / 2, y, x, y)
            }
        }
        val fill = Path().apply { addPath(line); lineTo(size.width, size.height); lineTo(0f, size.height); close() }
        drawPath(fill, Brush.verticalGradient(listOf(Color(0xFF42BE8B).copy(alpha = .35f), Color.Transparent)))
        drawPath(line, Color(0xFF3EB58A).copy(alpha = .85f), style = Stroke(1.7.dp.toPx(), cap = StrokeCap.Round))
    }
}

@Composable
private fun QuickAction(label: String, icon: ImageVector, onClick: () -> Unit) {
    Column(
        Modifier.width(74.dp).clip(MaterialTheme.shapes.medium).clickable(onClick = onClick).padding(vertical = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.fillMaxWidth().height(52.dp).background(V.PaleMint, CircleShape), contentAlignment = Alignment.Center) {
            Icon(icon, null, Modifier.size(27.dp), tint = V.Forest)
        }
        Spacer(Modifier.height(8.dp))
        Text(label, style = MaterialTheme.typography.labelMedium)
    }
}

@Preview(name = "02 · Home", widthDp = 393, heightDp = 852, showSystemUi = true)
@Composable
private fun HomePreview() { VerdantTheme { PreviewShell { HomeScreen({}) } } }
