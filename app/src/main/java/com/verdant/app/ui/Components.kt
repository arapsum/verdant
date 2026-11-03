package com.verdant.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.verdant.app.data.Merchant
import com.verdant.app.data.Transaction
import com.verdant.app.data.money
import com.verdant.app.ui.theme.VerdantColors as V
import kotlin.math.abs

@Composable
fun LeafMark(modifier: Modifier = Modifier, light: Boolean = false) {
    Canvas(modifier.semantics { contentDescription = "Verdant leaf" }) {
        scale(size.width / 48f, size.height / 48f, pivot = Offset.Zero) {
            val stem = if (light) Color.White else V.Forest
            val leaf = Path().apply {
                moveTo(24f, 29f)
                cubicTo(19f, 13f, 29f, 5f, 43f, 3f)
                cubicTo(43f, 20f, 35f, 29f, 24f, 29f)
            }
            drawPath(leaf, if (light) Color(0xFFD1E8CB) else V.Evergreen)
            drawPath(Path().apply {
                moveTo(23f, 30f)
                cubicTo(9f, 30f, 7f, 20f, 8f, 14f)
                cubicTo(20f, 17f, 25f, 22f, 23f, 30f)
            }, Color(0xFF8DCB9B))
            drawPath(Path().apply {
                moveTo(24f, 42f)
                cubicTo(23f, 34f, 31f, 30f, 39f, 31f)
                cubicTo(37f, 39f, 31f, 42f, 24f, 42f)
            }, if (light) Color(0xFFA8DBAF) else V.Forest)
            drawPath(Path().apply {
                moveTo(23f, 43f)
                cubicTo(11f, 45f, 7f, 40f, 7f, 34f)
                cubicTo(16f, 33f, 21f, 37f, 23f, 43f)
            }, Color(0xFF72B988))
            drawPath(Path().apply {
                moveTo(23f, 47f)
                cubicTo(22f, 34f, 25f, 22f, 34f, 12f)
            }, stem, style = Stroke(1.7f, cap = StrokeCap.Round))
        }
    }
}

@Composable
fun RoundIconButton(
    icon: ImageVector,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badge: Boolean = false,
) {
    Box(modifier.size(48.dp), contentAlignment = Alignment.Center) {
        IconButton(onClick, modifier = Modifier.fillMaxSize().background(Color.White, CircleShape)) {
            Icon(icon, description, modifier = Modifier.size(23.dp), tint = V.Ink)
        }
        if (badge) Box(Modifier.align(Alignment.TopEnd).padding(7.dp).size(8.dp).background(Color(0xFFEE5355), CircleShape))
    }
}

@Composable
fun PrimaryButton(label: String, onClick: () -> Unit, modifier: Modifier = Modifier, arrow: Boolean = false, enabled: Boolean = true) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.fillMaxWidth().heightIn(min = 56.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = V.Forest),
    ) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        if (arrow) {
            Spacer(Modifier.width(12.dp))
            Icon(Icons.AutoMirrored.Outlined.ArrowForward, null, Modifier.size(21.dp))
        }
    }
}

@Composable
fun SectionHeading(title: String, action: String? = null, onAction: () -> Unit = {}) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        if (action != null) TextButton(onAction, contentPadding = PaddingValues(start = 8.dp)) {
            Text(action, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.width(6.dp))
            Icon(Icons.AutoMirrored.Outlined.ArrowForward, null, Modifier.size(16.dp))
        }
    }
}

@Composable
fun Avatar(modifier: Modifier = Modifier, size: Int = 48) {
    Box(modifier.size(size.dp).clip(CircleShape).background(Color(0xFFDCE8DF)), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            drawOval(Color(0xFF173D36), topLeft = Offset(w * .11f, h * .68f), size = Size(w * .78f, h * .58f))
            drawRoundRect(Color(0xFFC39270), topLeft = Offset(w * .42f, h * .57f), size = Size(w * .17f, h * .23f), cornerRadius = androidx.compose.ui.geometry.CornerRadius(w * .04f))
            drawOval(Color(0xFFD8A784), topLeft = Offset(w * .29f, h * .21f), size = Size(w * .43f, h * .43f))
            drawPath(Path().apply {
                moveTo(w * .28f, h * .39f)
                cubicTo(w * .22f, h * .08f, w * .74f, h * .06f, w * .74f, h * .34f)
                lineTo(w * .67f, h * .4f)
                lineTo(w * .63f, h * .27f)
                cubicTo(w * .44f, h * .29f, w * .42f, h * .17f, w * .33f, h * .34f)
                close()
            }, Color(0xFF222820))
            drawCircle(Color(0xFF3D362A), w * .015f, Offset(w * .43f, h * .41f))
            drawCircle(Color(0xFF3D362A), w * .015f, Offset(w * .59f, h * .41f))
            drawArc(Color(0xFF965F45), 12f, 145f, false, topLeft = Offset(w * .44f, h * .47f), size = Size(w * .13f, h * .07f), style = Stroke(w * .015f, cap = StrokeCap.Round))
        }
    }
}

@Composable
fun MerchantIcon(merchant: Merchant, modifier: Modifier = Modifier) {
    val bg = when (merchant) {
        Merchant.Netflix -> Color(0xFF101B1D)
        Merchant.Starbucks -> Color(0xFF087454)
        Merchant.Uber -> Color(0xFFFFD54A)
        Merchant.Salary -> V.Forest
        Merchant.Apple -> Color(0xFFEDF0EF)
        Merchant.Grocery -> Color(0xFFE7F1DF)
    }
    Box(modifier.size(43.dp).background(bg, CircleShape), contentAlignment = Alignment.Center) {
        when (merchant) {
            Merchant.Netflix -> Text("N", color = Color(0xFFE50914), fontWeight = FontWeight.Black, fontSize = 29.sp)
            Merchant.Starbucks -> {
                Canvas(Modifier.size(36.dp)) {
                    drawCircle(Color.White, style = Stroke(1.2.dp.toPx()))
                    drawCircle(Color.White, radius = size.minDimension * .31f, style = Stroke(.8.dp.toPx()))
                }
                Icon(Icons.Outlined.LocalCafe, null, Modifier.size(21.dp), tint = Color.White)
            }
            else -> Icon(
                when (merchant) {
                    Merchant.Salary -> Icons.Outlined.WorkOutline
                    Merchant.Uber -> Icons.Outlined.DirectionsCar
                    Merchant.Apple -> Icons.Outlined.Headphones
                    else -> Icons.Outlined.ShoppingBag
                },
                null, Modifier.size(23.dp),
                tint = if (merchant == Merchant.Salary) Color.White else V.Ink,
            )
        }
    }
}

@Composable
fun TransactionRow(transaction: Transaction, onClick: () -> Unit = {}) {
    Row(
        Modifier.fillMaxWidth().clip(MaterialTheme.shapes.small).clickable(onClick = onClick).padding(vertical = 11.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        MerchantIcon(transaction.merchant)
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(transaction.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
            Text(transaction.category, style = MaterialTheme.typography.bodySmall, color = V.Muted)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                (if (transaction.amount > 0) "+ " else "- ") + money(abs(transaction.amount)),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(transaction.date, style = MaterialTheme.typography.bodySmall, color = V.Muted)
        }
    }
}
