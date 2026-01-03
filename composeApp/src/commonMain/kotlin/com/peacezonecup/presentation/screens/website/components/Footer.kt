package com.peacezonecup.presentation.screens.website.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun Footer() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column {
                    Text(
                        "Product",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("Features", style = MaterialTheme.typography.bodyMedium)
                    Text("Tournaments", style = MaterialTheme.typography.bodyMedium)
                    Text("Pricing", style = MaterialTheme.typography.bodyMedium)
                }
                
                Column {
                    Text(
                        "Company",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("About Us", style = MaterialTheme.typography.bodyMedium)
                    Text("Contact", style = MaterialTheme.typography.bodyMedium)
                    Text("Blog", style = MaterialTheme.typography.bodyMedium)
                }
                
                Column {
                    Text(
                        "Legal",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("Privacy Policy", style = MaterialTheme.typography.bodyMedium)
                    Text("Terms of Service", style = MaterialTheme.typography.bodyMedium)
                }
            }
            
            Spacer(Modifier.height(32.dp))
            HorizontalDivider()
            Spacer(Modifier.height(16.dp))
            
            Text(
                "© 2024 PeaceZone Cup. All rights reserved.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
