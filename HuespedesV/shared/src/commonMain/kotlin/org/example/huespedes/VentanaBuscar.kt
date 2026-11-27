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
fun VentanaBuscar(onCerrar: () -> Unit) {
    var nombreBuscar by remember { mutableStateOf("") }
    var huespedEncontrado by remember { mutableStateOf<Huesped?>(null) }
    var mensaje by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(28.dp)) {
        Text("Buscar huésped", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("Encuentra un registro por nombre.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(22.dp))
        OutlinedTextField(value = nombreBuscar, onValueChange = { nombreBuscar = it }, label = { Text("Nombre del huésped") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp), singleLine = true)
        Spacer(Modifier.height(14.dp))
        Button(onClick = {
            val resultado = HuespedService.huespedes.find { it.nombre.contains(nombreBuscar, true) }
            huespedEncontrado = resultado
            mensaje = if (resultado != null) "Huésped encontrado" else "No se encontró ningún huésped"
        }, shape = RoundedCornerShape(9.dp)) { Text("Buscar") }
        if (mensaje.isNotEmpty()) {
            Spacer(Modifier.height(18.dp))
            Text(mensaje, style = MaterialTheme.typography.titleSmall, color = if (huespedEncontrado != null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
        }
        huespedEncontrado?.let { huesped ->
            Spacer(Modifier.height(12.dp))
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(huesped.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    HorizontalDivider()
                    DatoHuesped("Teléfono", huesped.telefono)
                    DatoHuesped("Estancia", "${huesped.dias} días")
                    DatoHuesped("Nacionalidad", huesped.nacionalidad)
                }
            }
        }
        Spacer(Modifier.weight(1f))
        OutlinedButton(onClick = onCerrar, shape = RoundedCornerShape(9.dp)) { Text("Cerrar") }
    }
}

@Composable
internal fun DatoHuesped(etiqueta: String, valor: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(etiqueta, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor, fontWeight = FontWeight.Medium)
    }
}
