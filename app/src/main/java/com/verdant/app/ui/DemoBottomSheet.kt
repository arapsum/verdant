package com.verdant.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.verdant.app.data.*
import com.verdant.app.ui.theme.VerdantColors as V

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoBottomSheet(panel: DemoPanel, onDismiss: () -> Unit, onPanel: (DemoPanel) -> Unit, onComplete: (String) -> Unit) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = V.Background,
    ) {
        Column(Modifier.fillMaxWidth().imePadding().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp).padding(bottom = 28.dp)) {
            Text(
                when (panel) {
                    DemoPanel.AddMoney -> "Add Money"
                    DemoPanel.Send -> "Send Money"
                    DemoPanel.Convert -> "Convert Currency"
                    DemoPanel.More -> "A little more possibility"
                    DemoPanel.Transactions -> "All Transactions"
                    DemoPanel.Search -> "Search Transactions"
                    DemoPanel.Notifications -> "Notifications"
                    DemoPanel.Card -> "Your card, your way"
                    DemoPanel.EditProfile -> "Personal Information"
                    DemoPanel.Budget -> "Your Monthly Budget"
                },
                style = MaterialTheme.typography.headlineSmall,
            )
            Spacer(Modifier.height(8.dp))
            when (panel) {
                DemoPanel.Transactions, DemoPanel.Search -> TransactionSheet(panel == DemoPanel.Search)
                DemoPanel.AddMoney, DemoPanel.Send, DemoPanel.Convert -> MoneySheet(panel, onComplete)
                DemoPanel.More -> {
                    Text("Everything you need for your next move.", style = MaterialTheme.typography.bodyMedium, color = V.Muted)
                    Spacer(Modifier.height(18.dp))
                    SettingsRow(Icons.Outlined.AccountBalance, "Bank details", "Your account at a glance") { onComplete("Demo account · Routing 021000021 · Account •••• 4382") }
                    SettingsRow(Icons.AutoMirrored.Outlined.ReceiptLong, "Statements", "Your monthly account activity") { onPanel(DemoPanel.Transactions) }
                    SettingsRow(Icons.Outlined.Savings, "Savings goals", "Make space for your future") { onPanel(DemoPanel.Budget) }
                    SettingsRow(Icons.Outlined.CreditCard, "Card settings", "Manage your Verdant card") { onPanel(DemoPanel.Card) }
                }
                DemoPanel.Notifications -> {
                    SettingsRow(Icons.Outlined.Savings, "You're doing great", "You're 12% under your August budget.") { onPanel(DemoPanel.Budget) }
                    SettingsRow(Icons.Outlined.AccountBalanceWallet, "Payday looks good on you", "$2,500.00 arrived in your account.") { onPanel(DemoPanel.Transactions) }
                    SettingsRow(Icons.Outlined.Security, "All safe and sound", "Your demo card is ready to use.") { onPanel(DemoPanel.Card) }
                }
                DemoPanel.Budget -> BudgetSheet(onComplete)
                DemoPanel.EditProfile -> ProfileSheet(onComplete)
                DemoPanel.Card -> CardSettings(onComplete)
            }
        }
    }
}

@Composable
private fun TransactionSheet(search: Boolean) {
    var query by rememberSaveable { mutableStateOf("") }
    Text("August 2026", style = MaterialTheme.typography.bodyMedium, color = V.Muted)
    Spacer(Modifier.height(18.dp))
    OutlinedTextField(
        value = query,
        onValueChange = { query = it },
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        leadingIcon = { Icon(Icons.Outlined.Search, null) },
        placeholder = { Text(if (search) "Search name or category" else "Find a transaction") },
        singleLine = true,
    )
    Spacer(Modifier.height(15.dp))
    val transactions = demoTransactions.filter { it.name.contains(query, true) || it.category.contains(query, true) }
    if (transactions.isEmpty()) {
        Column(Modifier.fillMaxWidth().padding(vertical = 36.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Outlined.SearchOff, null, Modifier.size(35.dp), tint = V.Muted)
            Spacer(Modifier.height(12.dp))
            Text("No transactions found", style = MaterialTheme.typography.titleMedium)
            Text("Try a different name or category.", style = MaterialTheme.typography.bodyMedium, color = V.Muted)
        }
    } else transactions.forEach { TransactionRow(it) }
}

