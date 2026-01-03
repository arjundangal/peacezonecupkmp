package com.peacezonecup.presentation.screens.website.components

import androidx.compose.foundation.background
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

class HomeScreen : Screen {
    @Composable
    override fun Content() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Header()
            
            // Hero Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(vertical = 80.dp, horizontal = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Peacezone Cup",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        text = "Annual Community Soccer Tournament",
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "📅 March 15-30, 2024 | 📍 Central Stadium",
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(32.dp))
                    Button(onClick = { }) {
                        Text("View Fixtures", modifier = Modifier.padding(horizontal = 16.dp))
                    }
                }
            }
            
            // Latest News
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp)
            ) {
                Text(
                    "Latest News",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(24.dp))
                
                NewsCard(
                    title = "Tournament Kicks Off This Weekend!",
                    summary = "16 teams ready to compete for the PeaceZone Cup trophy",
                    date = "March 10, 2024"
                )
                Spacer(Modifier.height(16.dp))
                NewsCard(
                    title = "New Sponsor Announcement",
                    summary = "Local business joins as official tournament partner",
                    date = "March 8, 2024"
                )
            }
            
            // Upcoming Matches
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 16.dp)
            ) {
                Text(
                    "Upcoming Matches",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(24.dp))
                
                MatchCard(
                    homeTeam = "Eagles FC",
                    awayTeam = "Lions United",
                    date = "March 15, 2024",
                    time = "14:00",
                    venue = "Central Stadium"
                )
                Spacer(Modifier.height(16.dp))
                MatchCard(
                    homeTeam = "Thunder FC",
                    awayTeam = "Warriors SC",
                    date = "March 15, 2024",
                    time = "16:00",
                    venue = "Central Stadium"
                )
            }
            
            Footer()
        }
    }
}

@Composable
fun NewsCard(title: String, summary: String, date: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(summary, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
            Text(date, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
fun MatchCard(homeTeam: String, awayTeam: String, date: String, time: String, venue: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(homeTeam, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("vs", style = MaterialTheme.typography.bodySmall)
                Text(awayTeam, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(date, style = MaterialTheme.typography.bodyMedium)
                Text(time, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(venue, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
