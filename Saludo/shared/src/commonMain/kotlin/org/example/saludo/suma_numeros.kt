package org.example.saludo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun sumarNumeros() {
    var numero1 by remember { mutableStateOf("") }
    var numero2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = Modifier.fillMaxWidth().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("Calculadora", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF17324D))
        Text("Ingresa dos valores para obtener la suma.", color = Color(0xFF667788))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedTextField(
                value = numero1, onValueChange = { numero1 = it }, modifier = Modifier.weight(1f),
                label = { Text("Primer número") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(12.dp), singleLine = true
            )
            OutlinedTextField(
                value = numero2, onValueChange = { numero2 = it }, modifier = Modifier.weight(1f),
                label = { Text("Segundo número") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                shape = RoundedCornerShape(12.dp), singleLine = true
            )
        }
        Button(
            onClick = { resultado = (numero1.toIntOrNull() ?: 0) + (numero2.toIntOrNull() ?: 0) },
            shape = RoundedCornerShape(10.dp)
        ) { Text("Calcular suma", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) }
        Spacer(Modifier.height(2.dp))
        Column(
            Modifier.fillMaxWidth().background(Color(0xFFEAF2F8), RoundedCornerShape(12.dp)).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text("RESULTADO", color = Color(0xFF667788), fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Text(resultado?.toString() ?: "—", color = Color(0xFF17324D), fontSize = 30.sp, fontWeight = FontWeight.Bold)
        }
    }
}
