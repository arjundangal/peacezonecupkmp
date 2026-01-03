package com.peacezonecup.presentation.screens.website.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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

class TeamsScreen : Screen {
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
                    "Participating Teams",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(32.dp))
                
                val teams = listOf(
                    "⚡ Eagles FC" to "Founded 2010",
                    "🦁 Lions United" to "Founded 2012",
                    "⚔️ Warriors SC" to "Founded 2008",
                    "🌩️ Thunder FC" to "Founded 2015",
                    "🔥 Phoenix FC" to "Founded 2011",
                    "🌟 Stars United" to "Founded 2013",
                    "⚓ Sailors FC" to "Founded 2009",
                    "🏔️ Rangers SC" to "Founded 2014"
                )
                
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    teams.forEach { (name, founded) ->
                        TeamCard(name, founded)
                    }
                }
            }
            
            Footer()
        }
    }
}

@Composable
fun TeamCard(name: String, founded: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(founded, style = MaterialTheme.typography.bodyMedium)
                Text("Coach: John Smith", style = MaterialTheme.typography.bodySmall)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("P: 0", style = MaterialTheme.typography.bodyMedium)
                Text("W: 0", style = MaterialTheme.typography.bodyMedium)
                Text("Pts: 0", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
        }
    }
}
