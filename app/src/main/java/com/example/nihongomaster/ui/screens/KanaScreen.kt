package com.example.nihongomaster.ui.screens


import android.speech.tts.TextToSpeech
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.data.KanaRepository
import com.example.nihongomaster.model.KanaGroup
import com.example.nihongomaster.model.KanaItem
import com.example.nihongomaster.model.KanaType
import com.example.nihongomaster.ui.components.KanaDetailDialog
import com.example.nihongomaster.ui.theme.*
import java.util.Locale

@Composable
fun KanaScreen(
    kanaType: KanaType,
    masteredIds: Set<String>,
    onToggleMastered: (String) -> Unit,
    selectedGroup: KanaGroup = KanaGroup.BASICOS,
    onSelectGroup: (KanaGroup) -> Unit = {},
    showHeaderControls: Boolean = true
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

    var selectedItem by remember { mutableStateOf<KanaItem?>(null) }

    val rows = remember(kanaType, selectedGroup) {
        KanaRepository.getRows(kanaType, selectedGroup)
    }

    val accentColor = if (kanaType == KanaType.HIRAGANA) PinkAccent else BlueKatakana

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 10.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (showHeaderControls) {
            item {
                Column {
                    Text(
                        text = "${kanaType.glyph} ${kanaType.title}",
                        color = TextPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = if (kanaType == KanaType.HIRAGANA)
                            "El silabario fonético fundamental para palabras de origen japonés."
                        else
                            "El silabario usado para palabras extranjeras, préstamos y énfasis.",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        KanaGroup.entries.forEach { group ->
                            val isSelected = group == selectedGroup
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(if (isSelected) CrimsonPrimary else SurfaceCard)
                                    .border(
                                        1.dp,
                                        if (isSelected) CrimsonPrimary else BorderCard,
                                        RoundedCornerShape(18.dp)
                                    )
                                    .clickable { onSelectGroup(group) }
                                    .padding(horizontal = 14.dp, vertical = 7.dp)
                            ) {
                                Text(
                                    text = group.label,
                                    color = if (isSelected) TextPrimary else TextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }

        items(rows) { kanaRow ->
            Column {
                Text(
                    text = if (kanaRow.rowName.length <= 2) "Fila ${kanaRow.rowName}" else kanaRow.rowName,
                    color = accentColor,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 6.dp, start = 4.dp)
                )

                val columns = selectedGroup.columns
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (colIndex in 0 until columns) {
                        val item = kanaRow.items.getOrNull(colIndex)
                        if (item != null) {
                            val isMastered = masteredIds.contains(item.id)
                            KanaGridCell(
                                item = item,
                                isMastered = isMastered,
                                modifier = Modifier.weight(1f),
                                onClick = { selectedItem = item }
                            )
                        } else if (colIndex < kanaRow.items.size) {
                            EmptyPlaceholderCell(modifier = Modifier.weight(1f))
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }

    selectedItem?.let { item ->
        val isMastered = masteredIds.contains(item.id)
        KanaDetailDialog(
            item = item,
            isMastered = isMastered,
            onToggleMastered = { onToggleMastered(item.id) },
            onSpeak = { text ->
                tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
            },
            onDismiss = { selectedItem = null }
        )
    }
}

@Composable
private fun KanaGridCell(
    item: KanaItem,
    isMastered: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(68.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isMastered) EmeraldSuccess.copy(alpha = 0.14f) else SurfaceCard
        ),
        border = BorderStroke(1.dp, if (isMastered) EmeraldSuccess else BorderCard)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (isMastered) {
                Text(
                    text = "✓",
                    color = EmeraldSuccess,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(end = 5.dp, top = 2.dp)
                )
            }
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = item.character,
                    color = TextPrimary,
                    fontSize = if (item.character.length > 1) 18.sp else 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = item.romaji,
                    color = GoldAccent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun EmptyPlaceholderCell(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(68.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceCard.copy(alpha = 0.35f))
            .border(1.dp, BorderCard.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "·", color = TextSecondary, fontSize = 18.sp)
    }
}