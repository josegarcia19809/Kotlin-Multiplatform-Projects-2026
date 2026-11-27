package org.example.huespedes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun VentanaAgregar(onCerrar: () -> Unit) {

    var nombre by remember {
        mutableStateOf("")
    }

    var telefono by remember {
        mutableStateOf("")
    }

    var dias by remember {
        mutableStateOf("")
    }

    var nacionalidad by remember {
        mutableStateOf("")
    }

    var mensajeError by remember {
        mutableStateOf("")
    }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(28.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {

        Text("Nuevo huésped", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Completa los datos para agregarlo al directorio.", color = MaterialTheme.colorScheme.onSurfaceVariant)

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre completo") }, modifier = Modifier.fillMaxWidth(), shape = androidx.compose.foundation.shape.RoundedCornerShape(10.dp)
        )

        OutlinedTextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text("Teléfono") }, modifier = Modifier.fillMaxWidth(), shape = androidx.compose.foundation.shape.RoundedCornerShape(10.dp)
        )

        OutlinedTextField(
            value = dias,
            onValueChange = { dias = it },
            label = { Text("Días de estancia") }, modifier = Modifier.fillMaxWidth(), shape = androidx.compose.foundation.shape.RoundedCornerShape(10.dp)
        )

        OutlinedTextField(
            value = nacionalidad,
            onValueChange = { nacionalidad = it },
            label = { Text("Nacionalidad") }, modifier = Modifier.fillMaxWidth(), shape = androidx.compose.foundation.shape.RoundedCornerShape(10.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (mensajeError.isNotEmpty()) {
            Text(mensajeError)
            Spacer(modifier = Modifier.height(10.dp))
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
            onClick = {
                if (
                    nombre.isBlank() ||
                    telefono.isBlank() ||
                    dias.isBlank() ||
                    nacionalidad.isBlank()
                ) {
                    mensajeError = "⚠️ Todos los campos son obligatorios"

                    return@Button
                }

                val diasNumero = dias.toIntOrNull()

                if (diasNumero == null) {
                    mensajeError = "⚠️ Los días deben ser numéricos"
                    return@Button
                }

                if (diasNumero <= 0) {
                    mensajeError = "⚠️ Los días deben ser mayores a 0"
                    return@Button
                }

                HuespedService.agregar(nombre, telefono, diasNumero, nacionalidad)

                onCerrar()
            }
            ) {
                Text("Guardar")
            }
            OutlinedButton(onClick = onCerrar) {
                Text("Cerrar")
            }
        }
    }
}
