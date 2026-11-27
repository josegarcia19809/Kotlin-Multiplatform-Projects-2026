package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private enum class AccountAction(val label: String, val icon: ImageVector) {
    Profile("Perfil", Icons.Default.Person),
    Settings("Configuración", Icons.Default.Settings),
    SignOut("Cerrar sesión", Icons.Default.Logout)
}

@Composable
fun ComboBoxEjemplo() {
    var expanded by remember { mutableStateOf(false) }
    var selectedAction by remember { mutableStateOf(AccountAction.Profile) }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var confirmSignOut by remember { mutableStateOf(false) }
    var signedIn by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterVertically)
    ) {
        Icon(Icons.Default.AccountCircle, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(54.dp))
        Text("Cuenta y preferencias", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
        Text("Administra tu perfil, configuración y sesión.", color = MaterialTheme.colorScheme.onSurfaceVariant)

        Box {
            OutlinedButton(onClick = { expanded = true }) {
                Icon(selectedAction.icon, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(selectedAction.label)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Default.ArrowDropDown, "Abrir opciones")
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                AccountAction.values().forEach { action ->
                    DropdownMenuItem(
                        text = { Text(action.label) },
                        leadingIcon = { Icon(action.icon, null) },
                        onClick = {
                            expanded = false
                            if (action == AccountAction.SignOut) confirmSignOut = true
                            else selectedAction = action
                        }
                    )
                }
            }
        }

        ElevatedCard(modifier = Modifier.widthIn(min = 300.dp, max = 480.dp).fillMaxWidth()) {
            when {
                !signedIn -> Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Icon(Icons.Default.Lock, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
                    Text("Sesión cerrada", fontWeight = FontWeight.SemiBold)
                    Text("Tu sesión local se ha cerrado.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Button(onClick = { signedIn = true; selectedAction = AccountAction.Profile }) { Text("Volver al perfil") }
                }
                selectedAction == AccountAction.Profile -> Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Perfil", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    HorizontalDivider()
                    AccountDetail("Nombre", "Administrador")
                    AccountDetail("Rol", "Gestión del sistema")
                    AccountDetail("Estado", "Activo")
                }
                else -> Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Configuración", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    HorizontalDivider()
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(1f)) {
                            Text("Notificaciones")
                            Text("Recibir avisos de actividad", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
                        }
                        Switch(checked = notificationsEnabled, onCheckedChange = { notificationsEnabled = it })
                    }
                    Text(if (notificationsEnabled) "Las notificaciones están activadas." else "Las notificaciones están pausadas.", color = MaterialTheme.colorScheme.primary, fontSize = 12.sp)
                }
            }
        }
    }

    if (confirmSignOut) {
        AlertDialog(
            onDismissRequest = { confirmSignOut = false },
            title = { Text("¿Cerrar sesión?") },
            text = { Text("Se cerrará la sesión local de esta pantalla.") },
            confirmButton = {
                TextButton(onClick = { signedIn = false; confirmSignOut = false }) { Text("Cerrar sesión") }
            },
            dismissButton = {
                TextButton(onClick = { confirmSignOut = false }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun AccountDetail(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontWeight = FontWeight.Medium)
    }
}
