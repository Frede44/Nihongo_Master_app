package com.example.nihongomaster.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Canvas
import com.example.nihongomaster.ui.theme.PinkAccent
import kotlin.math.sin
import kotlin.random.Random

private data class Petal(
    val xFraction: Float,
    val initialY: Float,
    val radius: Float,
    val speed: Float,
    val alpha: Float
)

@Composable
fun Sakurabackground(){
    val petals = remember{
        List(18){
            Petal(
                xFraction = Random.nextFloat(),
                initialY = Random.nextFloat(),
                radius = Random.nextFloat() * 6f + 4f,
                speed = Random.nextFloat() * 0.4f + 0.2f,
                alpha = Random.nextFloat() * 0.25f + 0.08f
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "sakura")
    val animProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 14000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "fall"
    )

    Canvas(modifier = Modifier.fillMaxSize()){
        petals.forEach { petal ->
            val currentY = ((petal.initialY + animProgress * petal.speed) % 1f)* size.height
            val currentX = (petal.xFraction * size.width) + sin(currentY / 60f) * 18f
            drawCircle(
                color = PinkAccent.copy(alpha = petal.alpha),
                radius = petal.radius,
                center = Offset(currentX, currentY)
            )
        }
    }
}