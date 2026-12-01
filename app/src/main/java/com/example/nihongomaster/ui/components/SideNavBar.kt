package com.example.nihongomaster.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.model.KanaGroup
import com.example.nihongomaster.model.KanjiCategory
import com.example.nihongomaster.model.VocabCategory
import com.example.nihongomaster.navigation.AppScreen
import com.example.nihongomaster.ui.theme.*

@Composable
fun SideNavBar(
    currentScreen: AppScreen,
    onSelectScreen: (AppScreen) -> Unit,
    selectedKanaGroup: KanaGroup,
    onSelectKanaGroup: (KanaGroup) -> Unit,
    selectedKanjiCategory: KanjiCategory,
    onSelectKanjiCategory: (KanjiCategory) -> Unit,
    selectedVocabCategory: VocabCategory,
    onSelectVocabCategory: (VocabCategory) -> Unit
) {
    val isKanaActive = currentScreen == AppScreen.HIRAGANA || currentScreen == AppScreen.KATAKANA
    val isStudyActive = currentScreen == AppScreen.KANJI || currentScreen == AppScreen.VOCAB
    val isPracticeActive = currentScreen == AppScreen.FLASHCARDS ||
            currentScreen == AppScreen.QUIZ ||
            currentScreen == AppScreen.CALLIGRAPHY

    Row(modifier = Modifier.fillMaxHeight()) {
        Column(
            modifier = Modifier
                .width(235.dp)
                .fillMaxHeight()
                .background(BgHeader)
                .systemBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 12.dp)
        ) {
            // 1. Logo "日 NihongoMaster" integrado arriba del Sidebar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onSelectScreen(AppScreen.HOME) }
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Brush.linearGradient(listOf(CrimsonPrimary, OrangeGradient))),
                    contentAlignment = Alignment.Center
                ) {
                    Text("日", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "NihongoMaster",
                    color = TextPrimary,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = BorderCard, thickness = 1.dp)
            Spacer(modifier = Modifier.height(10.dp))

            // 2. Botón: 🏠 Inicio
            SidebarMainItem(
                icon = "🏠",
                label = "Inicio",
                isSelected = currentScreen == AppScreen.HOME,
                onClick = { onSelectScreen(AppScreen.HOME) }
            )

            Spacer(modifier = Modifier.height(6.dp))

            // 3. Botón: あ Kana + Sub-opciones en árbol dentro del Sidebar
            SidebarMainItem(
                icon = "あ",
                label = "Kana",
                isSelected = isKanaActive,
                onClick = { if (!isKanaActive) onSelectScreen(AppScreen.HIRAGANA) }
            )
            if (isKanaActive) {
                SidebarSubGroup {
                    // Selector Hiragana | Katakana
                    SidebarTwoSwitch(
                        leftLabel = "あ Hiragana",
                        rightLabel = "ア Katakana",
                        isLeftSelected = currentScreen == AppScreen.HIRAGANA,
                        onSelectLeft = { onSelectScreen(AppScreen.HIRAGANA) },
                        onSelectRight = { onSelectScreen(AppScreen.KATAKANA) }
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    // Filtros: Básicos (46), Dakuten (25), Combinaciones (33)
                    KanaGroup.entries.forEach { group ->
                        SidebarFilterPill(
                            label = group.label,
                            isSelected = selectedKanaGroup == group,
                            onClick = { onSelectKanaGroup(group) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // 4. Botón: 漢 Estudio + Sub-opciones (Kanji / Palabras y sus categorías)
            SidebarMainItem(
                icon = "漢",
                label = "Estudio",
                isSelected = isStudyActive,
                onClick = { if (!isStudyActive) onSelectScreen(AppScreen.KANJI) }
            )
            if (isStudyActive) {
                SidebarSubGroup {
                    SidebarTwoSwitch(
                        leftLabel = "漢 Kanji",
                        rightLabel = "💬 Palabras",
                        isLeftSelected = currentScreen == AppScreen.KANJI,
                        onSelectLeft = { onSelectScreen(AppScreen.KANJI) },
                        onSelectRight = { onSelectScreen(AppScreen.VOCAB) }
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    if (currentScreen == AppScreen.KANJI) {
                        KanjiCategory.entries.forEach { category ->
                            SidebarFilterPill(
                                label = category.label,
                                isSelected = selectedKanjiCategory == category,
                                onClick = { onSelectKanjiCategory(category) }
                            )
                        }
                    } else {
                        VocabCategory.entries.forEach { category ->
                            SidebarFilterPill(
                                label = category.label,
                                isSelected = selectedVocabCategory == category,
                                onClick = { onSelectVocabCategory(category) }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // 5. Botón: 🎯 Práctica + Sub-opciones (Flashcards, Quiz, Caligrafía)
            SidebarMainItem(
                icon = "🎯",
                label = "Práctica",
                isSelected = isPracticeActive,
                onClick = { if (!isPracticeActive) onSelectScreen(AppScreen.FLASHCARDS) }
            )
            if (isPracticeActive) {
                SidebarSubGroup {
                    listOf(
                        AppScreen.FLASHCARDS,
                        AppScreen.QUIZ,
                        AppScreen.CALLIGRAPHY
                    ).forEach { practiceScreen ->
                        SidebarFilterPill(
                            label = "${practiceScreen.icon} ${practiceScreen.title}",
                            isSelected = currentScreen == practiceScreen,
                            onClick = { onSelectScreen(practiceScreen) }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // 6. Botón: 📊 Progreso
            SidebarMainItem(
                icon = "📊",
                label = "Progreso",
                isSelected = currentScreen == AppScreen.PROGRESS,
                onClick = { onSelectScreen(AppScreen.PROGRESS) }
            )
        }

        VerticalDivider(color = BorderCard, thickness = 1.dp)
    }
}

@Composable
private fun SidebarMainItem(
    icon: String,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (isSelected) CrimsonPrimary.copy(alpha = 0.22f) else Color.Transparent)
            .border(
                width = 1.dp,
                color = if (isSelected) CrimsonPrimary.copy(alpha = 0.5f) else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(if (isSelected) CrimsonPrimary else SurfaceCard),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = icon,
                color = if (isSelected) TextPrimary else TextSecondary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = label,
            color = if (isSelected) TextPrimary else TextSecondary,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}

@Composable
private fun SidebarSubGroup(content: @Composable ColumnScope.() -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .padding(start = 10.dp, top = 6.dp, bottom = 4.dp)
    ) {
        // Línea guía vertical tipo árbol
        Box(
            modifier = Modifier
                .width(2.dp)
                .fillMaxHeight()
                .background(BorderCard)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            content = content
        )
    }
}
@Composable
private fun SidebarTwoSwitch(
    leftLabel: String,
    rightLabel: String,
    isLeftSelected: Boolean,
    onSelectLeft: () -> Unit,
    onSelectRight: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(36.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(SurfaceCard)
            .border(1.dp, BorderCard, RoundedCornerShape(10.dp))
            .padding(3.dp),
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clip(RoundedCornerShape(8.dp))
                .background(if (isLeftSelected) CrimsonPrimary else Color.Transparent)
                .clickable { onSelectLeft() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = leftLabel,
                color = if (isLeftSelected) TextPrimary else TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false
            )
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clip(RoundedCornerShape(8.dp))
                .background(if (!isLeftSelected) CrimsonPrimary else Color.Transparent)
                .clickable { onSelectRight() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = rightLabel,
                color = if (!isLeftSelected) TextPrimary else TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

@Composable
private fun SidebarFilterPill(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(if (isSelected) CrimsonPrimary else SurfaceCard)
            .border(
                1.dp,
                if (isSelected) CrimsonPrimary else BorderCard,
                RoundedCornerShape(14.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 7.dp)
    ) {
        Text(
            text = label,
            color = if (isSelected) TextPrimary else TextSecondary,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}