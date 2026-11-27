package org.example.huespedes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun VentanaOrdenar(onCerrar: () -> Unit) {
    val huespedesOrdenados = HuespedService.huespedes.sortedBy { it.dias }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(28.dp)) {
        Text("Estancias por duración", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("Los huéspedes aparecen de menor a mayor número de días.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(20.dp))
        Text("${huespedesOrdenados.size} registros", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(12.dp))
        TablaHuespedes(huespedesOrdenados, Modifier.weight(1f).fillMaxWidth())
        Spacer(Modifier.height(14.dp))
        OutlinedButton(onClick = onCerrar, shape = androidx.compose.foundation.shape.RoundedCornerShape(9.dp)) { Text("Cerrar") }
    }
}
