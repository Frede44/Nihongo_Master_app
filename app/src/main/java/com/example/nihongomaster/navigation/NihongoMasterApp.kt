package com.example.nihongomaster.navigation



import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.data.PracticeRepository
import com.example.nihongomaster.data.ProgressManager
import com.example.nihongomaster.model.KanaGroup
import com.example.nihongomaster.model.KanaType
import com.example.nihongomaster.model.KanjiCategory
import com.example.nihongomaster.model.VocabCategory
import com.example.nihongomaster.ui.components.BottomNavBar
import com.example.nihongomaster.ui.components.Sakurabackground
import com.example.nihongomaster.ui.components.SideNavBar
import com.example.nihongomaster.ui.components.TopBar
import com.example.nihongomaster.ui.screens.*
import com.example.nihongomaster.ui.theme.*

@Composable
fun NihongoMasterApp() {
    val context = LocalContext.current
    val progressManager = remember { ProgressManager(context) }
    val masteredIds by progressManager.masteredIds.collectAsState()

    var currentScreen by remember { mutableStateOf(AppScreen.HOME) }

    // Estados compartidos con el Sidebar en modo horizontal
    var selectedKanaGroup by remember { mutableStateOf(KanaGroup.BASICOS) }
    var selectedKanjiCategory by remember { mutableStateOf(KanjiCategory.NUMEROS) }
    var selectedVocabCategory by remember { mutableStateOf(VocabCategory.SALUDOS) }

    val hiraganaCount = PracticeRepository.hiraganaCards.count { it.id in masteredIds }
    val katakanaCount = PracticeRepository.katakanaCards.count { it.id in masteredIds }
    val kanjiCount = PracticeRepository.kanjiCards.count { it.id in masteredIds }
    val vocabCount = PracticeRepository.vocabCards.count { it.id in masteredIds }

    val hiraganaProgress = (hiraganaCount / 46f).coerceIn(0f, 1f)
    val katakanaProgress = (katakanaCount / 46f).coerceIn(0f, 1f)
    val kanjiProgress = (kanjiCount / 56f).coerceIn(0f, 1f)
    val vocabProgress = (vocabCount / 83f).coerceIn(0f, 1f)

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(BgDark)
    ) {
        // Detecta con precisión absoluta si la pantalla es más ancha que alta (Horizontal)
        val isLandscape = maxWidth > maxHeight

        Sakurabackground()

        @Composable
        fun ScreenContent() {
            when (currentScreen) {
                AppScreen.HOME -> HomeScreen(
                    hiraganaProgress = hiraganaProgress,
                    katakanaProgress = katakanaProgress,
                    kanjiProgress = kanjiProgress,
                    vocabProgress = vocabProgress,
                    onNavigate = { currentScreen = it }
                )
                AppScreen.HIRAGANA -> KanaScreen(
                    kanaType = KanaType.HIRAGANA,
                    masteredIds = masteredIds,
                    onToggleMastered = { progressManager.toggleMastered(it) },
                    selectedGroup = selectedKanaGroup,
                    onSelectGroup = { selectedKanaGroup = it },
                    showHeaderControls = !isLandscape
                )
                AppScreen.KATAKANA -> KanaScreen(
                    kanaType = KanaType.KATAKANA,
                    masteredIds = masteredIds,
                    onToggleMastered = { progressManager.toggleMastered(it) },
                    selectedGroup = selectedKanaGroup,
                    onSelectGroup = { selectedKanaGroup = it },
                    showHeaderControls = !isLandscape
                )
                AppScreen.KANJI -> KanjiScreen(
                    masteredIds = masteredIds,
                    onToggleMastered = { progressManager.toggleMastered(it) },
                    selectedCategory = selectedKanjiCategory,
                    onSelectCategory = { selectedKanjiCategory = it },
                    showHeaderControls = !isLandscape
                )
                AppScreen.VOCAB -> VocabScreen(
                    masteredIds = masteredIds,
                    onToggleMastered = { progressManager.toggleMastered(it) },
                    selectedCategory = selectedVocabCategory,
                    onSelectCategory = { selectedVocabCategory = it },
                    showHeaderControls = !isLandscape
                )
                AppScreen.FLASHCARDS -> FlashcardsScreen(
                    masteredIds = masteredIds,
                    onToggleMastered = { progressManager.toggleMastered(it) }
                )
                AppScreen.QUIZ -> QuizScreen(
                    onMarkMastered = { progressManager.markMastered(it) }
                )
                AppScreen.CALLIGRAPHY -> CalligraphyScreen(
                    masteredIds = masteredIds,
                    onToggleMastered = { progressManager.toggleMastered(it) }
                )
                AppScreen.PROGRESS -> ProgressScreen(
                    masteredIds = masteredIds,
                    onResetProgress = { progressManager.resetAll() }
                )
            }
        }

        if (isLandscape) {
            // ---------------------------------------------------------------
            // MODO HORIZONTAL: Sidebar a la izquierda + Contenido a la derecha
            // (Sin TopBar, sin BottomNavBar y sin columna intermedia)
            // ---------------------------------------------------------------
            Row(modifier = Modifier.fillMaxSize()) {
                SideNavBar(
                    currentScreen = currentScreen,
                    onSelectScreen = { currentScreen = it },
                    selectedKanaGroup = selectedKanaGroup,
                    onSelectKanaGroup = { selectedKanaGroup = it },
                    selectedKanjiCategory = selectedKanjiCategory,
                    onSelectKanjiCategory = { selectedKanjiCategory = it },
                    selectedVocabCategory = selectedVocabCategory,
                    onSelectVocabCategory = { selectedVocabCategory = it }
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .systemBarsPadding()
                ) {
                    ScreenContent()
                }
            }
        } else {
            // ---------------------------------------------------------------
            // MODO VERTICAL: TopBar arriba + Contenido + BottomNavBar abajo
            // ---------------------------------------------------------------
            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    TopBar(onLogoClick = { currentScreen = AppScreen.HOME })
                },
                bottomBar = {
                    BottomNavBar(
                        currentScreen = currentScreen,
                        onSelectScreen = { currentScreen = it }
                    )
                }
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    when (currentScreen) {
                        AppScreen.HIRAGANA, AppScreen.KATAKANA -> SubSectionSwitcher(
                            screens = listOf(AppScreen.HIRAGANA, AppScreen.KATAKANA),
                            currentScreen = currentScreen,
                            onSelect = { currentScreen = it }
                        )
                        AppScreen.KANJI, AppScreen.VOCAB -> SubSectionSwitcher(
                            screens = listOf(AppScreen.KANJI, AppScreen.VOCAB),
                            currentScreen = currentScreen,
                            onSelect = { currentScreen = it }
                        )
                        AppScreen.FLASHCARDS, AppScreen.QUIZ, AppScreen.CALLIGRAPHY -> SubSectionSwitcher(
                            screens = listOf(AppScreen.FLASHCARDS, AppScreen.QUIZ, AppScreen.CALLIGRAPHY),
                            currentScreen = currentScreen,
                            onSelect = { currentScreen = it }
                        )
                        else -> {}
                    }

                    Box(modifier = Modifier.fillMaxSize()) {
                        ScreenContent()
                    }
                }
            }
        }
    }
}

@Composable
private fun SubSectionSwitcher(
    screens: List<AppScreen>,
    currentScreen: AppScreen,
    onSelect: (AppScreen) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceCard)
            .border(1.dp, BorderCard, RoundedCornerShape(12.dp))
            .padding(3.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        screens.forEach { screen ->
            val selected = screen == currentScreen
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (selected) CrimsonPrimary else Color.Transparent)
                    .clickable { onSelect(screen) }
                    .padding(vertical = 7.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${screen.icon} ${screen.title}",
                    color = if (selected) TextPrimary else TextSecondary,
                    fontSize = 12.sp,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                )
            }
        }
    }
}