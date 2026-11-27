package org.example.saludo

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Botones() {
    Column(
        Modifier.fillMaxWidth().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("Estilos de botón", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF17324D))
        Text("Una colección de acciones con distintos niveles de énfasis.", color = Color(0xFF667788))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                BotonElevado()
                BotonSecundario()
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                BotonOutlined()
                BotonTexto()
            }
        }
    }
}

@Composable
fun BotonElevado() {
    ElevatedButton(
        onClick = {},
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.elevatedButtonColors(containerColor = Color(0xFF2F6B9A), contentColor = Color.White)
    ) { Text("Primario", fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SpaceHorizontal() { Spacer(Modifier.width(10.dp)) }

@Composable
fun BotonSecundario() {
    Button(
        onClick = {}, shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEAF2F8), contentColor = Color(0xFF214E70))
    ) { Text("Secundario", fontWeight = FontWeight.SemiBold) }
}

@Composable
fun BotonOutlined() {
    OutlinedButton(
        onClick = {}, shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF2F6B9A)),
        border = BorderStroke(1.dp, Color(0xFF9BB7CE))
    ) { Text("Contorno") }
}

@Composable
fun BotonTexto() {
    TextButton(onClick = {}, shape = RoundedCornerShape(10.dp)) {
        Text("Solo texto", color = Color(0xFF2F6B9A), fontWeight = FontWeight.SemiBold)
    }
}
