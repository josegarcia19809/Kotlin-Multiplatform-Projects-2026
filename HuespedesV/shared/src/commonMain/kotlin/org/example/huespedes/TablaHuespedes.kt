package org.example.huespedes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
internal fun TablaHuespedes(huespedes: List<Huesped>, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.fillMaxSize().padding(14.dp)) {
            Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(7.dp)).padding(10.dp)) {
                Text("HUÉSPED", Modifier.weight(1.5f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("TELÉFONO", Modifier.weight(1.2f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("DÍAS", Modifier.weight(.55f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("NACIONALIDAD", Modifier.weight(1.2f), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (huespedes.isEmpty()) {
                Box(Modifier.fillMaxSize().padding(20.dp)) {
                    Text("No hay huéspedes para mostrar.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                LazyColumn(Modifier.fillMaxSize()) {
                    items(huespedes) { huesped ->
                        Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 13.dp)) {
                            Text(huesped.nombre, Modifier.weight(1.5f), fontWeight = FontWeight.Medium)
                            Text(huesped.telefono, Modifier.weight(1.2f), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(huesped.dias.toString(), Modifier.weight(.55f), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(huesped.nacionalidad, Modifier.weight(1.2f), color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = .55f))
                    }
                }
            }
        }
    }
}
