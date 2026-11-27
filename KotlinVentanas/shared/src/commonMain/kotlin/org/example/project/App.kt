package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF14263D)
private val Blue = Color(0xFF2563A6)
private val Canvas = Color(0xFFF3F6FA)
private val Ink = Color(0xFF1D2939)
private val Muted = Color(0xFF667085)

private data class Section(val title: String, val description: String, val icon: ImageVector)

private val sections = listOf(
    Section("Calificaciones", "Cálculo de calificación", Icons.Default.School),
    Section("Switches", "Controles de estado", Icons.Default.ToggleOn),
    Section("Lista de comidas", "Catálogo y precios", Icons.Default.Restaurant),
    Section("Alerta de fraude", "Revisión de transacción", Icons.Default.Warning),
    Section("Redes sociales", "Accesos de contacto", Icons.Default.Share),
    Section("Iconos", "Componentes gráficos", Icons.Default.Favorite),
    Section("Tarjeta y fuentes", "Tipografía de la aplicación", Icons.Default.CreditCard),
    Section("Menú de opciones", "Perfil y configuración", Icons.Default.MoreVert),
)

@Composable
fun App() {
    val colors = lightColorScheme(
        primary = Blue,
        onPrimary = Color.White,
        secondary = Navy,
        background = Canvas,
        surface = Color.White,
        onSurface = Ink,
        onBackground = Ink,
        primaryContainer = Color(0xFFE8F0F8),
        onPrimaryContainer = Navy,
        outline = Color(0xFFD0D8E2)
    )
    MaterialTheme(colorScheme = colors, typography = Typography()) {
        var selected by remember { mutableStateOf<String?>(null) }
        Row(Modifier.fillMaxSize().background(Canvas)) {
            Column(
                Modifier.width(252.dp).fillMaxHeight().background(Navy).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp)) {
                    Surface(color = Blue, shape = MaterialTheme.shapes.medium) {
                        Icon(Icons.Default.Business, null, tint = Color.White, modifier = Modifier.padding(10.dp).size(22.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("KotlinVentanas", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text("CENTRO DE OPERACIONES", color = Color(0xFFB8C6D8), fontSize = 9.sp, letterSpacing = 1.sp)
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text("ESPACIO DE TRABAJO", color = Color(0xFF9AACC1), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 10.dp, bottom = 4.dp))
                NavigationRow("Inicio", Icons.Default.Dashboard, selected == null) { selected = null }
                sections.forEach { section ->
                    NavigationRow(section.title, section.icon, selected == section.title) { selected = section.title }
                }
                Spacer(Modifier.weight(1f))
                HorizontalDivider(color = Color(0xFF34465D))
                Text("Aplicación de escritorio · v1.0", color = Color(0xFF9AACC1), fontSize = 11.sp, modifier = Modifier.padding(8.dp))
            }

            Column(Modifier.fillMaxSize()) {
                Row(
                    Modifier.fillMaxWidth().background(Color.White).padding(horizontal = 30.dp, vertical = 17.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(selected ?: "Panel de inicio", fontSize = 21.sp, fontWeight = FontWeight.SemiBold, color = Ink)
                        Text("Gestión centralizada de módulos", color = Muted, fontSize = 12.sp)
                    }
                    Surface(color = Color(0xFFEAF1F8), shape = MaterialTheme.shapes.large) {
                        Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AccountCircle, null, tint = Blue, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(7.dp))
                            Text("Administrador", color = Navy, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
                Box(Modifier.fillMaxSize().padding(26.dp)) {
                    if (selected == null) HomeScreen(onOpen = { selected = it })
                    else SectionScreen(selected!!)
                }
            }
        }
    }
}

@Composable
private fun NavigationRow(label: String, icon: ImageVector, active: Boolean, onClick: () -> Unit) {
    NavigationDrawerItem(
        label = { Text(label, fontSize = 13.sp, fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal) },
        selected = active,
        onClick = onClick,
        icon = { Icon(icon, null, modifier = Modifier.size(19.dp)) },
        colors = NavigationDrawerItemDefaults.colors(
            selectedContainerColor = Color(0xFF263D58),
            unselectedContainerColor = Color.Transparent,
            selectedTextColor = Color.White,
            unselectedTextColor = Color(0xFFD0D9E4),
            selectedIconColor = Color(0xFF8FC2F5),
            unselectedIconColor = Color(0xFF9AACC1)
        ),
        modifier = Modifier.height(46.dp)
    )
}

@Composable
private fun HomeScreen(onOpen: (String) -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Text("Bienvenido al espacio de trabajo", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Navy)
        Spacer(Modifier.height(6.dp))
        Text("Selecciona un módulo para comenzar. Todas las herramientas del proyecto están disponibles desde este panel.", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(24.dp))
        Surface(color = Navy, shape = MaterialTheme.shapes.large, modifier = Modifier.fillMaxWidth()) {
            Row(Modifier.padding(24.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Panel de control", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(6.dp))
                    Text("Acceso rápido a los módulos y componentes de KotlinVentanas.", color = Color(0xFFD2DCE8), fontSize = 13.sp)
                }
                Icon(Icons.Default.Apps, null, tint = Color(0xFF8FC2F5), modifier = Modifier.size(48.dp))
            }
        }
        Spacer(Modifier.height(26.dp))
        Text("MÓDULOS DISPONIBLES", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Spacer(Modifier.height(12.dp))
        sections.chunked(2).forEach { rowSections ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                rowSections.forEach { section ->
                    Surface(
                        onClick = { onOpen(section.title) }, color = Color.White,
                        shape = MaterialTheme.shapes.large, shadowElevation = 1.dp,
                        modifier = Modifier.weight(1f).padding(bottom = 14.dp)
                    ) {
                        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(color = Color(0xFFEAF1F8), shape = MaterialTheme.shapes.medium) {
                                Icon(section.icon, null, tint = Blue, modifier = Modifier.padding(11.dp).size(22.dp))
                            }
                            Spacer(Modifier.width(14.dp))
                            Column(Modifier.weight(1f)) {
                                Text(section.title, color = Ink, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                                Spacer(Modifier.height(4.dp))
                                Text(section.description, color = Muted, fontSize = 12.sp)
                            }
                            Icon(Icons.Default.ChevronRight, null, tint = Muted)
                        }
                    }
                }
                if (rowSections.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun SectionScreen(title: String) {
    val section = sections.first { it.title == title }
    Surface(color = Color.White, shape = MaterialTheme.shapes.large, modifier = Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(section.icon, null, tint = Blue, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(title, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, color = Navy)
                    Text(section.description, fontSize = 12.sp, color = Muted)
                }
            }
            HorizontalDivider(Modifier.padding(vertical = 18.dp), color = Color(0xFFE5EAF0))
            Box(Modifier.fillMaxSize()) {
                when (title) {
                    "Calificaciones" -> PantallaCalificacion()
                    "Switches" -> PantallaSwitch()
                    "Lista de comidas" -> ListaComidas()
                    "Alerta de fraude" -> FraudAlertCard()
                    "Redes sociales" -> RedesSociales()
                    "Iconos" -> Iconos()
                    "Tarjeta y fuentes" -> Tarjeta()
                    "Menú de opciones" -> ComboBoxEjemplo()
                }
            }
        }
    }
}
