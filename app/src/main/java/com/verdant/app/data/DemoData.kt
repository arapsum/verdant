package com.verdant.app.data

import androidx.compose.ui.graphics.Color
import com.verdant.app.ui.theme.VerdantColors
import java.text.NumberFormat
import java.util.Locale

enum class Destination(val label: String) { Home("Home"), Analytics("Analytics"), Cards("Cards"), Profile("Profile") }
enum class DemoPanel { AddMoney, Send, Convert, More, Transactions, Search, Notifications, Card, EditProfile, Budget }
enum class Merchant { Netflix, Salary, Starbucks, Uber, Apple, Grocery }

data class Transaction(
    val merchant: Merchant,
    val name: String,
    val category: String,
    val amount: Double,
    val date: String,
)

val demoTransactions = listOf(
    Transaction(Merchant.Netflix, "Netflix", "Subscription", -15.99, "Today"),
    Transaction(Merchant.Salary, "Salary", "Income", 2500.00, "Aug 18, 2026"),
    Transaction(Merchant.Starbucks, "Starbucks", "Food & Drinks", -6.45, "Aug 17, 2026"),
    Transaction(Merchant.Uber, "Uber", "Transport", -12.30, "Aug 16, 2026"),
    Transaction(Merchant.Apple, "Apple", "Entertainment", -9.99, "Aug 15, 2026"),
    Transaction(Merchant.Grocery, "Whole Foods", "Shopping", -84.25, "Aug 14, 2026"),
)

data class ChartCategory(val name: String, val percent: Int, val color: Color)

val spendingCategories = listOf(
    ChartCategory("Shopping", 32, VerdantColors.Forest),
    ChartCategory("Food & Drinks", 18, Color(0xFF23745A)),
    ChartCategory("Transport", 14, Color(0xFF43B18E)),
    ChartCategory("Entertainment", 12, Color(0xFF9EBEB0)),
    ChartCategory("Bills & Utilities", 10, Color(0xFFB3CEC0)),
    ChartCategory("Others", 14, Color(0xFFC3E2C8)),
)

val incomeCategories = listOf(
    ChartCategory("Salary", 72, VerdantColors.Forest),
    ChartCategory("Freelance", 14, Color(0xFF23745A)),
    ChartCategory("Investments", 6, Color(0xFF43B18E)),
    ChartCategory("Cashback", 3, Color(0xFF9EBEB0)),
    ChartCategory("Interest", 2, Color(0xFFB3CEC0)),
    ChartCategory("Others", 3, Color(0xFFC3E2C8)),
)

val savingsCategories = listOf(
    ChartCategory("Emergency", 40, VerdantColors.Forest),
    ChartCategory("Travel", 22, Color(0xFF23745A)),
    ChartCategory("New home", 18, Color(0xFF43B18E)),
    ChartCategory("Investments", 10, Color(0xFF9EBEB0)),
    ChartCategory("Education", 6, Color(0xFFB3CEC0)),
    ChartCategory("Others", 4, Color(0xFFC3E2C8)),
)

fun money(value: Double): String = NumberFormat.getCurrencyInstance(Locale.US).format(value)
