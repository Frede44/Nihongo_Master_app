package com.example.nihongomaster.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nihongomaster.data.PracticeRepository
import com.example.nihongomaster.model.QuizCategory
import com.example.nihongomaster.model.QuizMode
import com.example.nihongomaster.model.QuizQuestion
import com.example.nihongomaster.ui.theme.*
@Composable
fun QuizScreen(
    onMarkMastered: (String) -> Unit
) {
    // Configuración del Quiz
    var selectedCategory by remember { mutableStateOf(QuizCategory.HIRAGANA) }
    var selectedMode by remember { mutableStateOf(QuizMode.MULTIPLE_CHOICE) }
    var selectedCount by remember { mutableIntStateOf(10) }
    // Estado del Quiz activo
    var questions by remember { mutableStateOf<List<QuizQuestion>>(emptyList()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var bestStreak by remember { mutableIntStateOf(0) }
    var isQuizActive by remember { mutableStateOf(false) }
    var isQuizFinished by remember { mutableStateOf(false) }
    // Estado de respuesta actual
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var writingInput by remember { mutableStateOf("") }
    var hasAnswered by remember { mutableStateOf(false) }
    var wasCurrentCorrect by remember { mutableStateOf(false) }
    fun startQuiz() {
        questions = PracticeRepository.generateQuizQuestions(selectedCategory, selectedCount)
        currentIndex = 0
        correctCount = 0
        streak = 0
        bestStreak = 0
        selectedOption = null
        writingInput = ""
        hasAnswered = false
        isQuizFinished = false
        isQuizActive = true
    }
    fun submitAnswer(isCorrect: Boolean, question: QuizQuestion) {
        if (hasAnswered) return
        hasAnswered = true
        wasCurrentCorrect = isCorrect
        if (isCorrect) {
            correctCount++
            streak++
            if (streak > bestStreak) bestStreak = streak
            // Igual que en tu web: acertar en el Quiz marca el carácter como Dominado
            onMarkMastered(question.card.id)
        } else {
            streak = 0
        }
    }
    fun nextQuestion() {
        if (currentIndex + 1 < questions.size) {
            currentIndex++
            selectedOption = null
            writingInput = ""
            hasAnswered = false
        } else {
            isQuizFinished = true
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        if (!isQuizActive) {
            // ---------------------------------------------------------------
            // 1. PANTALLA DE CONFIGURACIÓN (#quiz-setup)
            // ---------------------------------------------------------------
            Text(
                text = "📝 Configurar Quiz",
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Pon a prueba tu memoria. Los aciertos se marcarán automáticamente como dominados.",
                color = TextSecondary,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(20.dp))
            // Categoría
            Text("Categoría", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                QuizCategory.entries.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowItems.forEach { cat ->
                            val selected = cat == selectedCategory
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (selected) CrimsonPrimary else SurfaceCard)
                                    .border(
                                        1.dp,
                                        if (selected) CrimsonPrimary else BorderCard,
                                        RoundedCornerShape(12.dp)
                                    )
                                    .clickable { selectedCategory = cat }
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${cat.icon} ${cat.title}",
                                    color = if (selected) TextPrimary else TextSecondary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                        if (rowItems.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            // Modo (Selección Múltiple / Escritura)
            Text("Modo de Juego", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QuizMode.entries.forEach { mode ->
                    val selected = mode == selectedMode
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (selected) CrimsonPrimary else SurfaceCard)
                            .border(
                                1.dp,
                                if (selected) CrimsonPrimary else BorderCard,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable { selectedMode = mode }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = mode.title,
                            color = if (selected) TextPrimary else TextSecondary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            // Cantidad de preguntas (10, 20, 50)
            Text("Número de Preguntas", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(10, 20, 50).forEach { count ->
                    val selected = count == selectedCount
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (selected) CrimsonPrimary else SurfaceCard)
                            .border(
                                1.dp,
                                if (selected) CrimsonPrimary else BorderCard,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable { selectedCount = count }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$count",
                            color = if (selected) TextPrimary else TextSecondary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
            Button(
                onClick = { startQuiz() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CrimsonPrimary)
            ) {
                Text("🚀 Comenzar Quiz", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
            }
        } else if (isQuizFinished) {
            // ---------------------------------------------------------------
            // 2. PANTALLA DE RESULTADOS FINALES
            // ---------------------------------------------------------------
            val percentage = ((correctCount.toFloat() / questions.size) * 100).toInt()
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceCard),
                border = BorderStroke(1.dp, BorderCard)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🎉 ¡Quiz Completado!", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("$percentage%", color = GoldAccent, fontSize = 52.sp, fontWeight = FontWeight.Black)
                    Text(
                        text = "Acertaste $correctCount de ${questions.size} preguntas",
                        color = TextSecondary,
                        fontSize = 15.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Mejor racha: 🔥 $bestStreak",
                        color = GoldAccent,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { startQuiz() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CrimsonPrimary)
                    ) {
                        Text("🔄 Repetir Quiz", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = { isQuizActive = false },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, BorderCard)
                    ) {
                        Text("⚙️ Cambiar Configuración", color = TextPrimary)
                    }
                }
            }
        } else {
            // ---------------------------------------------------------------
            // 3. PANTALLA DE QUIZ ACTIVO (#quiz-active)
            // ---------------------------------------------------------------
            val question = questions[currentIndex]
            // HUD Superior: Pregunta (1/10) | Correctas | Racha 🔥
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Pregunta ${currentIndex + 1}/${questions.size}",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "✓ Correctas: $correctCount",
                    color = EmeraldSuccess,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Racha 🔥 $streak",
                    color = GoldAccent,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / questions.size },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = CrimsonPrimary,
                trackColor = BorderCard
            )
            Spacer(modifier = Modifier.height(18.dp))
            // Tarjeta con el carácter o palabra a adivinar
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceCard),
                border = BorderStroke(1.dp, BorderCard)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 28.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = question.card.frontText,
                        color = TextPrimary,
                        fontSize = if (question.card.frontText.length > 3) 34.sp else 58.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = question.promptQuestion,
                        color = TextSecondary,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
            if (selectedMode == QuizMode.MULTIPLE_CHOICE) {
                // 4 Opciones de Selección Múltiple
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    question.options.forEach { option ->
                        val isCorrectOption = option == question.card.primaryAnswer
                        val isSelectedOption = option == selectedOption
                        val borderColor = when {
                            !hasAnswered -> BorderCard
                            isCorrectOption -> EmeraldSuccess
                            isSelectedOption -> CrimsonPrimary
                            else -> BorderCard
                        }
                        val bgColor = when {
                            !hasAnswered -> SurfaceCard
                            isCorrectOption -> EmeraldSuccess.copy(alpha = 0.18f)
                            isSelectedOption -> CrimsonPrimary.copy(alpha = 0.22f)
                            else -> SurfaceCard
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(bgColor)
                                .border(1.5.dp, borderColor, RoundedCornerShape(14.dp))
                                .clickable(enabled = !hasAnswered) {
                                    selectedOption = option
                                    submitAnswer(isCorrectOption, question)
                                }
                                .padding(vertical = 15.dp, horizontal = 16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = option,
                                color = TextPrimary,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            } else {
                // Modo Escritura
                OutlinedTextField(
                    value = writingInput,
                    onValueChange = { if (!hasAnswered) writingInput = it },
                    label = { Text("Escribe la lectura o significado...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CrimsonPrimary,
                        unfocusedBorderColor = BorderCard,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )
                Spacer(modifier = Modifier.height(12.dp))
                if (!hasAnswered) {
                    Button(
                        onClick = {
                            val isCorrect = PracticeRepository.isWritingAnswerCorrect(
                                writingInput,
                                question.card
                            )
                            submitAnswer(isCorrect, question)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CrimsonPrimary)
                    ) {
                        Text("Verificar", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                }
            }
            // Mensaje de retroalimentación + Botón Siguiente
            if (hasAnswered) {
                Spacer(modifier = Modifier.height(16.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (wasCurrentCorrect) EmeraldSuccess.copy(alpha = 0.15f)
                            else CrimsonPrimary.copy(alpha = 0.15f)
                        )
                        .border(
                            1.dp,
                            if (wasCurrentCorrect) EmeraldSuccess else CrimsonPrimary,
                            RoundedCornerShape(12.dp)
                        )
                        .padding(14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (wasCurrentCorrect)
                            "✓ ¡Correcto! Marcado como dominado"
                        else
                            "✕ La respuesta correcta es: ${question.card.primaryAnswer}",
                        color = if (wasCurrentCorrect) EmeraldSuccess else PinkAccent,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { nextQuestion() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CrimsonPrimary)
                ) {
                    Text(
                        text = if (currentIndex + 1 < questions.size) "Siguiente Pregunta →" else "Ver Resultados 🏆",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}