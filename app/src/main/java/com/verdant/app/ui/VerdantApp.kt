package com.verdant.app.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.verdant.app.data.DemoPanel
import com.verdant.app.data.Destination
import com.verdant.app.ui.theme.VerdantColors as V
import kotlinx.coroutines.launch

@Composable
fun VerdantApp() {
    var onboardingComplete by rememberSaveable { mutableStateOf(false) }
    var destination by rememberSaveable { mutableStateOf(Destination.Home) }
    var panel by rememberSaveable { mutableStateOf<DemoPanel?>(null) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    BackHandler(enabled = onboardingComplete && destination != Destination.Home && panel == null) { destination = Destination.Home }

    Surface(Modifier.fillMaxSize(), color = V.Background) {
        Crossfade(onboardingComplete, animationSpec = tween(250), label = "Onboarding transition") { complete ->
            if (!complete) OnboardingScreen { onboardingComplete = true }
            else {
                BoxWithConstraints(Modifier.fillMaxSize().safeDrawingPadding()) {
                    val expanded = maxWidth >= 700.dp
                    Scaffold(
                        containerColor = V.Background,
                        contentWindowInsets = WindowInsets(0, 0, 0, 0),
                        snackbarHost = { SnackbarHost(snackbar) },
                        bottomBar = {
                            if (!expanded) VerdantBottomBar(destination, { destination = it }, { panel = DemoPanel.Send })
                        },
                    ) { padding ->
                        Row(Modifier.fillMaxSize().padding(padding)) {
                            if (expanded) {
                                NavigationRail(containerColor = Color.White, modifier = Modifier.fillMaxHeight(), header = {
                                    LeafMark(Modifier.padding(vertical = 24.dp).size(36.dp))
                                }) {
                                    Destination.entries.forEach { item ->
                                        NavigationRailItem(
                                            selected = destination == item,
                                            onClick = { destination = item },
                                            icon = { Icon(destinationIcon(item, destination == item), item.label) },
                                            label = { Text(item.label) },
                                        )
                                    }
                                }
                            }
                            Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.TopCenter) {
                                Box(Modifier.widthIn(max = 540.dp).fillMaxHeight()) {
                                    Crossfade(destination, animationSpec = tween(180), label = "Screen transition") { current ->
                                        when (current) {
                                            Destination.Home -> HomeScreen({ panel = it }, { destination = Destination.Profile })
                                            Destination.Analytics -> AnalyticsScreen({ destination = Destination.Home }, { panel = it })
                                            Destination.Cards -> CardsScreen { panel = it }
                                            Destination.Profile -> ProfileScreen({ panel = it }, { onboardingComplete = false; destination = Destination.Home })
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        panel?.let { active ->
            DemoBottomSheet(active, { panel = null }, { next -> panel = next }) { message ->
                panel = null
                scope.launch { snackbar.showSnackbar(message) }
            }
        }
    }
}

private fun destinationIcon(destination: Destination, selected: Boolean): ImageVector = when (destination) {
    Destination.Home -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
    Destination.Analytics -> if (selected) Icons.Filled.BarChart else Icons.Outlined.BarChart
    Destination.Cards -> Icons.Outlined.CreditCard
    Destination.Profile -> Icons.Outlined.PersonOutline
}

@Composable
fun VerdantBottomBar(selected: Destination, onSelect: (Destination) -> Unit, onTransfer: () -> Unit = {}) {
    Surface(color = Color.White, modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier.fillMaxWidth().height(78.dp).padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Destination.entries.take(2).forEach { item -> BottomItem(item, selected == item, { onSelect(item) }, Modifier.weight(1f)) }
            Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                FloatingActionButton(
                    onClick = onTransfer,
                    modifier = Modifier.size(60.dp),
                    shape = CircleShape,
                    containerColor = V.Forest,
                    contentColor = Color.White,
                    elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp, 0.dp, 0.dp),
                ) {
                    Icon(Icons.Outlined.SyncAlt, "Transfer money", Modifier.size(28.dp))
                }
            }
            Destination.entries.drop(2).forEach { item -> BottomItem(item, selected == item, { onSelect(item) }, Modifier.weight(1f)) }
        }
    }
}

@Composable
private fun BottomItem(destination: Destination, selected: Boolean, onClick: () -> Unit, modifier: Modifier) {
    TextButton(onClick, modifier = modifier.height(64.dp).semantics { this.selected = selected; role = Role.Tab }, contentPadding = PaddingValues(0.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(destinationIcon(destination, selected), null, Modifier.size(23.dp), tint = if (selected) V.Forest else V.Muted)
            Spacer(Modifier.height(3.dp))
            Text(destination.label, style = MaterialTheme.typography.labelSmall, color = if (selected) V.Forest else V.Muted)
        }
    }
}

@Composable
internal fun PreviewShell(destination: Destination = Destination.Home, content: @Composable () -> Unit) {
    Column(Modifier.fillMaxSize().background(V.Background)) {
        Box(Modifier.weight(1f)) { content() }
        VerdantBottomBar(destination, {})
    }
}
