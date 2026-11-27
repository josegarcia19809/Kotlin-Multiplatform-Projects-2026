package org.example.huespedes

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AzulNoche = Color(0xFF142B4A)
private val AzulAccion = Color(0xFF245B9E)
private val Fondo = Color(0xFFF3F6FA)
private val Texto = Color(0xFF1B293A)

private val EsquemaEmpresarial = lightColorScheme(
    primary = AzulAccion,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE4EEFA),
    onPrimaryContainer = AzulNoche,
    secondary = Color(0xFF426B68),
    background = Fondo,
    surface = Color.White,
    onSurface = Texto,
    surfaceVariant = Color(0xFFEEF2F7),
    onSurfaceVariant = Color(0xFF596779),
    outline = Color(0xFFD9E1EA),
    error = Color(0xFFB42332),
)

@Composable
fun HuespedesTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = EsquemaEmpresarial, content = content)
}
