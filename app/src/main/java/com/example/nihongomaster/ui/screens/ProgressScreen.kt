package com.example.nihongomaster.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.data.PracticeRepository
import com.example.nihongomaster.model.PracticeDeck
import com.example.nihongomaster.ui.theme.*
@Composable
fun ProgressScreen(
    masteredIds: Set<String>,
    onResetProgress: () -> Unit
) {
    val hiraganaMastered = PracticeRepository.hiraganaCards.count { it.id in masteredIds }
    val katakanaMastered = PracticeRepository.katakanaCards.count { it.id in masteredIds }
    val kanjiMastered = PracticeRepository.kanjiCards.count { it.id in masteredIds }
    val vocabMastered = PracticeRepository.vocabCards.count { it.id in masteredIds }
    val totalMastered = hiraganaMastered + katakanaMastered + kanjiMastered + vocabMastered
    var selectedFilterDeck by remember { mutableStateOf(PracticeDeck.HIRAGANA) }
    var showResetConfirm by remember { mutableStateOf(false) }
    val masteredItemsForDeck = remember(selectedFilterDeck, masteredIds) {
        PracticeRepository.getDeckCards(selectedFilterDeck).filter { it.id in masteredIds }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "📊 Tu Progreso",
            color = TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = "Resumen de tu dominio en los 231 elementos esenciales.",
            color = TextSecondary,
            fontSize = 13.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        // Anillo 1: Total (X / 231)
        RingCard(
            title = "Progreso Total",
            mastered = totalMastered,
            total = 231,
            unit = "elementos",
            ringColor = CrimsonPrimary,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))
        // Anillos 2 y 3: Hiragana (46) y Katakana (46)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            RingCard(
                title = "Hiragana",
                mastered = hiraganaMastered,
                total = 46,
                unit = "kana",
                ringColor = PinkAccent,
                modifier = Modifier.weight(1f)
            )
            RingCard(
                title = "Katakana",
                mastered = katakanaMastered,
                total = 46,
                unit = "kana",
                ringColor = BlueKatakana,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        // Anillos 4 y 5: Kanji (56) y Palabras (83)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            RingCard(
                title = "Kanji N5",
                mastered = kanjiMastered,
                total = 56,
                unit = "kanji",
                ringColor = GoldAccent,
                modifier = Modifier.weight(1f)
            )
            RingCard(
                title = "Palabras",
                mastered = vocabMastered,
                total = 83,
                unit = "palabras",
                ringColor = EmeraldSuccess,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        // Sección: Caracteres Dominados
        Text(
            text = "⭐ Caracteres Dominados",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PracticeDeck.entries.forEach { deck ->
                val selected = deck == selectedFilterDeck
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (selected) CrimsonPrimary else SurfaceCard)
                        .border(
                            1.dp,
                            if (selected) CrimsonPrimary else BorderCard,
                            RoundedCornerShape(20.dp)
                        )
                        .clickable { selectedFilterDeck = deck }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "${deck.icon} ${deck.title}",
                        color = if (selected) TextPrimary else TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        if (masteredItemsForDeck.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceCard)
                    .border(1.dp, BorderCard, RoundedCornerShape(16.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Aún no has marcado elementos de ${selectedFilterDeck.title} como dominados.",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                masteredItemsForDeck.chunked(3).forEach { rowCards ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowCards.forEach { item ->
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(EmeraldSuccess.copy(alpha = 0.14f))
                                    .border(1.dp, EmeraldSuccess, RoundedCornerShape(12.dp))
                                    .padding(vertical = 10.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = item.frontText,
                                    color = TextPrimary,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = item.primaryAnswer,
                                    color = GoldAccent,
                                    fontSize = 11.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        repeat(3 - rowCards.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(28.dp))
        // Botón Reiniciar Progreso
        OutlinedButton(
            onClick = { showResetConfirm = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, CrimsonPrimary),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = PinkAccent)
        ) {
            Text("🗑️ Reiniciar Progreso", fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            containerColor = SurfaceCard,
            titleContentColor = TextPrimary,
            textContentColor = TextSecondary,
            title = { Text("¿Reiniciar todo el progreso?") },
            text = { Text("Se borrarán todos los caracteres, kanji y palabras marcados como dominados.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CrimsonPrimary)
                ) {
                    Text("Sí, reiniciar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text("Cancelar", color = TextSecondary)
                }
            }
        )
    }
}
@Composable
private fun RingCard(
    title: String,
    mastered: Int,
    total: Int,
    unit: String,
    ringColor: Color,
    modifier: Modifier = Modifier
) {
    val progress = if (total > 0) (mastered.toFloat() / total).coerceIn(0f, 1f) else 0f
    val percent = (progress * 100).toInt()
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCard),
        border = BorderStroke(1.dp, BorderCard)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.size(76.dp),
                    color = ringColor,
                    trackColor = BorderCard,
                    strokeWidth = 7.dp
                )
                Text(
                    text = "$percent%",
                    color = TextPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = title, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Text(text = "$mastered / $total $unit", color = TextSecondary, fontSize = 12.sp)
        }
    }
}