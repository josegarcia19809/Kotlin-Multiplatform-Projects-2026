package org.example.huespedes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun VentanaFiltrar(onCerrar: () -> Unit) {
    var nacionalidadBuscar by remember { mutableStateOf("") }
    var resultados by remember { mutableStateOf(listOf<Huesped>()) }
    var mensaje by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(28.dp)) {
        Text("Filtrar huéspedes", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("Consulta los registros por nacionalidad.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(20.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(value = nacionalidadBuscar, onValueChange = { nacionalidadBuscar = it }, label = { Text("Nacionalidad") }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(10.dp), singleLine = true)
            Button(onClick = {
                resultados = HuespedService.huespedes.filter { it.nacionalidad.trim().equals(nacionalidadBuscar.trim(), ignoreCase = true) }
                mensaje = if (resultados.isEmpty()) "No se encontraron huéspedes" else "${resultados.size} ${if (resultados.size == 1) "huésped encontrado" else "huéspedes encontrados"}"
            }, modifier = Modifier.alignByBaseline().padding(top = 8.dp), shape = RoundedCornerShape(9.dp)) { Text("Filtrar") }
        }
        if (mensaje.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Text(mensaje, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        }
        Spacer(Modifier.height(14.dp))
        TablaHuespedes(resultados, Modifier.weight(1f).fillMaxWidth())
        Spacer(Modifier.height(14.dp))
        OutlinedButton(onClick = onCerrar, shape = RoundedCornerShape(9.dp)) { Text("Cerrar") }
    }
}
