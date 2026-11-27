package org.example.saludo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private enum class Seccion(val titulo: String, val descripcion: String) {
    Inicio("Inicio", "Resumen y acceso a las herramientas"),
    Mensajes("Mensajes", "Captura y muestra un mensaje"),
    Suma("Suma de números", "Calculadora básica"),
    Botones("Botones", "Ejemplos de controles"),
    Imagen("Imagen", "Vista de imagen"),
    Particulas("Partículas", "Animación visual")
}

private val azulMarino = Color(0xFF17324D)
private val fondo = Color(0xFFF3F6FA)

@Composable
fun App() {
    var seccion by remember { mutableStateOf(Seccion.Inicio) }

    MaterialTheme {
        Row(Modifier.fillMaxSize().background(fondo)) {
            Column(
                modifier = Modifier.width(260.dp).fillMaxSize().background(azulMarino).padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("SALUDO", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Panel de herramientas", color = Color(0xFFB8C8D8), fontSize = 13.sp)
                Spacer(Modifier.height(24.dp))
                Seccion.values().forEach { item ->
                    Button(
                        onClick = { seccion = item },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (seccion == item) Color(0xFF2F6B9A) else Color.Transparent,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 13.dp)
                    ) {
                        Text(item.titulo, modifier = Modifier.fillMaxWidth(), fontWeight = if (seccion == item) FontWeight.SemiBold else FontWeight.Normal)
                    }
                }
                Spacer(Modifier.weight(1f))
                Text("Aplicación de escritorio", color = Color(0xFFB8C8D8), fontSize = 12.sp)
            }

            Column(Modifier.fillMaxSize().padding(horizontal = 40.dp, vertical = 30.dp)) {
                Text("${seccion.titulo}", color = azulMarino, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(seccion.descripcion, color = Color(0xFF667788), fontSize = 15.sp)
                Spacer(Modifier.height(24.dp))
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White,
                    shape = RoundedCornerShape(18.dp),
                    shadowElevation = 2.dp
                ) {
                    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                        when (seccion) {
                            Seccion.Inicio -> Inicio(onAbrir = { seccion = it })
                            Seccion.Mensajes -> mensajes()
                            Seccion.Suma -> sumarNumeros()
                            Seccion.Botones -> Botones()
                            Seccion.Imagen -> mostrarImagen()
                            Seccion.Particulas -> MotionAnimationView()
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Inicio(onAbrir: (Seccion) -> Unit) {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("Bienvenido", color = azulMarino, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Selecciona una herramienta para comenzar.", color = Color(0xFF667788), fontSize = 16.sp)
        Spacer(Modifier.height(28.dp))
        val opciones = Seccion.values().filter { it != Seccion.Inicio }
        opciones.chunked(3).forEach { fila ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                fila.forEach { opcion ->
                    Card(
                        onClick = { onAbrir(opcion) },
                        modifier = Modifier.weight(1f).height(150.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF7F9FC))
                    ) {
                        Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.Center) {
                            Box(Modifier.size(36.dp).background(Color(0xFFE2EDF6), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                                Text(opcion.titulo.take(1), color = Color(0xFF2F6B9A), fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(opcion.titulo, color = azulMarino, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                            Text(opcion.descripcion, color = Color(0xFF667788), fontSize = 13.sp)
                        }
                    }
                }
                repeat(3 - fila.size) { Spacer(Modifier.weight(1f)) }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}
