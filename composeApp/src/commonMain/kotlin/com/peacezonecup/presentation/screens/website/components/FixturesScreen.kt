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

class FixturesScreen : Screen {
    @Composable
    override fun Content() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Header()
            
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp)
            ) {
                Text(
                    "Match Fixtures",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(32.dp))
                
                // Round 1
                Text(
                    "Round 1 - March 15, 2024",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(16.dp))
                
                FixtureCard("Eagles FC", "Lions United", "14:00", "Central Stadium")
                Spacer(Modifier.height(12.dp))
                FixtureCard("Thunder FC", "Warriors SC", "16:00", "Central Stadium")
                Spacer(Modifier.height(12.dp))
                FixtureCard("Phoenix FC", "Stars United", "18:00", "Central Stadium")
                
                Spacer(Modifier.height(32.dp))
                
                // Round 2
                Text(
                    "Round 2 - March 17, 2024",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(16.dp))
                
                FixtureCard("Sailors FC", "Rangers SC", "14:00", "Central Stadium")
                Spacer(Modifier.height(12.dp))
                FixtureCard("Eagles FC", "Thunder FC", "16:00", "Central Stadium")
                Spacer(Modifier.height(12.dp))
                FixtureCard("Lions United", "Phoenix FC", "18:00", "Central Stadium")
            }
            
            Footer()
        }
    }
}

@Composable
fun FixtureCard(homeTeam: String, awayTeam: String, time: String, venue: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                homeTeam,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("VS", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Text(time, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            }
            Text(
                awayTeam,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.End
            )
        }
        Divider()
        Text(
            "📍 $venue",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )
    }
}
