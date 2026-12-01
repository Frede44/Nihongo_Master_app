package com.example.nihongomaster.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.data.PracticeRepository
import com.example.nihongomaster.model.PracticeDeck
import com.example.nihongomaster.ui.theme.*
import java.util.Locale
@Composable
fun FlashcardsScreen(
    masteredIds: Set<String>,
    onToggleMastered: (String) -> Unit
) {
    val context = LocalContext.current
    val tts = remember {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                engine?.language = Locale.JAPANESE
            }
        }
        engine
    }
    DisposableEffect(Unit) {
        onDispose { tts?.shutdown() }
    }
    var selectedDeck by remember { mutableStateOf(PracticeDeck.HIRAGANA) }
    var cards by remember(selectedDeck) {
        mutableStateOf(PracticeRepository.getDeckCards(selectedDeck))
    }
    var currentIndex by remember(selectedDeck) { mutableIntStateOf(0) }
    var isFlipped by remember(selectedDeck, currentIndex) { mutableStateOf(false) }
    val currentCard = cards[currentIndex]
    val isMastered = masteredIds.contains(currentCard.id)
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 380),
        label = "flip3D"
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(6.dp))
        // Selector de los 4 mazos: Hiragana (46), Katakana (46), Kanji (56), Palabras (83)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PracticeDeck.entries.forEach { deck ->
                val isSelected = deck == selectedDeck
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) CrimsonPrimary else SurfaceCard)
                        .border(
                            1.dp,
                            if (isSelected) CrimsonPrimary else BorderCard,
                            RoundedCornerShape(20.dp)
                        )
                        .clickable { selectedDeck = deck }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "${deck.icon} ${deck.title} (${deck.totalCount})",
                        color = if (isSelected) TextPrimary else TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        // Tarjeta 3D con Giro al tocar
        Card(
            modifier = Modifier
                .widthIn(max = 460.dp)
                .fillMaxWidth()
                .height(210.dp)
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 14f * density
                }
                .clickable { isFlipped = !isFlipped },
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceCard),
            border = BorderStroke(1.5.dp, if (isMastered) EmeraldSuccess else BorderCard)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                if (rotation <= 90f) {
                    // CARA FRONTAL
                    if (isMastered) {
                        Text(
                            text = "✓ Dominado",
                            color = EmeraldSuccess,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.align(Alignment.TopEnd)
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = currentCard.frontText,
                            color = TextPrimary,
                            fontSize = if (currentCard.frontText.length > 3) 34.sp else 64.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "👆 Toca para voltear",
                            color = TextSecondary,
                            fontSize = 12.sp
                        )
                    }
                } else {
                    // CARA TRASERA (invertida 180° para que el texto se lea derecho)
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer { rotationY = 180f },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = currentCard.backTitle,
                            color = GoldAccent,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = currentCard.backSubtitle,
                            color = TextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = currentCard.backExtra,
                            color = TextSecondary,
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        OutlinedButton(
                            onClick = {
                                tts?.speak(currentCard.frontText, TextToSpeech.QUEUE_FLUSH, null, null)
                            },
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BorderCard)
                        ) {
                            Text("🔊 Escuchar", color = TextPrimary, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(18.dp))
        // Controles de navegación: ‹ Anterior | Contador (1 / 46) | Siguiente ›
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(SurfaceCard)
                    .border(1.dp, BorderCard, CircleShape)
                    .clickable {
                        currentIndex = if (currentIndex > 0) currentIndex - 1 else cards.lastIndex
                    },
                contentAlignment = Alignment.Center
            ) {
                Text("‹", color = TextPrimary, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            }
            Text(
                text = "${currentIndex + 1} / ${cards.size}",
                color = TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(SurfaceCard)
                    .border(1.dp, BorderCard, CircleShape)
                    .clickable {
                        currentIndex = if (currentIndex < cards.lastIndex) currentIndex + 1 else 0
                    },
                contentAlignment = Alignment.Center
            ) {
                Text("›", color = TextPrimary, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(18.dp))
        // Botones inferiores: 🔀 Barajar y ⭐ Marcar como dominado
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = {
                    cards = cards.shuffled()
                    currentIndex = 0
                    isFlipped = false
                },
                modifier = Modifier
                    .weight(0.9f)
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BorderCard),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary)
            ) {
                Text("🔀 Barajar", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            }
            Button(
                onClick = { onToggleMastered(currentCard.id) },
                modifier = Modifier
                    .weight(1.3f)
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isMastered) EmeraldSuccess else CrimsonPrimary
                )
            ) {
                Text(
                    text = if (isMastered) "✓ Dominado" else "⭐ Dominado",
                    color = if (isMastered) BgDark else TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}