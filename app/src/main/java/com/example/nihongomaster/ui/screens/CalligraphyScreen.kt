package com.example.nihongomaster.ui.screens

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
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
fun CalligraphyScreen(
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
    // Mazo seleccionado: Hiragana, Katakana o Kanji
    val calligraphyDecks = remember {
        listOf(PracticeDeck.HIRAGANA, PracticeDeck.KATAKANA, PracticeDeck.KANJI)
    }
    var selectedDeck by remember { mutableStateOf(PracticeDeck.HIRAGANA) }
    val cards = remember(selectedDeck) { PracticeRepository.getDeckCards(selectedDeck) }
    var currentIndex by remember(selectedDeck) { mutableIntStateOf(0) }
    val currentCard = cards[currentIndex]
    val isMastered = masteredIds.contains(currentCard.id)
    // Estados del lienzo de dibujo
    val strokes = remember(selectedDeck, currentIndex) { mutableStateListOf<List<Offset>>() }
    var currentStroke by remember(selectedDeck, currentIndex) { mutableStateOf<List<Offset>>(emptyList()) }
    var showGuideCharacter by remember { mutableStateOf(true) }
    var brushWidth by remember { mutableFloatStateOf(26f) }
    var brushColor by remember { mutableStateOf(TextPrimary) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(4.dp))
        // 1. Selector de silabario: Hiragana | Katakana | Kanji
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            calligraphyDecks.forEach { deck ->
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
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "${deck.icon} ${deck.title}",
                        color = if (isSelected) TextPrimary else TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        // 2. Barra deslizable con todas las letras para elegir cualquiera rápidamente
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            itemsIndexed(cards) { index, item ->
                val isCurrent = index == currentIndex
                val itemMastered = masteredIds.contains(item.id)
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            when {
                                isCurrent -> CrimsonPrimary
                                itemMastered -> EmeraldSuccess.copy(alpha = 0.18f)
                                else -> SurfaceCard
                            }
                        )
                        .border(
                            1.dp,
                            when {
                                isCurrent -> CrimsonPrimary
                                itemMastered -> EmeraldSuccess
                                else -> BorderCard
                            },
                            RoundedCornerShape(10.dp)
                        )
                        .clickable { currentIndex = index },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.frontText,
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        // 3. Información del carácter actual + botón de audio y ocultar guía
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(SurfaceCard)
                .border(1.dp, BorderCard, RoundedCornerShape(14.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = currentCard.frontText,
                        color = TextPrimary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = currentCard.primaryAnswer,
                        color = GoldAccent,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = "Trazos realizados: ${strokes.size}",
                    color = TextSecondary,
                    fontSize = 12.sp
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Botón Escuchar pronunciación
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(BgDark)
                        .border(1.dp, BorderCard, RoundedCornerShape(10.dp))
                        .clickable {
                            tts?.speak(currentCard.frontText, TextToSpeech.QUEUE_FLUSH, null, null)
                        }
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                ) {
                    Text("🔊", fontSize = 14.sp)
                }
                // Botón Mostrar / Ocultar plantilla de fondo
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (showGuideCharacter) CrimsonPrimary.copy(alpha = 0.2f) else BgDark)
                        .border(
                            1.dp,
                            if (showGuideCharacter) CrimsonPrimary else BorderCard,
                            RoundedCornerShape(10.dp)
                        )
                        .clickable { showGuideCharacter = !showGuideCharacter }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = if (showGuideCharacter) "👁️ Guía: ON" else "👁️ Guía: OFF",
                        color = if (showGuideCharacter) PinkAccent else TextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        // 4. LIENZO DE PLANA DE CALIGRAFÍA (Cuadrícula Genkō yōshi + Letra Guía + Dibujo táctil)
        Box(
            modifier = Modifier
                .size(290.dp)
                .clip(RoundedCornerShape(22.dp))
                .background( Color(0xFF101018))
                .border(
                    width = 2.dp,
                    color = if (isMastered) EmeraldSuccess else BorderCard,
                    shape = RoundedCornerShape(22.dp)
                )
                .clipToBounds(),
            contentAlignment = Alignment.Center
        ) {
            // A) Carácter Guía en el fondo para calcar con el dedo
            if (showGuideCharacter) {
                Text(
                    text = currentCard.frontText,
                    color = TextPrimary.copy(alpha = 0.16f),
                    fontSize = 210.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            // B) Cuadrícula de caligrafía y trazos del dedo
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(selectedDeck, currentIndex) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                currentStroke = listOf(offset)
                            },
                            onDrag = { change, _ ->
                                change.consume()
                                currentStroke = currentStroke + change.position
                            },
                            onDragEnd = {
                                if (currentStroke.isNotEmpty()) {
                                    strokes.add(currentStroke)
                                    currentStroke = emptyList()
                                }
                            },
                            onDragCancel = {
                                currentStroke = emptyList()
                            }
                        )
                    }
            ) {
                val dashEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 14f), 0f)
                val gridColor = BorderCard.copy(alpha = 0.75f)
                // Línea guía vertical central
                drawLine(
                    color = gridColor,
                    start = Offset(size.width / 2f, 0f),
                    end = Offset(size.width / 2f, size.height),
                    strokeWidth = 2f,
                    pathEffect = dashEffect
                )
                // Línea guía horizontal central
                drawLine(
                    color = gridColor,
                    start = Offset(0f, size.height / 2f),
                    end = Offset(size.width, size.height / 2f),
                    strokeWidth = 2f,
                    pathEffect = dashEffect
                )
                // Diagonales sutiles de referencia
                drawLine(
                    color = gridColor.copy(alpha = 0.35f),
                    start = Offset(0f, 0f),
                    end = Offset(size.width, size.height),
                    strokeWidth = 1.5f,
                    pathEffect = dashEffect
                )
                drawLine(
                    color = gridColor.copy(alpha = 0.35f),
                    start = Offset(size.width, 0f),
                    end = Offset(0f, size.height),
                    strokeWidth = 1.5f,
                    pathEffect = dashEffect
                )
                // Función auxiliar para dibujar cada trazo del usuario con efecto pincel
                fun drawBrushStroke(points: List<Offset>) {
                    if (points.isEmpty()) return
                    if (points.size == 1) {
                        drawCircle(
                            color = brushColor,
                            radius = brushWidth / 2f,
                            center = points.first()
                        )
                    } else {
                        val path = Path().apply {
                            moveTo(points.first().x, points.first().y)
                            for (i in 1 until points.size) {
                                val prev = points[i - 1]
                                val curr = points[i]
                                val midX = (prev.x + curr.x) / 2f
                                val midY = (prev.y + curr.y) / 2f
                                quadraticTo(prev.x, prev.y, midX, midY)
                            }
                            lineTo(points.last().x, points.last().y)
                        }
                        drawPath(
                            path = path,
                            color = brushColor,
                            style = Stroke(
                                width = brushWidth,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }
                }
                // Dibujamos todos los trazos guardados + el trazo actual en movimiento
                strokes.forEach { strokePoints -> drawBrushStroke(strokePoints) }
                drawBrushStroke(currentStroke)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        // 5. Selector de color de tinta y grosor del pincel
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Colores de tinta
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Tinta:", color = TextSecondary, fontSize = 12.sp)
                listOf(TextPrimary, CrimsonPrimary, GoldAccent, EmeraldSuccess, BlueKatakana).forEach { color ->
                    val isSelectedColor = brushColor == color
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(
                                width = if (isSelectedColor) 2.5.dp else 1.dp,
                                color = if (isSelectedColor) PinkAccent else BorderCard,
                                shape = CircleShape
                            )
                            .clickable { brushColor = color }
                    )
                }
            }
            // Grosor del pincel
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf("Fino" to 16f, "Medio" to 26f, "Grueso" to 38f).forEach { (label, size) ->
                    val selected = brushWidth == size
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (selected) CrimsonPrimary else SurfaceCard)
                            .border(1.dp, if (selected) CrimsonPrimary else BorderCard, RoundedCornerShape(8.dp))
                            .clickable { brushWidth = size }
                            .padding(horizontal = 8.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = label,
                            color = if (selected) TextPrimary else TextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        // 6. Botones de control de la plana: ↩️ Deshacer | 🗑️ Limpiar | ⭐ Dominado
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = {
                    if (strokes.isNotEmpty()) {
                        strokes.removeAt(strokes.lastIndex)
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(46.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderCard),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary)
            ) {
                Text("↩️ Deshacer", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
            OutlinedButton(
                onClick = {
                    strokes.clear()
                    currentStroke = emptyList()
                },
                modifier = Modifier
                    .weight(1f)
                    .height(46.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BorderCard),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = PinkAccent)
            ) {
                Text("🗑️ Limpiar", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }
            Button(
                onClick = { onToggleMastered(currentCard.id) },
                modifier = Modifier
                    .weight(1.1f)
                    .height(46.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isMastered) EmeraldSuccess else CrimsonPrimary
                )
            ) {
                Text(
                    text = if (isMastered) "✓ Dominado" else "⭐ Dominar",
                    color = if (isMastered) BgDark else TextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        // 7. Navegación inferior: ‹ Anterior | 🔀 Al azar | Siguiente ›
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = {
                    currentIndex = if (currentIndex > 0) currentIndex - 1 else cards.lastIndex
                }
            ) {
                Text("‹ Anterior", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
            TextButton(
                onClick = {
                    currentIndex = cards.indices.random()
                }
            ) {
                Text("🔀 Letra al azar", color = GoldAccent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            TextButton(
                onClick = {
                    currentIndex = if (currentIndex < cards.lastIndex) currentIndex + 1 else 0
                }
            ) {
                Text("Siguiente ›", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}