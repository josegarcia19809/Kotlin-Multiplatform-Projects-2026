package org.example.saludo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun mensajes() {
    var textoEntrada by remember { mutableStateOf("") }
    var textoSalida by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("Redacta un mensaje", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF17324D))
        Text("Escribe el texto que quieres mostrar en la vista previa.", color = Color(0xFF667788))
        OutlinedTextField(
            value = textoEntrada,
            onValueChange = { textoEntrada = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Mensaje") },
            placeholder = { Text("Escribe algo...") },
            shape = RoundedCornerShape(12.dp),
            minLines = 3
        )
        Button(onClick = { textoSalida = textoEntrada }, shape = RoundedCornerShape(10.dp)) {
            Text("Mostrar mensaje", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
        }
        Spacer(Modifier.height(4.dp))
        Column(
            Modifier.fillMaxWidth().background(Color(0xFFF3F6FA), RoundedCornerShape(12.dp)).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text("VISTA PREVIA", style = MaterialTheme.typography.labelMedium, color = Color(0xFF667788))
            Text(textoSalida.ifBlank { "Tu mensaje aparecerá aquí." }, color = Color(0xFF17324D))
        }
    }
}
