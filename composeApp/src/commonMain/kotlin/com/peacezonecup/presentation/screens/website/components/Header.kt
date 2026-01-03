package com.peacezonecup.presentation.screens.website.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.peacezonecup.presentation.screens.website.*

@Composable
fun Header() {
    val navigator = LocalNavigator.currentOrThrow

    val gradientColors = listOf(
        Color(0xFF2E7D32), // Dark Green
        Color(0xFF1976D2)  // Blue
    )

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shadowElevation = 8.dp
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .background(brush = Brush.horizontalGradient(gradientColors))
        ) {
            val widthDp = with(LocalDensity.current) { maxWidth }
            val isDesktop = widthDp >= 1024.dp

            if (isDesktop) {
                DesktopHeader(navigator)
            } else {
                MobileHeader(navigator)
            }
        }
    }
}

@Composable
private fun DesktopHeader(navigator: cafe.adriel.voyager.navigator.Navigator) {
    // Get current screen to highlight active menu item
    val currentScreen = navigator.lastItem

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Logo(navigator)

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalNavItem(
                label = "Home",
                isActive = currentScreen is HomeScreen
            ) {
                navigator.push(HomeScreen())
            }
            HorizontalNavItem(
                label = "Teams",
                isActive = currentScreen is TeamsScreen
            ) {
                navigator.push(TeamsScreen())
            }
            HorizontalNavItem(
                label = "Fixtures",
                isActive = currentScreen is FixturesScreen
            ) {
                navigator.push(FixturesScreen())
            }
            HorizontalNavItem(
                label = "Results",
                isActive = false
            ) { }
            HorizontalNavItem(
                label = "News",
                isActive = false
            ) { }
            HorizontalNavItem(
                label = "Gallery",
                isActive = false
            ) { }
            HorizontalNavItem(
                label = "Sponsors",
                isActive = false
            ) { }

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                ),
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text(
                    "Register Team",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun MobileHeader(navigator: cafe.adriel.voyager.navigator.Navigator) {
    var menuExpanded by remember { mutableStateOf(false) }
    val currentScreen = navigator.lastItem

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Logo(navigator)

            IconButton(
                onClick = { menuExpanded = !menuExpanded }
            ) {
                Text(
                    text = if (menuExpanded) "✕" else "☰",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Light,
                    color = Color.White
                )
            }
        }

        if (menuExpanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.1f))
                    .padding(vertical = 8.dp)
            ) {
                VerticalNavItem(
                    label = "Home",
                    isActive = currentScreen is HomeScreen
                ) {
                    navigator.push(HomeScreen())
                    menuExpanded = false
                }
                VerticalNavItem(
                    label = "Teams",
                    isActive = currentScreen is TeamsScreen
                ) {
                    navigator.push(TeamsScreen())
                    menuExpanded = false
                }
                VerticalNavItem(
                    label = "Fixtures",
                    isActive = currentScreen is FixturesScreen
                ) {
                    navigator.push(FixturesScreen())
                    menuExpanded = false
                }
                VerticalNavItem(
                    label = "Results",
                    isActive = false
                ) {
                    menuExpanded = false
                }
                VerticalNavItem(
                    label = "News",
                    isActive = false
                ) {
                    menuExpanded = false
                }
                VerticalNavItem(
                    label = "Gallery",
                    isActive = false
                ) {
                    menuExpanded = false
                }
                VerticalNavItem(
                    label = "Sponsors",
                    isActive = false
                ) {
                    menuExpanded = false
                }

                Button(
                    onClick = { menuExpanded = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50),
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        "Register Team",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun Logo(navigator: cafe.adriel.voyager.navigator.Navigator) {
    TextButton(
        onClick = { navigator.push(HomeScreen()) },
        colors = ButtonDefaults.textButtonColors(contentColor = Color.White)
    ) {
        Text(
            text = "⚽",
            fontSize = 32.sp,
            modifier = Modifier.padding(end = 8.dp)
        )
        Column {
            Text(
                text = "PeaceZone Cup",
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontSize = 22.sp
            )
            Text(
                text = "2024 Tournament",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun HorizontalNavItem(
    label: String,
    isActive: Boolean = false,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        colors = ButtonDefaults.textButtonColors(
            contentColor = if (isActive) Color.White else Color.White.copy(alpha = 0.9f)
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Text(
                text = label,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                fontSize = 15.sp
            )
            if (isActive) {
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .height(3.dp)
                        .background(Color.White)
                )
            }
        }
    }
}

@Composable
private fun VerticalNavItem(
    label: String,
    isActive: Boolean = false,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        colors = ButtonDefaults.textButtonColors(contentColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isActive) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(24.dp)
                        .background(Color.White)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = label,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                fontSize = 16.sp
            )
        }
    }
}
