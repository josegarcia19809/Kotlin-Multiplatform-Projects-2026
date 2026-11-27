package org.example.saludo

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.geometry.Offset
import kotlin.random.Random
import androidx.compose.animation.core.rememberInfiniteTransition

data class Particle(
    val x: Float,
    val y: Float,
    val size: Float,
    val scale: Float,
    val speed: Float,
    val delay: Float
)

@Composable
fun MotionAnimationView() {

    val randomCircle = remember {
        Random.nextInt(6, 13)
    }

    val particles = remember {
        List(randomCircle) {
            Particle(
                x = Random.nextFloat() * 256f,
                y = Random.nextFloat() * 256f,
                size = Random.nextInt(4, 81).toFloat(),
                scale = Random.nextDouble(0.1, 2.0).toFloat(),
                speed = Random.nextDouble(0.05, 1.0).toFloat(),
                delay = Random.nextDouble(0.0, 2.0).toFloat()
            )
        }
    }

    val transition = rememberInfiniteTransition()
    val scales = particles.map { particle ->
        transition.animateFloat(
            initialValue = 0.55f,
            targetValue = particle.scale.coerceIn(0.8f, 1.8f),
            animationSpec = infiniteRepeatable(
                animation = tween((1800 / particle.speed).toInt(), easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            )
        )
    }
    val driftX = particles.map { particle ->
        transition.animateFloat(
            initialValue = -24f,
            targetValue = 24f,
            animationSpec = infiniteRepeatable(
                animation = tween((3200 / particle.speed).toInt(), easing = LinearEasing),
                repeatMode = RepeatMode.Reverse,
                initialStartOffset = StartOffset((particle.delay * 1000).toInt())
            )
        )
    }
    val driftY = particles.map { particle ->
        transition.animateFloat(
            initialValue = 20f,
            targetValue = -28f,
            animationSpec = infiniteRepeatable(
                animation = tween((2600 / particle.speed).toInt(), easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse,
                initialStartOffset = StartOffset((particle.delay * 700).toInt())
            )
        )
    }
    val rotations = particles.map { particle ->
        transition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween((7000 / particle.speed).toInt(), easing = LinearEasing),
                repeatMode = RepeatMode.Restart,
                initialStartOffset = StartOffset((particle.delay * 1000).toInt())
            )
        )
    }
    val opacity = particles.map { particle ->
        transition.animateFloat(
            initialValue = 0.18f,
            targetValue = 0.72f,
            animationSpec = infiniteRepeatable(
                animation = tween((1400 / particle.speed).toInt()),
                repeatMode = RepeatMode.Reverse
            )
        )
    }

    Column(
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.padding(16.dp)
    ) {
        androidx.compose.material3.Text(
            "Animación de partículas",
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF17324D)
        )
        androidx.compose.material3.Text("Formas y movimiento generados en tiempo real", color = Color(0xFF667788))
        Canvas(
            modifier = Modifier
                .padding(top = 8.dp)
                .size(300.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xFF17324D))
        ) {
            val colors = listOf(Color(0xFF8CC7E8), Color(0xFF73D6C2), Color(0xFFFFD18B), Color(0xFFB7A5FF))
            particles.forEachIndexed { index, particle ->
                val scale = scales[index].value
                val center = Offset(particle.x + driftX[index].value, particle.y + driftY[index].value)
                val radius = (particle.size / 2) * scale
                val color = colors[index % colors.size].copy(alpha = opacity[index].value)

                // Una estela tenue hace más evidente el desplazamiento de cada partícula.
                drawLine(
                    color = color.copy(alpha = opacity[index].value * 0.28f),
                    start = Offset(particle.x, particle.y),
                    end = center,
                    strokeWidth = (radius * 0.22f).coerceAtLeast(1f)
                )
                if (index % 3 == 0) {
                    rotate(rotations[index].value, pivot = center) {
                        drawRoundRect(
                            color = color,
                            topLeft = Offset(center.x - radius, center.y - radius),
                            size = Size(radius * 2, radius * 2),
                            cornerRadius = CornerRadius(radius * 0.35f)
                        )
                    }
                } else {
                    drawCircle(color = color, radius = radius, center = center)
                }
            }
        }
    }
}
