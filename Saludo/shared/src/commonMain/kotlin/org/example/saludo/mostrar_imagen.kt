package org.example.saludo

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import saludo.shared.generated.resources.Res
import saludo.shared.generated.resources.rana

@Composable
fun mostrarImagen() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Galería", fontSize = 22.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF17324D))
        Text("Una imagen de la colección", color = Color(0xFF667788))
        Image(
            painter = painterResource(Res.drawable.rana),
            contentDescription = "Rana",
            modifier = Modifier.height(300.dp).clip(RoundedCornerShape(18.dp)).background(Color(0xFFEAF2F8)),
            contentScale = ContentScale.Fit
        )
        Text("Hola, soy José L. García Morales", color = Color(0xFF17324D), fontWeight = FontWeight.Medium)
    }
}
