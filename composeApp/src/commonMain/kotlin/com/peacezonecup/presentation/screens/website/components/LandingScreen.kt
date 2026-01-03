package com.peacezonecup.presentation.screens.website.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import com.peacezonecup.presentation.screens.website.components.*

class LandingScreen : Screen {
    @Composable
    override fun Content() {
        LandingScreenContent()
    }
}

@Composable
fun LandingScreenContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Header()
        
        HeroSection()
        
        // Features Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 64.dp, horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Everything You Need",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            
            Spacer(Modifier.height(16.dp))
            
            Text(
                text = "Powerful features to manage every aspect of your tournament",
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(Modifier.height(48.dp))
            
            // Feature Cards Grid
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    FeatureCard(
                        icon = "🏆",
                        title = "Tournament Management",
                        description = "Create and manage multiple tournament formats with ease"
                    )
                    FeatureCard(
                        icon = "👥",
                        title = "Team Management",
                        description = "Register teams, manage rosters, and track player stats"
                    )
                    FeatureCard(
                        icon = "📅",
                        title = "Smart Scheduling",
                        description = "Auto-generate fixtures and manage match schedules"
                    )
                }
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    FeatureCard(
                        icon = "⚽",
                        title = "Live Scores",
                        description = "Real-time match updates and score tracking"
                    )
                    FeatureCard(
                        icon = "📊",
                        title = "Statistics",
                        description = "Comprehensive stats for players, teams, and tournaments"
                    )
                    FeatureCard(
                        icon = "📱",
                        title = "Multi-Platform",
                        description = "Access from web, iOS, and Android devices"
                    )
                }
            }
        }
        
        // CTA Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 64.dp, horizontal = 32.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(0.8f),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(48.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Ready to Get Started?",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    
                    Spacer(Modifier.height(16.dp))
                    
                    Text(
                        text = "Join organizers managing successful tournaments worldwide",
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    )
                    
                    Spacer(Modifier.height(32.dp))
                    
                    Button(
                        onClick = { /* TODO */ },
                        modifier = Modifier.height(56.dp)
                    ) {
                        Text(
                            "Start Your Free Trial",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(horizontal = 24.dp)
                        )
                    }
                }
            }
        }
        
        Footer()
    }
}
