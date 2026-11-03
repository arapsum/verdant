package com.verdant.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.verdant.app.R
import com.verdant.app.ui.theme.VerdantColors as V
import com.verdant.app.ui.theme.VerdantTheme

@Composable
fun OnboardingScreen(onGetStarted: () -> Unit) {
    val pager = rememberPagerState { 3 }
    Box(Modifier.fillMaxSize().background(V.Background).safeDrawingPadding(), contentAlignment = Alignment.Center) {
        BoxWithConstraints(Modifier.fillMaxSize().widthIn(max = 520.dp)) {
            val compact = maxHeight < 730.dp
            Column(Modifier.fillMaxSize().padding(horizontal = 25.dp)) {
                Row(
                    Modifier.fillMaxWidth().padding(top = if (compact) 12.dp else 24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    LeafMark(Modifier.size(42.dp))
                    TextButton(onClick = onGetStarted) {
                        Text("Skip", style = MaterialTheme.typography.bodyMedium, color = V.Ink)
                    }
                }
                HorizontalPager(
                    state = pager,
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.Top,
                ) { page ->
                    Column(Modifier.fillMaxSize()) {
                        Spacer(Modifier.height(if (compact) 32.dp else 48.dp))
                        Text(
                            when (page) { 0 -> "Your Money"; 1 -> "Little Steps"; else -> "Big Dreams" },
                            style = MaterialTheme.typography.displayMedium,
                            color = V.Ink,
                        )
                        Text(
                            when (page) { 0 -> "Better Days"; 1 -> "Brighter Future"; else -> "Within Reach" },
                            style = MaterialTheme.typography.displayMedium,
                            color = V.Green,
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            when (page) {
                                0 -> "Save, spend, and grow your wealth\n— all in one simple place."
                                1 -> "Build better money habits today.\nYour future self will thank you."
                                else -> "A new adventure. A place of your own.\nMake room for what matters."
                            },
                            style = MaterialTheme.typography.bodyLarge,
                            color = V.Ink.copy(alpha = .74f),
                        )
                        Image(
                            painter = painterResource(R.drawable.wallet_illustration),
                            contentDescription = "Forest green leather wallet with bank cards and fresh leaves",
                            modifier = Modifier.fillMaxWidth().weight(1f).padding(top = 8.dp, bottom = 8.dp),
                            contentScale = ContentScale.Fit,
                        )
                    }
                }
                PrimaryButton("Get Started", onGetStarted, arrow = true)
                Row(
                    Modifier.fillMaxWidth().padding(top = 25.dp, bottom = if (compact) 18.dp else 28.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                ) {
                    repeat(3) { index ->
                        Box(Modifier.size(8.dp).background(if (pager.currentPage == index) V.Forest else Color(0xFFDDE5E2), CircleShape))
                    }
                }
            }
        }
    }
}

@Preview(name = "01 · Welcome", widthDp = 393, heightDp = 852, showSystemUi = true)
@Composable
private fun OnboardingPreview() { VerdantTheme { OnboardingScreen {} } }
