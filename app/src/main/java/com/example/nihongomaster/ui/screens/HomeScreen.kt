package com.example.nihongomaster.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.navigation.AppScreen
import com.example.nihongomaster.ui.components.ModuleCard
import com.example.nihongomaster.ui.theme.BlueKatakana
import com.example.nihongomaster.ui.theme.CrimsonPrimary
import com.example.nihongomaster.ui.theme.EmeraldSuccess
import com.example.nihongomaster.ui.theme.GoldAccent
import com.example.nihongomaster.ui.theme.OrangeGradient
import com.example.nihongomaster.ui.theme.PinkAccent
import com.example.nihongomaster.ui.theme.TextPrimary
import com.example.nihongomaster.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    hiraganaProgress: Float,
    katakanaProgress: Float,
    kanjiProgress: Float,
    vocabProgress: Float,
    onNavigate: (AppScreen) -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(CrimsonPrimary.copy(alpha = 0.15f))
                .border(1.dp, CrimsonPrimary.copy(alpha = 0.4f), RoundedCornerShape(50))
                .padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            Text(
                text = "🌸 日本語を学ぼう",
                color = PinkAccent,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        // Título Hero "日本語 マスター"
        Text(
            text = "日本語",
            style = TextStyle(
                brush = Brush.linearGradient(
                    colors = listOf(CrimsonPrimary, OrangeGradient, GoldAccent)
                ),
                fontSize = 48.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center
            )
        )
        Text(
            text = "マスター",
            color = TextPrimary,
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Domina el idioma japonés desde cero: aprende Hiragana, Katakana, los Kanji esenciales del JLPT N5 y vocabulario cotidiano de forma interactiva.",
            color = TextSecondary,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))
        ModuleCard(
            glyphs = "あ",
            title = "Hiragana",
            description = "El silabario básico japonés. 46 caracteres esenciales más variaciones.",
            progress = hiraganaProgress,
            accentColor = PinkAccent,
            onClick = { onNavigate(AppScreen.HIRAGANA) }
        )

        Spacer(modifier = Modifier.height(12.dp))
        ModuleCard(
            glyphs = "ア",
            title = "Katakana",
            description = "Usado para palabras extranjeras y nombres. 46 caracteres y combinaciones.",
            progress = katakanaProgress,
            accentColor = BlueKatakana,
            onClick = { onNavigate(AppScreen.KATAKANA) }
        )
        Spacer(modifier = Modifier.height(12.dp))
        ModuleCard(
            glyphs = "漢",
            title = "Kanji N5",
            description = "Ideogramas esenciales del nivel JLPT N5 con lecturas On'yomi y Kun'yomi.",
            progress = kanjiProgress,
            accentColor = GoldAccent,
            onClick = { onNavigate(AppScreen.KANJI) }
        )
        Spacer(modifier = Modifier.height(12.dp))
        ModuleCard(
            glyphs = "💬",
            title = "Palabras",
            description = "Vocabulario esencial organizado en 10 categorías para situaciones cotidianas.",
            progress = vocabProgress,
            accentColor = EmeraldSuccess,
            onClick = { onNavigate(AppScreen.VOCAB) }
        )
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { onNavigate(AppScreen.FLASHCARDS) },
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CrimsonPrimary)
            ) {
                Text("🃏 Flashcards", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            OutlinedButton(
                onClick = { onNavigate(AppScreen.QUIZ) },
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, CrimsonPrimary),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextPrimary)
            ) {
                Text("📝 Tomar Quiz", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
    }
}