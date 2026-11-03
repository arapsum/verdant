package com.verdant.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.verdant.app.data.DemoPanel
import com.verdant.app.data.demoTransactions
import com.verdant.app.ui.theme.VerdantColors as V

@Composable
fun CardsScreen(onPanel: (DemoPanel) -> Unit) {
    var frozen by rememberSaveable { mutableStateOf(false) }
    var showDetails by rememberSaveable { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Your Cards", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f))
            RoundIconButton(Icons.Outlined.Add, "Add a card", { onPanel(DemoPanel.Card) })
        }
        Spacer(Modifier.height(26.dp))
        Box(
            Modifier.fillMaxWidth().height(210.dp).clip(MaterialTheme.shapes.large).background(Brush.linearGradient(listOf(V.Forest, V.DeepForest))).padding(24.dp),
        ) {
            Column(Modifier.fillMaxSize()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LeafMark(Modifier.size(28.dp), light = true)
                    Spacer(Modifier.width(8.dp))
                    Text("verdant", style = MaterialTheme.typography.titleLarge, color = Color.White)
                    Spacer(Modifier.weight(1f))
                    Text(if (frozen) "FROZEN" else "DEBIT", style = MaterialTheme.typography.labelSmall, color = Color(0xFFD3E7DB))
                }
                Spacer(Modifier.weight(1f))
                Icon(Icons.Outlined.Memory, null, Modifier.size(32.dp), tint = V.Gold)
                Spacer(Modifier.height(14.dp))
                Text(if (showDetails) "4829  1048  2084  4382" else "••••  ••••  ••••  4382", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Medium, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(14.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("ARMAN AHMED", style = MaterialTheme.typography.labelSmall, color = Color(0xFFD3E7DB))
                    Text("08/29     VISA", style = MaterialTheme.typography.labelMedium, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton({ showDetails = !showDetails }, modifier = Modifier.weight(1f).heightIn(min = 52.dp)) {
                Icon(if (showDetails) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility, null, Modifier.size(19.dp))
                Spacer(Modifier.width(8.dp))
                Text(if (showDetails) "Hide details" else "View details", style = MaterialTheme.typography.labelMedium)
            }
            FilledTonalButton({ frozen = !frozen }, modifier = Modifier.weight(1f).heightIn(min = 52.dp)) {
                Icon(Icons.Outlined.AcUnit, null, Modifier.size(19.dp))
                Spacer(Modifier.width(8.dp))
                Text(if (frozen) "Unfreeze" else "Freeze card", style = MaterialTheme.typography.labelMedium)
            }
        }
        Spacer(Modifier.height(26.dp))
        SettingsRow(Icons.Outlined.Tune, "Card settings", "Limits and online payments") { onPanel(DemoPanel.Card) }
        SettingsRow(Icons.Outlined.Security, "Security", "You're in control") { onPanel(DemoPanel.Card) }
        Spacer(Modifier.height(20.dp))
        SectionHeading("Card Activity", "See all") { onPanel(DemoPanel.Transactions) }
        demoTransactions.filter { it.amount < 0 }.take(3).forEach { TransactionRow(it) { onPanel(DemoPanel.Transactions) } }
    }
}

@Composable
fun ProfileScreen(onPanel: (DemoPanel) -> Unit, onReplayOnboarding: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp)) {
        Text("Profile", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(top = 12.dp))
        Spacer(Modifier.height(32.dp))
        Avatar(modifier = Modifier.align(Alignment.CenterHorizontally), size = 84)
        Spacer(Modifier.height(14.dp))
        Text("Arman Ahmed", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.align(Alignment.CenterHorizontally))
        Text("arman.ahmed@example.com", style = MaterialTheme.typography.bodyMedium, color = V.Muted, modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(Modifier.height(18.dp))
        FilledTonalButton({ onPanel(DemoPanel.EditProfile) }, modifier = Modifier.align(Alignment.CenterHorizontally)) { Text("Edit profile") }
        Spacer(Modifier.height(30.dp))
        SettingsRow(Icons.Outlined.PersonOutline, "Personal information", "Your details, all in one place") { onPanel(DemoPanel.EditProfile) }
        SettingsRow(Icons.Outlined.NotificationsNone, "Notifications", "Stay in the know") { onPanel(DemoPanel.Notifications) }
        SettingsRow(Icons.Outlined.AccountBalanceWallet, "Monthly budget", "$860.00 spending budget") { onPanel(DemoPanel.Budget) }
        SettingsRow(Icons.Outlined.AutoAwesome, "Welcome to Verdant", "Replay the introduction", onReplayOnboarding)
        Spacer(Modifier.height(35.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            LeafMark(Modifier.size(22.dp))
            Spacer(Modifier.width(7.dp))
            Text("Made for better days.", style = MaterialTheme.typography.bodySmall, color = V.Muted)
        }
        Text("UI demo · All data is illustrative", style = MaterialTheme.typography.bodySmall, color = V.Muted, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 12.dp))
    }
}

@Composable
internal fun SettingsRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(MaterialTheme.shapes.small).clickable(onClick = onClick).padding(vertical = 15.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(43.dp).background(V.Mint, CircleShape), contentAlignment = Alignment.Center) { Icon(icon, null, Modifier.size(22.dp), tint = V.Forest) }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = V.Muted)
        }
        Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, null, Modifier.size(20.dp), tint = V.Muted)
    }
}
