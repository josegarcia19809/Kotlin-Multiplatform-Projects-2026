package org.example.huespedes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.rememberWindowState

@Composable
fun VentanaPrincipal() {
    LaunchedEffect(Unit) { HuespedService.leerArchivo() }

    var mostrarVentanaAgregar by remember { mutableStateOf(false) }
    var mostrarVentanaEditar by remember { mutableStateOf(false) }
    var indiceEditar by remember { mutableIntStateOf(-1) }
    var mostrarConfirmacionEliminar by remember { mutableStateOf(false) }
    var indiceEliminar by remember { mutableIntStateOf(-1) }
    var mostrarVentanaBuscar by remember { mutableStateOf(false) }
    var mostrarVentanaFiltrar by remember { mutableStateOf(false) }
    var mostrarVentanaOrdenar by remember { mutableStateOf(false) }

    HuespedesTheme {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.fillMaxSize().padding(horizontal = 32.dp, vertical = 28.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("GESTIÓN DE ALOJAMIENTO", style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        Text("Huéspedes", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text("Administra la información y estancia de tus huéspedes.",
                            style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Button(onClick = { mostrarVentanaAgregar = true }, shape = RoundedCornerShape(10.dp)) {
                        Text("＋  Nuevo huésped")
                    }
                }

                Spacer(Modifier.height(24.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    ResumenCard("Huéspedes registrados", HuespedService.huespedes.size.toString(), Modifier.weight(1f))
                    ResumenCard("Estancias activas", HuespedService.huespedes.count { it.dias > 0 }.toString(), Modifier.weight(1f))
                    ResumenCard("Nacionalidades", HuespedService.huespedes.map { it.nacionalidad.trim().lowercase() }.distinct().size.toString(), Modifier.weight(1f))
                }

                Spacer(Modifier.height(22.dp))
                Card(Modifier.fillMaxSize(), shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(Modifier.fillMaxSize().padding(20.dp)) {
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text("Directorio de huéspedes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                                Text("${HuespedService.huespedes.size} registros", style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            OutlinedButton(onClick = { mostrarVentanaBuscar = true }, shape = RoundedCornerShape(9.dp)) { Text("⌕  Buscar") }
                            Spacer(Modifier.width(8.dp))
                            OutlinedButton(onClick = { mostrarVentanaFiltrar = true }, shape = RoundedCornerShape(9.dp)) { Text("Filtrar") }
                            Spacer(Modifier.width(8.dp))
                            OutlinedButton(onClick = { mostrarVentanaOrdenar = true }, shape = RoundedCornerShape(9.dp)) { Text("Ordenar por días") }
                        }
                        Spacer(Modifier.height(18.dp))
                        Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp)).padding(horizontal = 14.dp, vertical = 12.dp)) {
                            Encabezado("HUÉSPED", Modifier.weight(2f))
                            Encabezado("TELÉFONO", Modifier.weight(1.35f))
                            Encabezado("ESTANCIA", Modifier.weight(.8f))
                            Encabezado("NACIONALIDAD", Modifier.weight(1.25f))
                            Spacer(Modifier.width(142.dp))
                        }
                        if (HuespedService.huespedes.isEmpty()) {
                            Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                Text("Aún no hay huéspedes", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                Spacer(Modifier.height(6.dp))
                                Text("Agrega un registro para comenzar a organizar las estancias.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        } else {
                            LazyColumn(Modifier.fillMaxWidth()) {
                                itemsIndexed(HuespedService.huespedes) { index, huesped ->
                                    Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Column(Modifier.weight(2f)) {
                                            Text(huesped.nombre, fontWeight = FontWeight.Medium)
                                            Text("Registro de huésped", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                        Text(huesped.telefono, Modifier.weight(1.35f), color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text("${huesped.dias} días", Modifier.weight(.8f), color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(huesped.nacionalidad, Modifier.weight(1.25f), color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            TextButton(onClick = { indiceEditar = index; mostrarVentanaEditar = true }) { Text("Editar") }
                                            TextButton(onClick = { indiceEliminar = index; mostrarConfirmacionEliminar = true }, colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)) { Text("Eliminar") }
                                        }
                                    }
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = .55f))
                                }
                            }
                        }
                    }
                }
            }
        }

        if (mostrarVentanaAgregar) Window(onCloseRequest = { mostrarVentanaAgregar = false }, title = "Nuevo huésped", state = rememberWindowState(width = 480.dp, height = 560.dp, position = WindowPosition(Alignment.Center))) {
            HuespedesTheme { VentanaAgregar { mostrarVentanaAgregar = false } }
        }
        if (mostrarVentanaEditar && indiceEditar in HuespedService.huespedes.indices) Window(onCloseRequest = { mostrarVentanaEditar = false }, title = "Editar huésped", state = rememberWindowState(width = 480.dp, height = 560.dp, position = WindowPosition(Alignment.Center))) {
            HuespedesTheme { VentanaEditar(indiceEditar, HuespedService.huespedes[indiceEditar]) { mostrarVentanaEditar = false } }
        }
        if (mostrarConfirmacionEliminar && indiceEliminar in HuespedService.huespedes.indices) Window(onCloseRequest = { mostrarConfirmacionEliminar = false }, title = "Eliminar huésped", state = rememberWindowState(width = 390.dp, height = 210.dp, position = WindowPosition(Alignment.Center))) {
            HuespedesTheme {
                Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
                    Text("¿Eliminar este registro?", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(8.dp))
                    Text("Se eliminará a ${HuespedService.huespedes[indiceEliminar].nombre} del directorio.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(22.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(onClick = { HuespedService.huespedes.removeAt(indiceEliminar); HuespedService.guardarArchivo(); mostrarConfirmacionEliminar = false }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) { Text("Eliminar") }
                        OutlinedButton(onClick = { mostrarConfirmacionEliminar = false }) { Text("Cancelar") }
                    }
                }
            }
        }
        if (mostrarVentanaBuscar) Window(onCloseRequest = { mostrarVentanaBuscar = false }, title = "Buscar huésped", state = rememberWindowState(width = 480.dp, height = 500.dp, position = WindowPosition(Alignment.Center))) { HuespedesTheme { VentanaBuscar { mostrarVentanaBuscar = false } } }
        if (mostrarVentanaFiltrar) Window(onCloseRequest = { mostrarVentanaFiltrar = false }, title = "Filtrar huéspedes", state = rememberWindowState(width = 800.dp, height = 600.dp, position = WindowPosition(Alignment.Center))) { HuespedesTheme { VentanaFiltrar { mostrarVentanaFiltrar = false } } }
        if (mostrarVentanaOrdenar) Window(onCloseRequest = { mostrarVentanaOrdenar = false }, title = "Ordenar huéspedes", state = rememberWindowState(width = 800.dp, height = 600.dp, position = WindowPosition(Alignment.Center))) { HuespedesTheme { VentanaOrdenar { mostrarVentanaOrdenar = false } } }
    }
}

@Composable
private fun ResumenCard(titulo: String, valor: String, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.padding(horizontal = 20.dp, vertical = 16.dp)) {
            Text(titulo, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(6.dp))
            Text(valor, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun Encabezado(texto: String, modifier: Modifier = Modifier) {
    Text(texto, modifier, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
}