@Composable
private fun MoneySheet(panel: DemoPanel, onComplete: (String) -> Unit) {
    var amount by rememberSaveable(panel) { mutableStateOf("") }
    var recipient by rememberSaveable { mutableStateOf("") }
    val value = amount.toDoubleOrNull()
    Text(
        when (panel) { DemoPanel.AddMoney -> "A little boost for your balance."; DemoPanel.Send -> "Good things are better shared."; else -> "A world of possibilities, one simple exchange." },
        style = MaterialTheme.typography.bodyMedium, color = V.Muted,
    )
    Spacer(Modifier.height(24.dp))
    if (panel == DemoPanel.Send) {
        OutlinedTextField(recipient, { recipient = it }, label = { Text("Name or email") }, singleLine = true, modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium)
        Spacer(Modifier.height(16.dp))
    }
    OutlinedTextField(
        amount,
        { input -> if (input.matches(Regex("\\d{0,7}(\\.\\d{0,2})?"))) amount = input },
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Amount in USD") },
        prefix = { Text("$ ") },
        placeholder = { Text("0.00") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true,
        shape = MaterialTheme.shapes.medium,
    )
    Spacer(Modifier.height(18.dp))
    if (panel == DemoPanel.Convert) {
        Surface(color = V.Mint, shape = MaterialTheme.shapes.medium) {
            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                Text("USD → EUR", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(8.dp))
                Text("€%.2f".format(java.util.Locale.US, (value ?: 0.0) * .92), style = MaterialTheme.typography.headlineMedium)
                Text("Illustrative rate · 1 USD = 0.92 EUR", style = MaterialTheme.typography.bodySmall, color = V.Muted)
            }
        }
    } else {
        Row(Modifier.fillMaxWidth().background(V.Mint, MaterialTheme.shapes.medium).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.AccountBalance, null, tint = V.Forest)
            Spacer(Modifier.width(12.dp))
            Column {
                Text(if (panel == DemoPanel.AddMoney) "Linked bank account" else "From your Verdant balance", style = MaterialTheme.typography.titleSmall)
                Text(if (panel == DemoPanel.AddMoney) "Checking •••• 2094" else "$12,480.50 available", style = MaterialTheme.typography.bodySmall, color = V.Muted)
            }
        }
    }
    Spacer(Modifier.height(24.dp))
    PrimaryButton(
        "Preview ${when (panel) { DemoPanel.AddMoney -> "deposit"; DemoPanel.Send -> "transfer"; else -> "exchange" }}",
        onClick = { onComplete("Demo ${when (panel) { DemoPanel.AddMoney -> "deposit"; DemoPanel.Send -> "transfer"; else -> "exchange" }} of ${money(value ?: 0.0)} previewed. No money was moved.") },
        enabled = value != null && value > 0 && (panel != DemoPanel.Send || recipient.isNotBlank()),
        arrow = true,
    )
    Text("UI demo · No real money is moved", style = MaterialTheme.typography.bodySmall, color = V.Muted, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 12.dp))
}

@Composable
private fun BudgetSheet(onComplete: (String) -> Unit) {
    var budget by rememberSaveable { mutableStateOf("860") }
    Text("A little planning goes a long way.", style = MaterialTheme.typography.bodyMedium, color = V.Muted)
    Spacer(Modifier.height(24.dp))
    Text("$754.33", style = MaterialTheme.typography.displaySmall)
    Text("spent this month", style = MaterialTheme.typography.bodyMedium, color = V.Muted)
    Spacer(Modifier.height(18.dp))
    LinearProgressIndicator(progress = { .877f }, modifier = Modifier.fillMaxWidth().height(7.dp), color = V.Forest, trackColor = V.Mint)
    Spacer(Modifier.height(24.dp))
    OutlinedTextField(budget, { if (it.all(Char::isDigit) && it.length <= 7) budget = it }, label = { Text("Monthly budget in USD") }, prefix = { Text("$ ") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth(), singleLine = true, shape = MaterialTheme.shapes.medium)
    Spacer(Modifier.height(24.dp))
    PrimaryButton("Preview budget", { onComplete("Demo budget of ${money(budget.toDoubleOrNull() ?: 0.0)} previewed.") }, enabled = (budget.toDoubleOrNull() ?: 0.0) > 0)
}

@Composable
private fun ProfileSheet(onComplete: (String) -> Unit) {
    var name by rememberSaveable { mutableStateOf("Arman Ahmed") }
    var email by rememberSaveable { mutableStateOf("arman.ahmed@example.com") }
    Spacer(Modifier.height(16.dp))
    OutlinedTextField(name, { name = it }, label = { Text("Full name") }, modifier = Modifier.fillMaxWidth(), singleLine = true, shape = MaterialTheme.shapes.medium)
    Spacer(Modifier.height(16.dp))
    OutlinedTextField(email, { email = it }, label = { Text("Email address") }, modifier = Modifier.fillMaxWidth(), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), shape = MaterialTheme.shapes.medium)
    Spacer(Modifier.height(24.dp))
    PrimaryButton("Preview changes", { onComplete("Profile preview ready for $name. Demo data is unchanged.") }, enabled = name.isNotBlank() && email.contains('@'))
}

@Composable
private fun CardSettings(onComplete: (String) -> Unit) {
    var online by rememberSaveable { mutableStateOf(true) }
    var contactless by rememberSaveable { mutableStateOf(true) }
    Text("Verdant debit · •••• 4382", style = MaterialTheme.typography.bodyMedium, color = V.Muted)
    Spacer(Modifier.height(22.dp))
    listOf("Online payments" to online, "Contactless payments" to contactless).forEachIndexed { index, (label, checked) ->
        Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            Switch(checked, { if (index == 0) online = it else contactless = it }, modifier = Modifier.semantics { contentDescription = label })
        }
    }
    Spacer(Modifier.height(24.dp))
    PrimaryButton("Preview card settings", { onComplete("Card settings previewed. This is a demo card.") })
}
