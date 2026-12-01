package com.example.nihongomaster.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.navigation.AppScreen
import com.example.nihongomaster.ui.theme.BorderCard
import com.example.nihongomaster.ui.theme.CrimsonPrimary
import com.example.nihongomaster.ui.theme.SurfaceCard
import com.example.nihongomaster.ui.theme.TextPrimary
import com.example.nihongomaster.ui.theme.TextSecondary

// Definimos los 5 botones principales de la barra inferior
private enum class BottomTab(
    val icon: String,
    val label: String,
    val defaultScreen: AppScreen,
    val matchingScreens: Set<AppScreen>
) {
    HOME("🏠", "Inicio", AppScreen.HOME, setOf(AppScreen.HOME)),
    KANA("あ", "Kana", AppScreen.HIRAGANA, setOf(AppScreen.HIRAGANA, AppScreen.KATAKANA)),
    STUDY("漢", "Estudio", AppScreen.KANJI, setOf(AppScreen.KANJI, AppScreen.VOCAB)),
    PRACTICE(
        "🎯",
        "Práctica",
        AppScreen.FLASHCARDS,
        setOf(AppScreen.FLASHCARDS, AppScreen.QUIZ, AppScreen.CALLIGRAPHY)
    ),
    PROGRESS("📊", "Progreso", AppScreen.PROGRESS, setOf(AppScreen.PROGRESS))
}
@Composable
fun BottomNavBar(
    currentScreen: AppScreen,
    onSelectScreen: (AppScreen) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding() // Respeta la barra de gestos inferior de Android
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        // Contenedor flotante oscuro con bordes redondeados (como el diseño de Dribbble)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(SurfaceCard.copy(alpha = 0.96f))
                .border(1.dp, BorderCard, RoundedCornerShape(28.dp))
                .padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomTab.entries.forEach { tab ->
                val isSelected = currentScreen in tab.matchingScreens
                val pillBgColor by animateColorAsState(
                    targetValue = if (isSelected) CrimsonPrimary.copy(alpha = 0.22f) else Color.Transparent,
                    animationSpec = tween(250),
                    label = "pillBg"
                )
                val iconCircleColor by animateColorAsState(
                    targetValue = if (isSelected) CrimsonPrimary else Color.Transparent,
                    animationSpec = tween(250),
                    label = "iconCircle"
                )
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(pillBgColor)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            onSelectScreen(tab.defaultScreen)
                        }
                        .padding(
                            horizontal = if (isSelected) 12.dp else 10.dp,
                            vertical = 8.dp
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Ícono con cápsula de color cuando está activo
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(iconCircleColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tab.icon,
                            fontSize = 15.sp,
                            color = if (isSelected) TextPrimary else TextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    // El texto aparece suavemente al lado del ícono solo cuando está seleccionado
                    AnimatedVisibility(visible = isSelected) {
                        Row {
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = tab.label,
                                color = TextPrimary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                    }
                }
            }
        }
    }
}